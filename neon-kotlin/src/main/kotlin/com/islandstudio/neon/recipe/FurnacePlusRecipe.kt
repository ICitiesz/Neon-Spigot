package com.islandstudio.neon.recipe

import com.islandstudio.neon.rework.recipe.RecipeBuilder
import com.islandstudio.neon.rework.recipe.RecipeProvider
import com.islandstudio.neon.shared.rework.core.di.IComponentProvider
import com.islandstudio.neon.shared.rework.core.io.resource.InternalResource
import org.bukkit.inventory.*

sealed class FurnacePlusRecipe(keyName: String): RecipeBuilder(FurnacePlusRecipe, keyName), IComponentProvider {
    companion object: RecipeProvider<FurnacePlusRecipe>(FurnacePlusRecipe::class, InternalResource.FurnacePlusRecipeDataKey);

    override fun buildRecipe(): Recipe? {
        return resultMaterial.bukkitMaterial?.let {
            val resultItem = ItemStack(it, resultAmount)
            val ingredients = RecipeChoice.MaterialChoice(ingredients.map { ingreditentMaterial -> ingreditentMaterial.bukkitMaterial })
            val serverResultRecipe = pluginContext.getServer().getRecipesFor(resultItem)

            val furnaceRecipe = serverResultRecipe.find { serverFurnaceRecipe ->
                serverFurnaceRecipe.toString().contains("FurnaceRecipe")
            }?.let { serverFurnaceRecipe -> serverFurnaceRecipe as FurnaceRecipe }

            var expDrop = furnaceRecipe?.experience ?: 0f
            var smeltingTime = furnaceRecipe?.cookingTime?.div(2) ?: 0

            if (furnaceRecipe == null) {
                when(this) {
                    IronBlock, CopperBlock -> {
                        expDrop = 0.7f * 9
                        smeltingTime = 140
                    }

                    GoldBlock -> {
                        expDrop = 1f * 9
                        smeltingTime = 140
                    }

                    else -> return null
                }
            }

            BlastingRecipe(dataKey, resultItem, ingredients, expDrop, smeltingTime)
        }
    }

    /* General Smeltable Items */
    data object Glass: FurnacePlusRecipe("nSmelter.recipe.glass.key") {
        override val resultMaterial: NMaterial = NMaterial.GLASS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SAND, NMaterial.RED_SAND
        )
    }

    data object Stone: FurnacePlusRecipe("nSmelter.recipe.stone.key") {
        override val resultMaterial: NMaterial = NMaterial.STONE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.COBBLESTONE
        )
    }

    data object Deepslate: FurnacePlusRecipe("nSmelter.recipe.deepslate.key") {
        override val resultMaterial: NMaterial = NMaterial.DEEPSLATE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.COBBLED_DEEPSLATE
        )
    }

    data object SmoothSandstone: FurnacePlusRecipe("nSmelter.recipe.smooth_sandstone.key") {
        override val resultMaterial: NMaterial = NMaterial.SMOOTH_SANDSTONE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.SANDSTONE
        )
    }

    data object SmoothRedSandstone: FurnacePlusRecipe("nSmelter.recipe.smooth_red_sandstone.key") {
        override val resultMaterial: NMaterial = NMaterial.SMOOTH_RED_SANDSTONE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.RED_SANDSTONE
        )
    }

    data object SmoothStone: FurnacePlusRecipe("nSmelter.recipe.smooth_stone.key") {
        override val resultMaterial: NMaterial = NMaterial.SMOOTH_STONE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.STONE
        )
    }

    data object SmoothQuartz: FurnacePlusRecipe("nSmelter.recipe.smooth_quartz.key") {
        override val resultMaterial: NMaterial = NMaterial.SMOOTH_QUARTZ
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.QUARTZ_BLOCK
        )
    }

    data object Brick: FurnacePlusRecipe("nSmelter.recipe.brick.key") {
        override val resultMaterial: NMaterial = NMaterial.BRICK
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CLAY_BALL
        )
    }

    data object NetherBrick: FurnacePlusRecipe("nSmelter.recipe.nether_brick.key") {
        override val resultMaterial: NMaterial = NMaterial.NETHER_BRICK
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.NETHERRACK
        )
    }

    data object CrackedNetherBricks: FurnacePlusRecipe("nSmelter.recipe.cracked_nether_bricks.key") {
        override val resultMaterial: NMaterial = NMaterial.CRACKED_NETHER_BRICKS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.NETHER_BRICKS
        )
    }

    data object Terracotta: FurnacePlusRecipe("nSmelter.recipe.terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CLAY
        )
    }

    data object CrackedStoneBricks: FurnacePlusRecipe("nSmelter.recipe.cracked_stone_bricks.key") {
        override val resultMaterial: NMaterial = NMaterial.CRACKED_STONE_BRICKS
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.STONE_BRICKS
        )
    }

    data object PoppedChorusFruit: FurnacePlusRecipe("nSmelter.recipe.popped_chorus_fruit.key") {
        override val resultMaterial: NMaterial = NMaterial.POPPED_CHORUS_FRUIT
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CHORUS_FRUIT
        )
    }

    data object Sponge: FurnacePlusRecipe("nSmelter.recipe.sponge.key") {
        override val resultMaterial: NMaterial = NMaterial.SPONGE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WET_SPONGE
        )
    }

    data object Charcoal: FurnacePlusRecipe("nSmelter.recipe.charcoal.key") {
        override val resultMaterial: NMaterial = NMaterial.CHARCOAL
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.OAK_WOOD, NMaterial.SPRUCE_WOOD, NMaterial.BIRCH_WOOD, NMaterial.JUNGLE_WOOD,
            NMaterial.ACACIA_WOOD, NMaterial.DARK_OAK_WOOD, NMaterial.MANGROVE_WOOD, NMaterial.CHERRY_WOOD,
            NMaterial.OAK_LOG, NMaterial.SPRUCE_LOG, NMaterial.BIRCH_LOG, NMaterial.JUNGLE_LOG, NMaterial.ACACIA_LOG,
            NMaterial.DARK_OAK_LOG, NMaterial.MANGROVE_LOG, NMaterial.CHERRY_LOG, NMaterial.STRIPPED_OAK_WOOD,
            NMaterial.STRIPPED_SPRUCE_WOOD, NMaterial.STRIPPED_BIRCH_WOOD, NMaterial.STRIPPED_JUNGLE_WOOD,
            NMaterial.STRIPPED_ACACIA_WOOD, NMaterial.STRIPPED_DARK_OAK_WOOD, NMaterial.STRIPPED_MANGROVE_WOOD,
            NMaterial.STRIPPED_CHERRY_WOOD, NMaterial.STRIPPED_OAK_LOG, NMaterial.STRIPPED_SPRUCE_LOG,
            NMaterial.STRIPPED_BIRCH_LOG, NMaterial.STRIPPED_JUNGLE_LOG, NMaterial.STRIPPED_ACACIA_LOG,
            NMaterial.STRIPPED_DARK_OAK_LOG, NMaterial.STRIPPED_MANGROVE_LOG, NMaterial.STRIPPED_CHERRY_LOG
        )
    }

    /* Ore Block */
    data object IronBlock: FurnacePlusRecipe("nSmelter.recipe.iron_block.key") {
        override val resultMaterial: NMaterial = NMaterial.IRON_BLOCK
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.RAW_IRON_BLOCK
        )
    }

    data object CopperBlock: FurnacePlusRecipe("nSmelter.recipe.copper_block.key") {
        override val resultMaterial: NMaterial = NMaterial.COPPER_BLOCK
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.RAW_COPPER_BLOCK
        )
    }

    data object GoldBlock: FurnacePlusRecipe("nSmelter.recipe.gold_block.key") {
        override val resultMaterial: NMaterial = NMaterial.GOLD_BLOCK
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.RAW_GOLD_BLOCK
        )
    }

    /* Dye */
    data object GreenDye: FurnacePlusRecipe("nSmelter.recipe.green_dye.key") {
        override val resultMaterial: NMaterial = NMaterial.GREEN_DYE
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CACTUS
        )
    }

    data object LimeDye: FurnacePlusRecipe("nSmelter.recipe.lime_dye.key") {
        override val resultMaterial: NMaterial = NMaterial.LIME_DYE
        override val ingredients: HashSet<NMaterial> =setIngredients(
            NMaterial.SEA_PICKLE
        )
    }

    /* Colored Glazed Terracotta */
    data object WhiteGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.white_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.WHITE_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.WHITE_TERRACOTTA
        )
    }

    data object OrangeGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.orange_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.ORANGE_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.ORANGE_TERRACOTTA
        )
    }

    data object MagentaGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.magenta_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.MAGENTA_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.MAGENTA_TERRACOTTA
        )
    }

    data object LightBlueGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.light_blue_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.LIGHT_BLUE_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.LIGHT_BLUE_TERRACOTTA
        )
    }

    data object YellowGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.yellow_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.YELLOW_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.YELLOW_TERRACOTTA
        )
    }

    data object LimeGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.lime_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.LIME_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.LIME_TERRACOTTA
        )
    }

    data object PinkGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.pink_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.PINK_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.PINK_TERRACOTTA
        )
    }

    data object GrayGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.gray_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.GRAY_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.GRAY_TERRACOTTA
        )
    }

    data object LightGrayGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.light_gray_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.LIGHT_GRAY_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.LIGHT_GRAY_TERRACOTTA
        )
    }

    data object CyanGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.cyan_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.CYAN_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.CYAN_TERRACOTTA
        )
    }

    data object PurpleGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.purple_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.PURPLE_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.PURPLE_TERRACOTTA
        )
    }

    data object BlueGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.blue_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.BLUE_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BLUE_TERRACOTTA
        )
    }

    data object BrownGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.brown_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.BROWN_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BROWN_TERRACOTTA
        )
    }

    data object GreenGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.green_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.GREEN_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.GREEN_TERRACOTTA
        )
    }

    data object RedGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.red_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.RED_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.RED_TERRACOTTA
        )
    }

    data object BlackGlazedTerracotta: FurnacePlusRecipe("nSmelter.recipe.black_glazed_terracotta.key") {
        override val resultMaterial: NMaterial = NMaterial.BLACK_GLAZED_TERRACOTTA
        override val ingredients: HashSet<NMaterial> = setIngredients(
            NMaterial.BLACK_TERRACOTTA
        )
    }
}