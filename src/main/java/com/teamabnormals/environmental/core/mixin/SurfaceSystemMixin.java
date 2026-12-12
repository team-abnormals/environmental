package com.teamabnormals.environmental.core.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.teamabnormals.environmental.core.other.tags.EnvironmentalBiomeTags;
import com.teamabnormals.environmental.core.other.util.StoneRaise;
import com.teamabnormals.environmental.core.registry.datapack.EnvironmentalNoiseParameters;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SurfaceSystem.class)
public abstract class SurfaceSystemMixin {
	@Unique
	private NormalNoise environmental$pineBarrensStoneNoise;

	@Shadow
	@Final
	private NormalNoise surfaceNoise;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void SurfaceSystem(RandomState randomState, BlockState defaultBlock, int seaLevel, PositionalRandomFactory noiseRandom, CallbackInfo ci) {
		this.environmental$pineBarrensStoneNoise = randomState.getOrCreateNoise(EnvironmentalNoiseParameters.PINE_BARRENS_STONE);
	}

	@Inject(method = "buildSurface", at = @At(value = "HEAD"))
	private void collectRaises(RandomState randomState, BiomeManager biomeManager, Registry<Biome> registry, boolean useLegacyRandomSource, WorldGenerationContext context, final ChunkAccess chunkAccess, NoiseChunk noiseChunk, SurfaceRules.RuleSource ruleSource, CallbackInfo ci,
							   @Share("stoneRaises") LocalRef<StoneRaise[][]> raises,
							   @Share("doStoneRaise") LocalRef<Boolean> doStoneRaise) {
		raises.set(new StoneRaise[16][16]);
		doStoneRaise.set(false);
	}

	@Inject(method = "buildSurface", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/BiomeManager;getBiome(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/core/Holder;", shift = At.Shift.BEFORE, ordinal = 0))
	private void collectRaises(RandomState randomState, BiomeManager biomeManager, Registry<Biome> registry, boolean useLegacyRandomSource, WorldGenerationContext context, final ChunkAccess chunkAccess, NoiseChunk noiseChunk, SurfaceRules.RuleSource ruleSource, CallbackInfo ci,
							   @Local(ordinal = 1) MutableBlockPos mutable1,
							   @Local(ordinal = 2) int k,
							   @Local(ordinal = 3) int l,
							   @Local(ordinal = 4) int i1,
							   @Local(ordinal = 5) int j1,
							   @Share("stoneRaises") LocalRef<StoneRaise[][]> raises,
							   @Share("doStoneRaise") LocalRef<Boolean> doStoneRaise) {
		int y = chunkAccess.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, k, l) + 1;
		Holder<Biome> biome = biomeManager.getBiome(mutable1.set(i1, y - 1, j1));
		if (biome.is(EnvironmentalBiomeTags.HAS_OUTCROP_STONE_RAISING)) {
			double noise = this.environmental$getNoiseAt(i1, j1);
			boolean shouldRaise = noise > 0.0D;
			raises.get()[k][l] = new StoneRaise(y, y + environmental$getRaise(noise), shouldRaise);
			if (shouldRaise)
				doStoneRaise.set(true);
		}
	}

	@Inject(method = "buildSurface", at = @At("TAIL"))
	private void generateRaisedStone(RandomState randomState, BiomeManager biomeManager, Registry<Biome> registry, boolean useLegacyRandomSource, WorldGenerationContext context, final ChunkAccess chunk, NoiseChunk noiseChunk, SurfaceRules.RuleSource ruleSource, CallbackInfo ci,
									 @Share("stoneRaises") LocalRef<StoneRaise[][]> raises,
									 @Share("doStoneRaise") LocalRef<Boolean> doStoneRaise) {
		if (doStoneRaise.get()) {
			final MutableBlockPos mutable = new MutableBlockPos();
			final ChunkPos chunkPos = chunk.getPos();
			int chunkX = chunkPos.getMinBlockX();
			int chunkZ = chunkPos.getMinBlockZ();
			StoneRaise[][] raisesArray = raises.get();

			for (int x = 0; x < 16; ++x) {
				for (int z = 0; z < 16; ++z) {
					StoneRaise raise = raisesArray[x][z];
					if (raise == null || !raise.actuallyRaise())
						continue;

					int minY = raise.minY();
					int maxY = raise.maxY();
					int smoothing = 0;
					mutable.setX(x + chunkX).setZ(z + chunkZ);

					for (Direction direction : Direction.Plane.HORIZONTAL) {
						int neighborX = x + direction.getStepX();
						int neighborZ = z + direction.getStepZ();
						if (neighborX >= 0 && neighborX < 16 && neighborZ >= 0 && neighborZ < 16) {
							StoneRaise neighborRaise = raisesArray[neighborX][neighborZ];

							if (neighborRaise == null) {
								smoothing = 0;
								maxY--;
								break;
							}

							if (neighborRaise.maxY() > maxY) {
								smoothing++;
							} else if (neighborRaise.maxY() < maxY) {
								smoothing--;
							}
						}
					}

					if (smoothing >= 3)
						maxY++;
					else if (smoothing <= -3)
						maxY--;

					for (int i = minY; i < maxY; ++i) {
						LevelHeightAccessor heightAccessor = chunk.getHeightAccessorForGeneration();
						if (i >= heightAccessor.getMinBuildHeight() && i < heightAccessor.getMaxBuildHeight()) {
							chunk.setBlockState(mutable.setY(i), Blocks.STONE.defaultBlockState(), false);
						}
					}
				}
			}

			doStoneRaise.set(false);
		}
	}

	@Unique
	private double environmental$getNoiseAt(int x, int y) {
		double d0 = this.surfaceNoise.getValue(x, 0.0D, y);
		double d1 = this.environmental$pineBarrensStoneNoise.getValue(x, 0.0D, y);
		double d2 = Math.max(d0 - 3.0D / 8.25D, 0);
		double d3 = d1 < 0 ? Math.max(-d1 - 1.25D / 8.25D, 0) : Math.max(d1 - 1.25D / 8.25D, 0);
		return Math.min(d2, d3);
	}

	@Unique
	private static int environmental$getRaise(double noise) {
		return noise < 0.5D / 8.25D ? 0 : noise < 1.8D / 8.25D ? 1 : 2;
	}
}