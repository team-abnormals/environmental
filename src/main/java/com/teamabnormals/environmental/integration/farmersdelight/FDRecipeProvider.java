package com.teamabnormals.environmental.integration.farmersdelight;

import com.teamabnormals.blueprint.core.api.conditions.BlueprintAndCondition;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import com.teamabnormals.environmental.core.data.server.EnvironmentalRecipeProvider;
import com.teamabnormals.environmental.core.other.EnvironmentalProperties;
import com.teamabnormals.environmental.core.registry.EnvironmentalItems;
import com.teamabnormals.environmental.integration.boatload.EnvironmentalBoatTypes;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.properties.WoodType;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CuttingRecipes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.environmental.core.registry.EnvironmentalBlocks.*;

public abstract class FDRecipeProvider extends EnvironmentalRecipeProvider {

	public FDRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries);
	}

	public static void addRecipes(RecipeOutput output) {
		cuttingRecipe(output, BLUEBELL, Items.BLUE_DYE, 2);
		cuttingRecipe(output, DIANTHUS, Items.LIME_DYE, 2);
		cuttingRecipe(output, VIOLET, Items.PURPLE_DYE, 2);
		cuttingRecipe(output, TASSELFLOWER, Items.ORANGE_DYE, 2);
		cuttingRecipe(output, RED_LOTUS_FLOWER, Items.RED_DYE, 2);
		cuttingRecipe(output, WHITE_LOTUS_FLOWER, Items.WHITE_DYE, 2);
		cuttingRecipe(output, CARTWHEEL, Items.PINK_DYE, 2);
		cuttingRecipe(output, YELLOW_HIBISCUS, Items.YELLOW_DYE, 2);
		cuttingRecipe(output, ORANGE_HIBISCUS, Items.ORANGE_DYE, 2);
		cuttingRecipe(output, RED_HIBISCUS, Items.RED_DYE, 2);
		cuttingRecipe(output, PINK_HIBISCUS, Items.PINK_DYE, 2);
		cuttingRecipe(output, MAGENTA_HIBISCUS, Items.MAGENTA_DYE, 2);
		cuttingRecipe(output, PURPLE_HIBISCUS, Items.PURPLE_DYE, 2);

		salvagePlankFromFurniture(output, EnvironmentalProperties.WILLOW_WOOD_TYPE, WILLOW_PLANKS, List.of(WILLOW_DOOR, WILLOW_TRAPDOOR, WILLOW_SIGNS.getFirst(), WILLOW_HANGING_SIGNS.getFirst(), WILLOW_FENCE, WILLOW_FENCE_GATE, WILLOW_PRESSURE_PLATE, WILLOW_BUTTON, EnvironmentalItems.WILLOW_BOAT, WILLOW_CABINET));
		salvageBlockFromVehicle(output, EnvironmentalBoatTypes.WILLOW);
		stripLogForBark(output, WILLOW_LOG, STRIPPED_WILLOW_LOG);
		stripLogForBark(output, WILLOW_WOOD, STRIPPED_WILLOW_WOOD);
		
		salvagePlankFromFurniture(output, EnvironmentalProperties.PINE_WOOD_TYPE, PINE_PLANKS, List.of(PINE_DOOR, PINE_TRAPDOOR, PINE_SIGNS.getFirst(), PINE_HANGING_SIGNS.getFirst(), PINE_FENCE, PINE_FENCE_GATE, PINE_PRESSURE_PLATE, PINE_BUTTON, EnvironmentalItems.PINE_BOAT, PINE_CABINET));
		salvageBlockFromVehicle(output, EnvironmentalBoatTypes.PINE);
		stripLogForBark(output, PINE_LOG, STRIPPED_PINE_LOG);
		stripLogForBark(output, PINE_WOOD, STRIPPED_PINE_WOOD);

		salvagePlankFromFurniture(output, EnvironmentalProperties.CEDAR_WOOD_TYPE, CEDAR_PLANKS, List.of(CEDAR_DOOR, CEDAR_TRAPDOOR, CEDAR_SIGNS.getFirst(), CEDAR_HANGING_SIGNS.getFirst(), CEDAR_FENCE, CEDAR_FENCE_GATE, CEDAR_PRESSURE_PLATE, CEDAR_BUTTON, EnvironmentalItems.CEDAR_BOAT, CEDAR_CABINET));
		salvageBlockFromVehicle(output, EnvironmentalBoatTypes.CEDAR);
		stripLogForBark(output, CEDAR_LOG, STRIPPED_CEDAR_LOG);
		stripLogForBark(output, CEDAR_WOOD, STRIPPED_CEDAR_WOOD);

		salvagePlankFromFurniture(output, EnvironmentalProperties.WISTERIA_WOOD_TYPE, WISTERIA_PLANKS, List.of(WISTERIA_DOOR, WISTERIA_TRAPDOOR, WISTERIA_SIGNS.getFirst(), WISTERIA_HANGING_SIGNS.getFirst(), WISTERIA_FENCE, WISTERIA_FENCE_GATE, WISTERIA_PRESSURE_PLATE, WISTERIA_BUTTON, EnvironmentalItems.WISTERIA_BOAT, WISTERIA_CABINET));
		salvageBlockFromVehicle(output, EnvironmentalBoatTypes.WISTERIA);
		stripLogForBark(output, WISTERIA_LOG, STRIPPED_WISTERIA_LOG);
		stripLogForBark(output, WISTERIA_WOOD, STRIPPED_WISTERIA_WOOD);

		salvagePlankFromFurniture(output, EnvironmentalProperties.PLUM_WOOD_TYPE, PLUM_PLANKS, List.of(PLUM_DOOR, PLUM_TRAPDOOR, PLUM_SIGNS.getFirst(), PLUM_HANGING_SIGNS.getFirst(), PLUM_FENCE, PLUM_FENCE_GATE, PLUM_PRESSURE_PLATE, PLUM_BUTTON, EnvironmentalItems.PLUM_BOAT, PLUM_CABINET));
		salvageBlockFromVehicle(output, EnvironmentalBoatTypes.PLUM);
		stripLogForBark(output, PLUM_LOG, STRIPPED_PLUM_LOG);
		stripLogForBark(output, PLUM_WOOD, STRIPPED_PLUM_WOOD);
	}

	public static void cuttingRecipe(RecipeOutput output, ItemLike input, ItemLike cut, int count) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(input), CuttingRecipes.KNIVES, cut, count).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}

	public static void salvagePlankFromFurniture(RecipeOutput output, WoodType woodType, ItemLike plank, List<? extends ItemLike> furniture) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(furniture.stream().map(ItemStack::new)), CuttingRecipes.AXES, plank, 1, 0.75F).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED), ResourceLocation.parse(woodType.name()).withPrefix("salvaging/").withSuffix("_furniture"));
	}

	public static void salvageBlockFromVehicle(RecipeOutput output, BoatloadBoatType boatType) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.chestBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.CHEST).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED));
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.furnaceBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.FURNACE).salvaging().save(output.withConditions(new BlueprintAndCondition(BOATLOADED, FARMERS_DELIGHT_LOADED)));
	}

	public static void stripLogForBark(RecipeOutput output, ItemLike log, ItemLike strippedLog) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(log), CuttingRecipes.AXES_STRIP, strippedLog).addResult(ModItems.TREE_BARK.get()).addSound(SoundEvents.AXE_STRIP).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}
}