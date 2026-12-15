package com.teamabnormals.environmental.integration.farmersdelight;

import com.teamabnormals.environmental.core.other.EnvironmentalProperties;
import com.teamabnormals.environmental.core.registry.EnvironmentalBlocks;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

import java.util.function.Supplier;

public class FDIntegration {
	public static final Supplier<Block> WILLOW_CABINET = () -> new CabinetBlock(EnvironmentalProperties.WILLOW.chest());
	public static final Supplier<Block> PINE_CABINET = () -> new CabinetBlock(EnvironmentalProperties.PINE.chest());
	public static final Supplier<Block> CEDAR_CABINET = () -> new CabinetBlock(EnvironmentalProperties.CEDAR.chest());
	public static final Supplier<Block> WISTERIA_CABINET = () -> new CabinetBlock(EnvironmentalProperties.WISTERIA.chest());
	public static final Supplier<Block> PLUM_CABINET = () -> new CabinetBlock(EnvironmentalProperties.PLUM.chest());

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntityTypes.CABINET.get(), EnvironmentalBlocks.WILLOW_CABINET.get(), EnvironmentalBlocks.PINE_CABINET.get(), EnvironmentalBlocks.CEDAR_CABINET.get(), EnvironmentalBlocks.WISTERIA_CABINET.get(), EnvironmentalBlocks.PLUM_CABINET.get());
	}
}