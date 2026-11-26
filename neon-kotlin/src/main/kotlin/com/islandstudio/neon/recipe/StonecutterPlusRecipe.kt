package com.islandstudio.neon.recipe

import com.islandstudio.neon.rework.recipe.RecipeBuilder
import com.islandstudio.neon.rework.recipe.RecipeProvider
import com.islandstudio.neon.shared.rework.core.io.resource.InternalResource
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.Recipe
import org.bukkit.inventory.RecipeChoice
import org.bukkit.inventory.StonecuttingRecipe

sealed class StonecutterPlusRecipe(keyName: String): RecipeBuilder(StonecutterPlusRecipe, keyName) {
    companion object: RecipeProvider<StonecutterPlusRecipe>(StonecutterPlusRecipe::class, InternalResource.StonecutterPlus);

    override fun buildRecipe(): Recipe? {
        return resultMaterial.bukkitMaterial?.let {
            val resultItem = ItemStack(it, resultAmount)
            val ingredients = RecipeChoice.MaterialChoice(ingredients.map { ingreditentMaterial -> ingreditentMaterial.bukkitMaterial })

            StonecuttingRecipe(dataKey, resultItem, ingredients)
        }
    }

    /* Wooden Stairs */
    data object OakStairs: StonecutterPlusRecipe("nCutter.recipe.oak_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceStairs: StonecutterPlusRecipe("nCutter.recipe.spruce_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchStairs: StonecutterPlusRecipe("nCutter.recipe.birch_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleStairs: StonecutterPlusRecipe("nCutter.recipe.jungle_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_PLANKS
        )
    }

    data object AcaciaStairs: StonecutterPlusRecipe("nCutter.recipe.acacia_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakStairs: StonecutterPlusRecipe("nCutter.recipe.dark_oak_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedStairs: StonecutterPlusRecipe("nCutter.recipe.warped_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_PLANKS
        )
    }

    data object CrimsonStairs: StonecutterPlusRecipe("nCutter.recipe.crimson_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangroveStairs: StonecutterPlusRecipe("nCutter.recipe.mangrove_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooStairs: StonecutterPlusRecipe("nCutter.recipe.bamboo_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object BambooMosaicStairs: StonecutterPlusRecipe("nCutter.recipe.bamboo_mosaic_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_MOSAIC_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_MOSAIC
        )
    }

    data object CherryStairs: StonecutterPlusRecipe("nCutter.recipe.cherry_stairs.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_STAIRS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Slab */
    data object OakSlab: StonecutterPlusRecipe("nCutter.recipe.oak_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceSlab: StonecutterPlusRecipe("nCutter.recipe.spruce_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchSlab: StonecutterPlusRecipe("nCutter.recipe.birch_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleSlab: StonecutterPlusRecipe("nCutter.recipe.jungle_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_PLANKS
        )
    }

    data object AcaciaSlab: StonecutterPlusRecipe("nCutter.recipe.acacia_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakSlab: StonecutterPlusRecipe("nCutter.recipe.dark_oak_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedSlab: StonecutterPlusRecipe("nCutter.recipe.warped_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_PLANKS
        )
    }

    data object CrimsonSlab: StonecutterPlusRecipe("nCutter.recipe.crimson_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangroveSlab: StonecutterPlusRecipe("nCutter.recipe.mangrove_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooSlab: StonecutterPlusRecipe("nCutter.recipe.bamboo_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object BambooMosaicSlab: StonecutterPlusRecipe("nCutter.recipe.bamboo_mosaic_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_MOSAIC_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_MOSAIC
        )
    }

    data object CherrySlab: StonecutterPlusRecipe("nCutter.recipe.cherry_slab.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_SLAB
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Fence */
    data object OakFence: StonecutterPlusRecipe("nCutter.recipe.oak_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceFence: StonecutterPlusRecipe("nCutter.recipe.spruce_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchFence: StonecutterPlusRecipe("nCutter.recipe.birch_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleFence: StonecutterPlusRecipe("nCutter.recipe.jungle_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_PLANKS
        )
    }

    data object AcaciaFence: StonecutterPlusRecipe("nCutter.recipe.acacia_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakFence: StonecutterPlusRecipe("nCutter.recipe.dark_oak_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedFence: StonecutterPlusRecipe("nCutter.recipe.warped_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_PLANKS
        )
    }

    data object CrimsonFence: StonecutterPlusRecipe("nCutter.recipe.crimson_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangroveFence: StonecutterPlusRecipe("nCutter.recipe.mangrove_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooFence: StonecutterPlusRecipe("nCutter.recipe.bamboo_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object CherryFence: StonecutterPlusRecipe("nCutter.recipe.cherry_fence.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_FENCE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Fence Gate */
    data object OakFenceGate: StonecutterPlusRecipe("nCutter.recipe.oak_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceFenceGate: StonecutterPlusRecipe("nCutter.recipe.spruce_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchFenceGate: StonecutterPlusRecipe("nCutter.recipe.birch_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleFenceGate: StonecutterPlusRecipe("nCutter.recipe.jungle_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_FENCE_GATE
        )
    }

    data object AcaciaFenceGate: StonecutterPlusRecipe("nCutter.recipe.acacia_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakFenceGate: StonecutterPlusRecipe("nCutter.recipe.dark_oak_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedFenceGate: StonecutterPlusRecipe("nCutter.recipe.warped_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_FENCE_GATE
        )
    }

    data object CrimsonFenceGate: StonecutterPlusRecipe("nCutter.recipe.crimson_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangroveFenceGate: StonecutterPlusRecipe("nCutter.recipe.mangrove_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooFenceGate: StonecutterPlusRecipe("nCutter.recipe.bamboo_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object CherryFenceGate: StonecutterPlusRecipe("nCutter.recipe.cherry_fence_gate.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_FENCE_GATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Door */
    data object OakDoor: StonecutterPlusRecipe("nCutter.recipe.oak_door.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceDoor: StonecutterPlusRecipe("nCutter.recipe.spruce_door.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchDoor: StonecutterPlusRecipe("nCutter.recipe.birch_door.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleDoor: StonecutterPlusRecipe("nCutter.recipe.jungle_door.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_PLANKS
        )
    }

    data object AcaciaDoor: StonecutterPlusRecipe("nCutter.recipe.acacia_door.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakDoor: StonecutterPlusRecipe("nCutter.recipe.dark_oak_door.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedDoor: StonecutterPlusRecipe("nCutter.recipe.warped_door.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_PLANKS
        )
    }

    data object CrimsonDoor: StonecutterPlusRecipe("nCutter.recipe.crimson_door.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangroveDoor: StonecutterPlusRecipe("nCutter.recipe.mangrove_door.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooDoor: StonecutterPlusRecipe("nCutter.recipe.bamboo_door.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object CherryDoor: StonecutterPlusRecipe("nCutter.recipe.cherry_door.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_DOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Trapdoor */
    data object OakTrapdoor: StonecutterPlusRecipe("nCutter.recipe.oak_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceTrapdoor: StonecutterPlusRecipe("nCutter.recipe.spruce_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchTrapdoor: StonecutterPlusRecipe("nCutter.recipe.birch_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleTrapdoor: StonecutterPlusRecipe("nCutter.recipe.jungle_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_PLANKS
        )
    }

    data object AcaciaTrapdoor: StonecutterPlusRecipe("nCutter.recipe.acacia_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakTrapdoor: StonecutterPlusRecipe("nCutter.recipe.dark_oak_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedTrapdoor: StonecutterPlusRecipe("nCutter.recipe.warped_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_PLANKS
        )
    }

    data object CrimsonTrapdoor: StonecutterPlusRecipe("nCutter.recipe.crimson_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangroveTrapdoor: StonecutterPlusRecipe("nCutter.recipe.mangrove_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooTrapdoor: StonecutterPlusRecipe("nCutter.recipe.bamboo_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object CherryTrapdoor: StonecutterPlusRecipe("nCutter.recipe.cherry_trapdoor.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_TRAPDOOR
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Button */
    data object OakButton: StonecutterPlusRecipe("nCutter.recipe.oak_button.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceButton: StonecutterPlusRecipe("nCutter.recipe.spruce_button.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchButton: StonecutterPlusRecipe("nCutter.recipe.birch_button.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleButton: StonecutterPlusRecipe("nCutter.recipe.jungle_button.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_PLANKS
        )
    }

    data object AcaciaButton: StonecutterPlusRecipe("nCutter.recipe.acacia_button.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakButton: StonecutterPlusRecipe("nCutter.recipe.dark_oak_button.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedButton: StonecutterPlusRecipe("nCutter.recipe.warped_button.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_PLANKS
        )
    }

    data object CrimsonButton: StonecutterPlusRecipe("nCutter.recipe.crimson_button.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangroveButton: StonecutterPlusRecipe("nCutter.recipe.mangrove_button.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooButton: StonecutterPlusRecipe("nCutter.recipe.bamboo_button.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object CherryButton: StonecutterPlusRecipe("nCutter.recipe.cherry_button.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_BUTTON
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Pressure Plate */
    data object OakPressurePlate: StonecutterPlusRecipe("nCutter.recipe.oak_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SprucePressurePlate: StonecutterPlusRecipe("nCutter.recipe.spruce_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchPressurePlate: StonecutterPlusRecipe("nCutter.recipe.birch_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JunglePressurePlate: StonecutterPlusRecipe("nCutter.recipe.jungle_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_PLANKS
        )
    }

    data object AcaciaPressurePlate: StonecutterPlusRecipe("nCutter.recipe.acacia_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakPressurePlate: StonecutterPlusRecipe("nCutter.recipe.dark_oak_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedPressurePlate: StonecutterPlusRecipe("nCutter.recipe.warped_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_PLANKS
        )
    }

    data object CrimsonPressurePlate: StonecutterPlusRecipe("nCutter.recipe.crimson_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangrovePressurePlate: StonecutterPlusRecipe("nCutter.recipe.mangrove_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooPressurePlate: StonecutterPlusRecipe("nCutter.recipe.bamboo_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object CherryPressurePlate: StonecutterPlusRecipe("nCutter.recipe.cherry_pressure_plate.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_PRESSURE_PLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Sign */
    data object OakSign: StonecutterPlusRecipe("nCutter.recipe.oak_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceSign: StonecutterPlusRecipe("nCutter.recipe.spruce_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchSign: StonecutterPlusRecipe("nCutter.recipe.birch_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleSign: StonecutterPlusRecipe("nCutter.recipe.jungle_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_SIGN
        )
    }

    data object AcaciaSign: StonecutterPlusRecipe("nCutter.recipe.acacia_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakSign: StonecutterPlusRecipe("nCutter.recipe.dark_oak_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object WarpedSign: StonecutterPlusRecipe("nCutter.recipe.warped_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.WARPED_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WARPED_PLANKS
        )
    }

    data object CrimsonSign: StonecutterPlusRecipe("nCutter.recipe.crimson_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.CRIMSON_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CRIMSON_PLANKS
        )
    }

    data object MangroveSign: StonecutterPlusRecipe("nCutter.recipe.mangrove_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooSign: StonecutterPlusRecipe("nCutter.recipe.bamboo_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object CherrySign: StonecutterPlusRecipe("nCutter.recipe.cherry_sign.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_SIGN
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Boat/Raft */
    data object OakBoat: StonecutterPlusRecipe("nCutter.recipe.oak_boat.key") {
        override val resultMaterial: NMaterial = NMaterial.OAK_BOAT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS
        )
    }

    data object SpruceBoat: StonecutterPlusRecipe("nCutter.recipe.spruce_boat.key") {
        override val resultMaterial: NMaterial = NMaterial.SPRUCE_BOAT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SPRUCE_PLANKS
        )
    }

    data object BirchBoat: StonecutterPlusRecipe("nCutter.recipe.birch_boat.key") {
        override val resultMaterial: NMaterial = NMaterial.BIRCH_BOAT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BIRCH_PLANKS
        )
    }

    data object JungleBoat: StonecutterPlusRecipe("nCutter.recipe.jungle_boat.key") {
        override val resultMaterial: NMaterial = NMaterial.JUNGLE_BOAT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.JUNGLE_PLANKS
        )
    }

    data object AcaciaBoat: StonecutterPlusRecipe("nCutter.recipe.acacia_boat.key") {
        override val resultMaterial: NMaterial = NMaterial.ACACIA_BOAT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ACACIA_PLANKS
        )
    }

    data object DarkOakBoat: StonecutterPlusRecipe("nCutter.recipe.dark_oak_boat.key") {
        override val resultMaterial: NMaterial = NMaterial.DARK_OAK_BOAT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.DARK_OAK_PLANKS
        )
    }

    data object MangroveBoat: StonecutterPlusRecipe("nCutter.recipe.mangrove_boat.key") {
        override val resultMaterial: NMaterial = NMaterial.MANGROVE_BOAT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MANGROVE_PLANKS
        )
    }

    data object BambooRaft: StonecutterPlusRecipe("nCutter.recipe.bamboo_raft.key") {
        override val resultMaterial: NMaterial = NMaterial.BAMBOO_RAFT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BAMBOO_PLANKS
        )
    }

    data object CherryBoat: StonecutterPlusRecipe("nCutter.recipe.cherry_boat.key") {
        override val resultMaterial: NMaterial = NMaterial.CHERRY_BOAT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHERRY_PLANKS
        )
    }

    /* Wooden Items */
    data object Stick: StonecutterPlusRecipe("nCutter.recipe.stick.key") {
        override val resultMaterial: NMaterial = NMaterial.STICK
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS, NMaterial.SPRUCE_PLANKS, NMaterial.BIRCH_PLANKS,
            NMaterial.JUNGLE_PLANKS, NMaterial.ACACIA_PLANKS, NMaterial.DARK_OAK_PLANKS, NMaterial.WARPED_PLANKS,
            NMaterial.CRIMSON_PLANKS, NMaterial.MANGROVE_PLANKS, NMaterial.BAMBOO_PLANKS, NMaterial.CRIMSON_PLANKS
        )
    }

    data object Ladder: StonecutterPlusRecipe("nCutter.recipe.ladder.key") {
        override val resultMaterial: NMaterial = NMaterial.LADDER
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS, NMaterial.SPRUCE_PLANKS, NMaterial.BIRCH_PLANKS,
            NMaterial.JUNGLE_PLANKS, NMaterial.ACACIA_PLANKS, NMaterial.DARK_OAK_PLANKS, NMaterial.WARPED_PLANKS,
            NMaterial.CRIMSON_PLANKS, NMaterial.MANGROVE_PLANKS, NMaterial.BAMBOO_PLANKS, NMaterial.CRIMSON_PLANKS
        )
    }

    data object Bowl: StonecutterPlusRecipe("nCutter.recipe.bowl.key") {
        override val resultMaterial: NMaterial = NMaterial.BOWL
        override val resultAmount: Int = 2
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_PLANKS, NMaterial.SPRUCE_PLANKS, NMaterial.BIRCH_PLANKS,
            NMaterial.JUNGLE_PLANKS, NMaterial.ACACIA_PLANKS, NMaterial.DARK_OAK_PLANKS, NMaterial.WARPED_PLANKS,
            NMaterial.CRIMSON_PLANKS, NMaterial.MANGROVE_PLANKS, NMaterial.BAMBOO_PLANKS, NMaterial.CRIMSON_PLANKS
        )
    }
}