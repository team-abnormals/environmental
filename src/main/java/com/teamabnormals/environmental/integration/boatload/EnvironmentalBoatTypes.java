package com.teamabnormals.environmental.integration.boatload;

import com.teamabnormals.boatload.common.item.FurnaceBoatItem;
import com.teamabnormals.boatload.common.item.LargeBoatItem;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import com.teamabnormals.environmental.core.Environmental;
import com.teamabnormals.environmental.core.other.EnvironmentalEnums;
import com.teamabnormals.environmental.core.registry.EnvironmentalItems;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public class EnvironmentalBoatTypes {
	public static final BoatloadBoatType WILLOW = BoatloadBoatType.register(BoatloadBoatType.create(Environmental.location("willow"), EnvironmentalEnums.WILLOW_BOAT_TYPE.getValue(), () -> EnvironmentalItems.WILLOW_BOAT.get(), () -> EnvironmentalItems.WILLOW_CHEST_BOAT.get(), () -> EnvironmentalItems.WILLOW_FURNACE_BOAT.get(), () -> EnvironmentalItems.LARGE_WILLOW_BOAT.get()));
	public static final BoatloadBoatType PINE = BoatloadBoatType.register(BoatloadBoatType.create(Environmental.location("pine"), EnvironmentalEnums.PINE_BOAT_TYPE.getValue(), () -> EnvironmentalItems.PINE_BOAT.get(), () -> EnvironmentalItems.PINE_CHEST_BOAT.get(), () -> EnvironmentalItems.PINE_FURNACE_BOAT.get(), () -> EnvironmentalItems.LARGE_PINE_BOAT.get()));
	public static final BoatloadBoatType CEDAR = BoatloadBoatType.register(BoatloadBoatType.create(Environmental.location("cedar"), EnvironmentalEnums.CEDAR_BOAT_TYPE.getValue(), () -> EnvironmentalItems.CEDAR_BOAT.get(), () -> EnvironmentalItems.CEDAR_CHEST_BOAT.get(), () -> EnvironmentalItems.CEDAR_FURNACE_BOAT.get(), () -> EnvironmentalItems.LARGE_CEDAR_BOAT.get()));
	public static final BoatloadBoatType WISTERIA = BoatloadBoatType.register(BoatloadBoatType.create(Environmental.location("wisteria"), EnvironmentalEnums.WISTERIA_BOAT_TYPE.getValue(), () -> EnvironmentalItems.WISTERIA_BOAT.get(), () -> EnvironmentalItems.WISTERIA_CHEST_BOAT.get(), () -> EnvironmentalItems.WISTERIA_FURNACE_BOAT.get(), () -> EnvironmentalItems.LARGE_WISTERIA_BOAT.get()));
	public static final BoatloadBoatType PLUM = BoatloadBoatType.register(BoatloadBoatType.create(Environmental.location("plum"), EnvironmentalEnums.PLUM_BOAT_TYPE.getValue(), () -> EnvironmentalItems.PLUM_BOAT.get(), () -> EnvironmentalItems.PLUM_CHEST_BOAT.get(), () -> EnvironmentalItems.PLUM_FURNACE_BOAT.get(), () -> EnvironmentalItems.LARGE_PLUM_BOAT.get()));

	public static final Supplier<Item> WILLOW_FURNACE_BOAT = () -> new FurnaceBoatItem(WILLOW);
	public static final Supplier<Item> LARGE_WILLOW_BOAT = () -> new LargeBoatItem(WILLOW);

	public static final Supplier<Item> PINE_FURNACE_BOAT = () -> new FurnaceBoatItem(PINE);
	public static final Supplier<Item> LARGE_PINE_BOAT = () -> new LargeBoatItem(PINE);

	public static final Supplier<Item> CEDAR_FURNACE_BOAT = () -> new FurnaceBoatItem(CEDAR);
	public static final Supplier<Item> LARGE_CEDAR_BOAT = () -> new LargeBoatItem(CEDAR);

	public static final Supplier<Item> WISTERIA_FURNACE_BOAT = () -> new FurnaceBoatItem(WISTERIA);
	public static final Supplier<Item> LARGE_WISTERIA_BOAT = () -> new LargeBoatItem(WISTERIA);

	public static final Supplier<Item> PLUM_FURNACE_BOAT = () -> new FurnaceBoatItem(PLUM);
	public static final Supplier<Item> LARGE_PLUM_BOAT = () -> new LargeBoatItem(PLUM);
}