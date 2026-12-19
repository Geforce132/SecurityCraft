package net.geforcemods.securitycraft;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class SCTags {
	private SCTags() {}

	public static class Blocks {
		private Blocks() {}

		public static final TagKey<Block> ALL_SECRET_SIGNS = tag("all_secret_signs");
		public static final TagKey<Block> REINFORCED_ACACIA_LOGS = BlockItems.REINFORCED_ACACIA_LOGS.block();
		public static final TagKey<Block> REINFORCED_BAMBOO_BLOCKS = BlockItems.REINFORCED_BAMBOO_BLOCKS.block();
		public static final TagKey<Block> REINFORCED_BARS = BlockItems.REINFORCED_BARS.block();
		public static final TagKey<Block> REINFORCED_BIRCH_LOGS = BlockItems.REINFORCED_BIRCH_LOGS.block();
		public static final TagKey<Block> REINFORCED_BUTTONS = BlockItems.REINFORCED_BUTTONS.block();
		public static final TagKey<Block> REINFORCED_CAULDRONS = tag("reinforced/cauldrons");
		public static final TagKey<Block> REINFORCED_CHAINS = tag("reinforced/chains");
		public static final TagKey<Block> REINFORCED_CHERRY_LOGS = BlockItems.REINFORCED_CHERRY_LOGS.block();
		public static final TagKey<Block> REINFORCED_COBBLESTONE = BlockItems.REINFORCED_COBBLESTONE.block();
		public static final TagKey<Block> REINFORCED_CONCRETE = BlockItems.REINFORCED_CONCRETE.block();
		public static final TagKey<Block> REINFORCED_CRIMSON_STEMS = BlockItems.REINFORCED_CRIMSON_STEMS.block();
		public static final TagKey<Block> REINFORCED_DARK_OAK_LOGS = BlockItems.REINFORCED_DARK_OAK_LOGS.block();
		public static final TagKey<Block> REINFORCED_DIRT = BlockItems.REINFORCED_DIRT.block();
		public static final TagKey<Block> REINFORCED_END_STONES = BlockItems.REINFORCED_END_STONES.block();
		public static final TagKey<Block> REINFORCED_FENCES = BlockItems.REINFORCED_FENCES.block();
		public static final TagKey<Block> REINFORCED_FENCE_GATES = tag("reinforced/fence_gates");
		public static final TagKey<Block> REINFORCED_GLASS_PANES = BlockItems.REINFORCED_GLASS_PANES.block();
		public static final TagKey<Block> REINFORCED_GLAZED_TERRACOTTA = BlockItems.REINFORCED_GLAZED_TERRACOTTA.block();
		public static final TagKey<Block> REINFORCED_GRASS_BLOCKS = BlockItems.REINFORCED_GRASS_BLOCKS.block();
		public static final TagKey<Block> REINFORCED_ICE = BlockItems.REINFORCED_ICE.block();
		public static final TagKey<Block> REINFORCED_JUNGLE_LOGS = BlockItems.REINFORCED_JUNGLE_LOGS.block();
		public static final TagKey<Block> REINFORCED_LOGS = BlockItems.REINFORCED_LOGS.block();
		public static final TagKey<Block> REINFORCED_MANGROVE_LOGS = BlockItems.REINFORCED_MANGROVE_LOGS.block();
		public static final TagKey<Block> REINFORCED_MOSS_BLOCKS = BlockItems.REINFORCED_MOSS_BLOCKS.block();
		public static final TagKey<Block> REINFORCED_MUD = BlockItems.REINFORCED_MUD.block();
		public static final TagKey<Block> REINFORCED_NYLIUM = BlockItems.REINFORCED_NYLIUM.block();
		public static final TagKey<Block> REINFORCED_OAK_LOGS = BlockItems.REINFORCED_OAK_LOGS.block();
		public static final TagKey<Block> REINFORCED_PALE_OAK_LOGS = BlockItems.REINFORCED_PALE_OAK_LOGS.block();
		public static final TagKey<Block> REINFORCED_PLANKS = BlockItems.REINFORCED_PLANKS.block();
		public static final TagKey<Block> REINFORCED_PRESSURE_PLATES = BlockItems.REINFORCED_PRESSURE_PLATES.block();
		public static final TagKey<Block> REINFORCED_SAND = BlockItems.REINFORCED_SAND.block();
		public static final TagKey<Block> REINFORCED_SLABS = BlockItems.REINFORCED_SLABS.block();
		public static final TagKey<Block> REINFORCED_SPRUCE_LOGS = BlockItems.REINFORCED_SPRUCE_LOGS.block();
		public static final TagKey<Block> REINFORCED_STAIRS = BlockItems.REINFORCED_STAIRS.block();
		public static final TagKey<Block> REINFORCED_STONE = BlockItems.REINFORCED_STONE.block();
		public static final TagKey<Block> REINFORCED_STONE_BRICKS = BlockItems.REINFORCED_STONE_BRICKS.block();
		public static final TagKey<Block> REINFORCED_STONE_PRESSURE_PLATES = BlockItems.REINFORCED_STONE_PRESSURE_PLATES.block();
		public static final TagKey<Block> REINFORCED_TERRACOTTA = BlockItems.REINFORCED_TERRACOTTA.block();
		public static final TagKey<Block> REINFORCED_WALLS = BlockItems.REINFORCED_WALLS.block();
		public static final TagKey<Block> REINFORCED_WARPED_STEMS = BlockItems.REINFORCED_WARPED_STEMS.block();
		public static final TagKey<Block> REINFORCED_WOODEN_BUTTONS = BlockItems.REINFORCED_WOODEN_BUTTONS.block();
		public static final TagKey<Block> REINFORCED_WOODEN_FENCES = BlockItems.REINFORCED_WOODEN_FENCES.block();
		public static final TagKey<Block> REINFORCED_WOODEN_FENCE_GATES = BlockItems.REINFORCED_WOODEN_FENCE_GATES.block();
		public static final TagKey<Block> REINFORCED_WOODEN_PRESSURE_PLATES = BlockItems.REINFORCED_WOODEN_PRESSURE_PLATES.block();
		public static final TagKey<Block> REINFORCED_WOODEN_SHELVES = BlockItems.REINFORCED_WOODEN_SHELVES.block();
		public static final TagKey<Block> REINFORCED_WOODEN_SLABS = BlockItems.REINFORCED_WOODEN_SLABS.block();
		public static final TagKey<Block> REINFORCED_WOODEN_STAIRS = BlockItems.REINFORCED_WOODEN_STAIRS.block();
		public static final TagKey<Block> REINFORCED_WOOL = BlockItems.REINFORCED_WOOL.block();
		public static final TagKey<Block> REINFORCED_WOOL_CARPETS = BlockItems.REINFORCED_WOOL_CARPETS.block();
		public static final TagKey<Block> SECRET_CEILING_HANGING_SIGNS = tag("secret_ceiling_hanging_signs");
		public static final TagKey<Block> SECRET_HANGING_SIGNS = tag("secret_hanging_signs");
		public static final TagKey<Block> SECRET_SIGNS = tag("secret_signs");
		public static final TagKey<Block> SECRET_STANDING_SIGNS = tag("secret_standing_signs");
		public static final TagKey<Block> SECRET_WALL_HANGING_SIGNS = tag("secret_wall_hanging_signs");
		public static final TagKey<Block> SECRET_WALL_SIGNS = tag("secret_wall_signs");
		public static final TagKey<Block> SUSPICIOUS_MINES = tag("suspicious_mines");

		private static TagKey<Block> tag(String name) {
			return BlockTags.create(SecurityCraft.resLoc(name));
		}
	}

	public static class DamageTypes {
		private DamageTypes() {}

		public static final TagKey<DamageType> SECURITY_SEA_BOAT_VULNERABLE_TO = tag("security_sea_boat_vulnerable_to");

		private static TagKey<DamageType> tag(String name) {
			return TagKey.create(Registries.DAMAGE_TYPE, SecurityCraft.resLoc(name));
		}
	}

	public static class Items {
		private Items() {}

		public static final TagKey<Item> CAN_INTERACT_WITH_DOORS = tag("can_interact_with_doors");
		public static final TagKey<Item> KEYCARDS = tag("keycards");
		public static final TagKey<Item> KEYCARD_HOLDER_CAN_HOLD = tag("keycard_holder_can_hold");
		public static final TagKey<Item> MODULES = tag("modules");
		public static final TagKey<Item> REINFORCED_ACACIA_LOGS = BlockItems.REINFORCED_ACACIA_LOGS.item();
		public static final TagKey<Item> REINFORCED_BAMBOO_BLOCKS = BlockItems.REINFORCED_BAMBOO_BLOCKS.item();
		public static final TagKey<Item> REINFORCED_BARS = BlockItems.REINFORCED_BARS.item();
		public static final TagKey<Item> REINFORCED_BIRCH_LOGS = BlockItems.REINFORCED_BIRCH_LOGS.item();
		public static final TagKey<Item> REINFORCED_BUTTONS = BlockItems.REINFORCED_BUTTONS.item();
		public static final TagKey<Item> REINFORCED_CHERRY_LOGS = BlockItems.REINFORCED_CHERRY_LOGS.item();
		public static final TagKey<Item> REINFORCED_COBBLESTONE = BlockItems.REINFORCED_COBBLESTONE.item();
		public static final TagKey<Item> REINFORCED_CONCRETE = BlockItems.REINFORCED_CONCRETE.item();
		public static final TagKey<Item> REINFORCED_CRIMSON_STEMS = BlockItems.REINFORCED_CRIMSON_STEMS.item();
		public static final TagKey<Item> REINFORCED_DARK_OAK_LOGS = BlockItems.REINFORCED_DARK_OAK_LOGS.item();
		public static final TagKey<Item> REINFORCED_DIRT = BlockItems.REINFORCED_DIRT.item();
		public static final TagKey<Item> REINFORCED_END_STONES = BlockItems.REINFORCED_END_STONES.item();
		public static final TagKey<Item> REINFORCED_FENCES = BlockItems.REINFORCED_FENCES.item();
		public static final TagKey<Item> REINFORCED_FENCE_GATES = tag("reinforced/fence_gates");
		public static final TagKey<Item> REINFORCED_GLASS_PANES = BlockItems.REINFORCED_GLASS_PANES.item();
		public static final TagKey<Item> REINFORCED_GLAZED_TERRACOTTA = BlockItems.REINFORCED_GLAZED_TERRACOTTA.item();
		public static final TagKey<Item> REINFORCED_GRASS_BLOCKS = BlockItems.REINFORCED_GRASS_BLOCKS.item();
		public static final TagKey<Item> REINFORCED_ICE = BlockItems.REINFORCED_ICE.item();
		public static final TagKey<Item> REINFORCED_JUNGLE_LOGS = BlockItems.REINFORCED_JUNGLE_LOGS.item();
		public static final TagKey<Item> REINFORCED_LOGS = BlockItems.REINFORCED_LOGS.item();
		public static final TagKey<Item> REINFORCED_MANGROVE_LOGS = BlockItems.REINFORCED_MANGROVE_LOGS.item();
		public static final TagKey<Item> REINFORCED_MOSS_BLOCKS = BlockItems.REINFORCED_MOSS_BLOCKS.item();
		public static final TagKey<Item> REINFORCED_MUD = BlockItems.REINFORCED_MUD.item();
		public static final TagKey<Item> REINFORCED_NYLIUM = BlockItems.REINFORCED_NYLIUM.item();
		public static final TagKey<Item> REINFORCED_OAK_LOGS = BlockItems.REINFORCED_OAK_LOGS.item();
		public static final TagKey<Item> REINFORCED_PALE_OAK_LOGS = BlockItems.REINFORCED_PALE_OAK_LOGS.item();
		public static final TagKey<Item> REINFORCED_PLANKS = BlockItems.REINFORCED_PLANKS.item();
		public static final TagKey<Item> REINFORCED_PRESSURE_PLATES = BlockItems.REINFORCED_PRESSURE_PLATES.item();
		public static final TagKey<Item> REINFORCED_SAND = BlockItems.REINFORCED_SAND.item();
		public static final TagKey<Item> REINFORCED_SLABS = BlockItems.REINFORCED_SLABS.item();
		public static final TagKey<Item> REINFORCED_SPRUCE_LOGS = BlockItems.REINFORCED_SPRUCE_LOGS.item();
		public static final TagKey<Item> REINFORCED_STAIRS = BlockItems.REINFORCED_STAIRS.item();
		public static final TagKey<Item> REINFORCED_STONE = BlockItems.REINFORCED_STONE.item();
		public static final TagKey<Item> REINFORCED_STONE_BRICKS = BlockItems.REINFORCED_STONE_BRICKS.item();
		public static final TagKey<Item> REINFORCED_STONE_CRAFTING_MATERIALS = tag("reinforced/stone_crafting_materials");
		public static final TagKey<Item> REINFORCED_STONE_PRESSURE_PLATES = tag("reinforced/stone_pressure_plates");
		public static final TagKey<Item> REINFORCED_TERRACOTTA = BlockItems.REINFORCED_TERRACOTTA.item();
		public static final TagKey<Item> REINFORCED_WARPED_STEMS = BlockItems.REINFORCED_WARPED_STEMS.item();
		public static final TagKey<Item> REINFORCED_WOODEN_BUTTONS = BlockItems.REINFORCED_WOODEN_BUTTONS.item();
		public static final TagKey<Item> REINFORCED_WOODEN_FENCES = BlockItems.REINFORCED_WOODEN_FENCES.item();
		public static final TagKey<Item> REINFORCED_WOODEN_FENCE_GATES = BlockItems.REINFORCED_WOODEN_FENCE_GATES.item();
		public static final TagKey<Item> REINFORCED_WOODEN_PRESSURE_PLATES = BlockItems.REINFORCED_WOODEN_PRESSURE_PLATES.item();
		public static final TagKey<Item> REINFORCED_WOODEN_SHELVES = BlockItems.REINFORCED_WOODEN_SHELVES.item();
		public static final TagKey<Item> REINFORCED_WOODEN_SLABS = BlockItems.REINFORCED_WOODEN_SLABS.item();
		public static final TagKey<Item> REINFORCED_WOODEN_STAIRS = BlockItems.REINFORCED_WOODEN_STAIRS.item();
		public static final TagKey<Item> REINFORCED_WOOL = BlockItems.REINFORCED_WOOL.item();
		public static final TagKey<Item> REINFORCED_WOOL_CARPETS = BlockItems.REINFORCED_WOOL_CARPETS.item();
		public static final TagKey<Item> SECRET_HANGING_SIGNS = tag("secret_hanging_signs");
		public static final TagKey<Item> SECRET_SIGNS = tag("secret_signs");
		public static final TagKey<Item> SULFUR_CUBE_ARCHETYPE_REINFORCED = tag("sulfur_cube_archetype/reinforced");

		private static TagKey<Item> tag(String name) {
			return ItemTags.create(SecurityCraft.resLoc(name));
		}
	}

	public static class BlockItems {
		public static final BlockItemTagId REINFORCED_ACACIA_LOGS = tag("reinforced/acacia_logs");
		public static final BlockItemTagId REINFORCED_BAMBOO_BLOCKS = tag("reinforced/bamboo_blocks");
		public static final BlockItemTagId REINFORCED_BARS = tag("reinforced/bars");
		public static final BlockItemTagId REINFORCED_BIRCH_LOGS = tag("reinforced/birch_logs");
		public static final BlockItemTagId REINFORCED_BUTTONS = tag("reinforced/buttons");
		public static final BlockItemTagId REINFORCED_CHERRY_LOGS = tag("reinforced/cherry_logs");
		public static final BlockItemTagId REINFORCED_COBBLESTONE = tag("reinforced/cobblestone");
		public static final BlockItemTagId REINFORCED_CONCRETE = tag("reinforced/concrete");
		public static final BlockItemTagId REINFORCED_CRIMSON_STEMS = tag("reinforced/crimson_stems");
		public static final BlockItemTagId REINFORCED_DARK_OAK_LOGS = tag("reinforced/dark_oak_logs");
		public static final BlockItemTagId REINFORCED_DIRT = tag("reinforced/dirt");
		public static final BlockItemTagId REINFORCED_END_STONES = tag("reinforced/end_stones");
		public static final BlockItemTagId REINFORCED_FENCES = tag("reinforced/fences");
		public static final BlockItemTagId REINFORCED_GLASS_PANES = tag("reinforced/glass_panes");
		public static final BlockItemTagId REINFORCED_GLAZED_TERRACOTTA = tag("reinforced/glazed_terracotta");
		public static final BlockItemTagId REINFORCED_GRASS_BLOCKS = tag("reinforced/grass_blocks");
		public static final BlockItemTagId REINFORCED_ICE = tag("reinforced/ice");
		public static final BlockItemTagId REINFORCED_JUNGLE_LOGS = tag("reinforced/jungle_logs");
		public static final BlockItemTagId REINFORCED_LOGS = tag("reinforced/logs");
		public static final BlockItemTagId REINFORCED_MANGROVE_LOGS = tag("reinforced/mangrove_logs");
		public static final BlockItemTagId REINFORCED_MOSS_BLOCKS = tag("reinforced/moss_blocks");
		public static final BlockItemTagId REINFORCED_MUD = tag("reinforced/mud");
		public static final BlockItemTagId REINFORCED_NYLIUM = tag("reinforced/nylium");
		public static final BlockItemTagId REINFORCED_OAK_LOGS = tag("reinforced/oak_logs");
		public static final BlockItemTagId REINFORCED_PALE_OAK_LOGS = tag("reinforced/pale_oak_logs");
		public static final BlockItemTagId REINFORCED_PLANKS = tag("reinforced/planks");
		public static final BlockItemTagId REINFORCED_PRESSURE_PLATES = tag("reinforced/pressure_plates");
		public static final BlockItemTagId REINFORCED_SAND = tag("reinforced/sand");
		public static final BlockItemTagId REINFORCED_SLABS = tag("reinforced/slabs");
		public static final BlockItemTagId REINFORCED_SPRUCE_LOGS = tag("reinforced/spruce_logs");
		public static final BlockItemTagId REINFORCED_STAIRS = tag("reinforced/stairs");
		public static final BlockItemTagId REINFORCED_STONE = tag("reinforced/stone");
		public static final BlockItemTagId REINFORCED_STONE_BRICKS = tag("reinforced/stone_bricks");
		public static final BlockItemTagId REINFORCED_STONE_PRESSURE_PLATES = tag("reinforced/stone_pressure_plates");
		public static final BlockItemTagId REINFORCED_TERRACOTTA = tag("reinforced/terracotta");
		public static final BlockItemTagId REINFORCED_WALLS = tag("reinforced/walls");
		public static final BlockItemTagId REINFORCED_WARPED_STEMS = tag("reinforced/warped_stems");
		public static final BlockItemTagId REINFORCED_WOODEN_BUTTONS = tag("reinforced/wooden_buttons");
		public static final BlockItemTagId REINFORCED_WOODEN_FENCES = tag("reinforced/wooden_fences");
		public static final BlockItemTagId REINFORCED_WOODEN_FENCE_GATES = tag("reinforced/wooden_fence_gates");
		public static final BlockItemTagId REINFORCED_WOODEN_PRESSURE_PLATES = tag("reinforced/wooden_pressure_plates");
		public static final BlockItemTagId REINFORCED_WOODEN_SHELVES = tag("reinforced/wooden_shelves");
		public static final BlockItemTagId REINFORCED_WOODEN_SLABS = tag("reinforced/wooden_slabs");
		public static final BlockItemTagId REINFORCED_WOODEN_STAIRS = tag("reinforced/wooden_stairs");
		public static final BlockItemTagId REINFORCED_WOOL = tag("reinforced/wool");
		public static final BlockItemTagId REINFORCED_WOOL_CARPETS = tag("reinforced/wool_carpets");

		private static BlockItemTagId tag(String name) {
			return BlockItemTagId.create(SecurityCraft.resLoc(name), SecurityCraft.resLoc(name));
		}
	}
}
