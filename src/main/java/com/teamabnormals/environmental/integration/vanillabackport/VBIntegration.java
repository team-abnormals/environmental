package com.teamabnormals.environmental.integration.vanillabackport;

import com.blackgear.vanillabackport.common.level.blocks.ShelfBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.teamabnormals.environmental.core.other.EnvironmentalProperties;
import com.teamabnormals.environmental.core.registry.EnvironmentalBlocks;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

import java.util.function.Supplier;

public class VBIntegration {
	public static final Supplier<Block> WILLOW_SHELF = () -> new ShelfBlock(EnvironmentalProperties.WILLOW.shelf());
	public static final Supplier<Block> PINE_SHELF = () -> new ShelfBlock(EnvironmentalProperties.PINE.shelf());
	public static final Supplier<Block> CEDAR_SHELF = () -> new ShelfBlock(EnvironmentalProperties.CEDAR.shelf());
	public static final Supplier<Block> WISTERIA_SHELF = () -> new ShelfBlock(EnvironmentalProperties.WISTERIA.shelf());
	public static final Supplier<Block> PLUM_SHELF = () -> new ShelfBlock(EnvironmentalProperties.PLUM.shelf());

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntities.SHELF.get(), EnvironmentalBlocks.WILLOW_SHELF.get(), EnvironmentalBlocks.PINE_SHELF.get(), EnvironmentalBlocks.CEDAR_SHELF.get(), EnvironmentalBlocks.WISTERIA_SHELF.get(), EnvironmentalBlocks.PLUM_SHELF.get());
	}
}