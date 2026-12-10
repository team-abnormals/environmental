package com.teamabnormals.environmental.core.mixin;

import com.teamabnormals.environmental.core.other.util.StoneRaiseInfo;
import com.teamabnormals.environmental.core.other.tags.EnvironmentalBiomeTags;
import com.teamabnormals.environmental.core.registry.datapack.EnvironmentalNoiseParameters;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.BlockColumn;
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
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(SurfaceSystem.class)
public abstract class SurfaceSystemMixin {
	@Unique
	private NormalNoise environmental$pineBarrensStoneNoise;
	@Unique
	private StoneRaiseInfo[][] environmental$stoneRaises;
	@Unique
	private boolean environmental$stoneRaised;
	@Unique
	private boolean environmental$collectedRaiseInfo;

	@Shadow
	@Final
	private NormalNoise surfaceNoise;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void SurfaceSystem(RandomState randomState, BlockState defaultBlock, int seaLevel, PositionalRandomFactory noiseRandom, CallbackInfo ci) {
		this.environmental$pineBarrensStoneNoise = randomState.getOrCreateNoise(EnvironmentalNoiseParameters.PINE_BARRENS_STONE);
		this.environmental$stoneRaises = new StoneRaiseInfo[16][16];
		this.environmental$stoneRaised = false;
	}

	@Inject(method = "buildSurface", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/BiomeManager;getBiome(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/core/Holder;", shift = At.Shift.BEFORE, ordinal = 0), locals = LocalCapture.CAPTURE_FAILHARD)
	private void collectRaises(RandomState randomState, BiomeManager biomeManager, Registry<Biome> registry, boolean useLegacyRandomSource, WorldGenerationContext context, final ChunkAccess chunkAccess, NoiseChunk noiseChunk, SurfaceRules.RuleSource ruleSource, CallbackInfo ci, final BlockPos.MutableBlockPos mutable, ChunkPos chunkPos, int i, int j, BlockColumn blockColumn, SurfaceRules.Context surfaceRulesContext, SurfaceRules.SurfaceRule surfaceRule, BlockPos.MutableBlockPos mutable1, int k, int l, int i1, int j1, int k1) {
		int y = chunkAccess.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, k, l) + 1;
		Holder<Biome> biome = biomeManager.getBiome(mutable1.set(i1, y - 1, j1));
		if (biome.is(EnvironmentalBiomeTags.HAS_OUTCROP_STONE_RAISE)) {
			double noise = this.environmental$getNoiseAt(i1, j1);
			boolean shouldRaise = noise > 0.0D;
			this.environmental$stoneRaises[k][l] = new StoneRaiseInfo(y, y + environmental$getRaise(noise), shouldRaise);
			this.environmental$collectedRaiseInfo = true;
			if (shouldRaise)
				this.environmental$stoneRaised = true;
		}
	}

	@Inject(method = "buildSurface", at = @At("TAIL"))
	private void generateRaisedStone(RandomState randomState, BiomeManager biomeManager, Registry<Biome> registry, boolean useLegacyRandomSource, WorldGenerationContext context, final ChunkAccess chunk, NoiseChunk noiseChunk, SurfaceRules.RuleSource ruleSource, CallbackInfo ci) {
		if (this.environmental$collectedRaiseInfo) {
			if (this.environmental$stoneRaised) {
				final BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
				final ChunkPos chunkPos = chunk.getPos();
				int chunkX = chunkPos.getMinBlockX();
				int chunkZ = chunkPos.getMinBlockZ();
				BlockColumn blockColumn = new BlockColumn() {
					@Override
					public BlockState getBlock(int y) {
						return chunk.getBlockState(mutable.setY(y));
					}

					@Override
					public void setBlock(int y, BlockState state) {
						LevelHeightAccessor heightAccessor = chunk.getHeightAccessorForGeneration();
						if (y >= heightAccessor.getMinBuildHeight() && y < heightAccessor.getMaxBuildHeight()) {
							chunk.setBlockState(mutable.setY(y), state, false);
							if (!state.getFluidState().isEmpty()) {
								chunk.markPosForPostprocessing(mutable);
							}
						}
					}

					@Override
					public String toString() {
						return "ChunkBlockColumn " + chunkPos;
					}
				};

				for (int x = 0; x < 16; ++x) {
					for (int z = 0; z < 16; ++z) {
						StoneRaiseInfo raise = this.environmental$stoneRaises[x][z];
						if (raise == null || !raise.shouldRaise())
							continue;

						int minY = raise.minY();
						int maxY = raise.maxY();
						int m = 0;
						mutable.setX(x + chunkX).setZ(z + chunkZ);

						for (Direction direction : Direction.Plane.HORIZONTAL) {
							int neighborX = x + direction.getStepX();
							int neighborZ = z + direction.getStepZ();
							if (neighborX >= 0 && neighborX < 16 && neighborZ >= 0 && neighborZ < 16) {
								StoneRaiseInfo neighborRaise = this.environmental$stoneRaises[neighborX][neighborZ];

								if (neighborRaise == null) {
									m = 0;
									maxY--;
									break;
								}

								if (neighborRaise.maxY() > maxY) {
									m++;
								} else if (neighborRaise.maxY() < maxY) {
									m--;
								}
							}
						}

						if (m >= 3)
							maxY++;
						else if (m <= -3)
							maxY--;

						for (int i = minY; i < maxY; ++i) {
							blockColumn.setBlock(i, Blocks.STONE.defaultBlockState());
						}
					}
				}

				this.environmental$stoneRaised = false;
			}

			this.environmental$collectedRaiseInfo = false;
			this.environmental$stoneRaises = new StoneRaiseInfo[16][16];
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