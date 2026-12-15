package com.teamabnormals.environmental.core.other;

import com.teamabnormals.environmental.core.registry.EnvironmentalBlocks;
import com.teamabnormals.environmental.core.registry.EnvironmentalItems;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.Boat.Type;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.function.Supplier;

public class EnvironmentalEnums {
	public static final EnumProxy<Type> WILLOW_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> EnvironmentalBlocks.WILLOW_PLANKS.get(),
			EnvironmentalProperties.WILLOW_WOOD_TYPE.name(),
			(Supplier<Item>) () -> EnvironmentalItems.WILLOW_BOAT.get(),
			(Supplier<Item>) () -> EnvironmentalItems.WILLOW_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> PLUM_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> EnvironmentalBlocks.PLUM_PLANKS.get(),
			EnvironmentalProperties.PLUM_WOOD_TYPE.name(),
			(Supplier<Item>) () -> EnvironmentalItems.PLUM_BOAT.get(),
			(Supplier<Item>) () -> EnvironmentalItems.PLUM_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> CEDAR_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> EnvironmentalBlocks.CEDAR_PLANKS.get(),
			EnvironmentalProperties.CEDAR_WOOD_TYPE.name(),
			(Supplier<Item>) () -> EnvironmentalItems.CEDAR_BOAT.get(),
			(Supplier<Item>) () -> EnvironmentalItems.CEDAR_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> WISTERIA_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> EnvironmentalBlocks.WISTERIA_PLANKS.get(),
			EnvironmentalProperties.WISTERIA_WOOD_TYPE.name(),
			(Supplier<Item>) () -> EnvironmentalItems.WISTERIA_BOAT.get(),
			(Supplier<Item>) () -> EnvironmentalItems.WISTERIA_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);

	public static final EnumProxy<Type> PINE_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> EnvironmentalBlocks.PINE_PLANKS.get(),
			EnvironmentalProperties.PINE_WOOD_TYPE.name(),
			(Supplier<Item>) () -> EnvironmentalItems.PINE_BOAT.get(),
			(Supplier<Item>) () -> EnvironmentalItems.PINE_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);
}