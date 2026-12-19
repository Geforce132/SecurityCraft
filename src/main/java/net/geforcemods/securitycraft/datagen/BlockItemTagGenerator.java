package net.geforcemods.securitycraft.datagen;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

import net.geforcemods.securitycraft.SCContent;
import net.geforcemods.securitycraft.SCTags;
import net.geforcemods.securitycraft.SCTags.BlockItems;
import net.geforcemods.securitycraft.blocks.reinforced.ReinforcedSlabBlock;
import net.geforcemods.securitycraft.blocks.reinforced.ReinforcedStairsBlock;
import net.geforcemods.securitycraft.blocks.reinforced.ReinforcedWallBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Group;
import net.minecraft.world.level.block.WeatheringCopperCollection;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;

@SuppressWarnings("unchecked")
public class BlockItemTagGenerator extends BlockItemTagsProvider {
	protected BlockItemTagGenerator(Function<BlockItemTagId, CombinedAppender> tagSupplier) {
		super(tagSupplier);
	}

	@Override
	protected void run() {
		//@formatter:off
		List<ResourceKey<Block>> woodenSlabs = Arrays.asList(
				SCContent.REINFORCED_OAK_SLAB.key(),
				SCContent.REINFORCED_SPRUCE_SLAB.key(),
				SCContent.REINFORCED_BIRCH_SLAB.key(),
				SCContent.REINFORCED_JUNGLE_SLAB.key(),
				SCContent.REINFORCED_ACACIA_SLAB.key(),
				SCContent.REINFORCED_DARK_OAK_SLAB.key(),
				SCContent.REINFORCED_MANGROVE_SLAB.key(),
				SCContent.REINFORCED_CHERRY_SLAB.key(),
				SCContent.REINFORCED_PALE_OAK_SLAB.key(),
				SCContent.REINFORCED_BAMBOO_SLAB.key(),
				SCContent.REINFORCED_BAMBOO_MOSAIC_SLAB.key(),
				SCContent.REINFORCED_CRIMSON_SLAB.key(),
				SCContent.REINFORCED_WARPED_SLAB.key());
		List<ResourceKey<Block>> woodenStairs = Arrays.asList(
				SCContent.REINFORCED_OAK_STAIRS.key(),
				SCContent.REINFORCED_SPRUCE_STAIRS.key(),
				SCContent.REINFORCED_BIRCH_STAIRS.key(),
				SCContent.REINFORCED_JUNGLE_STAIRS.key(),
				SCContent.REINFORCED_ACACIA_STAIRS.key(),
				SCContent.REINFORCED_DARK_OAK_STAIRS.key(),
				SCContent.REINFORCED_MANGROVE_STAIRS.key(),
				SCContent.REINFORCED_CHERRY_STAIRS.key(),
				SCContent.REINFORCED_PALE_OAK_STAIRS.key(),
				SCContent.REINFORCED_BAMBOO_STAIRS.key(),
				SCContent.REINFORCED_BAMBOO_MOSAIC_STAIRS.key(),
				SCContent.REINFORCED_CRIMSON_STAIRS.key(),
				SCContent.REINFORCED_WARPED_STAIRS.key());
		//@formatter:on

		blockItemTag(SCTags.BlockItems.REINFORCED_ACACIA_LOGS).add(
				SCContent.REINFORCED_ACACIA_LOG.key(),
				SCContent.REINFORCED_ACACIA_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_ACACIA_LOG.key(),
				SCContent.REINFORCED_STRIPPED_ACACIA_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_BAMBOO_BLOCKS).add(
				SCContent.REINFORCED_BAMBOO_BLOCK.key(),
				SCContent.REINFORCED_STRIPPED_BAMBOO_BLOCK.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_BARS)
				.add(SCContent.REINFORCED_IRON_BARS.key())
				.addAll(SCContent.REINFORCED_COPPER_BARS);
		blockItemTag(SCTags.BlockItems.REINFORCED_BIRCH_LOGS).add(
				SCContent.REINFORCED_BIRCH_LOG.key(),
				SCContent.REINFORCED_BIRCH_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_BIRCH_LOG.key(),
				SCContent.REINFORCED_STRIPPED_BIRCH_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_BUTTONS).addTag(SCTags.BlockItems.REINFORCED_WOODEN_BUTTONS).add(
				SCContent.REINFORCED_STONE_BUTTON.key(),
				SCContent.REINFORCED_POLISHED_BLACKSTONE_BUTTON.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_CHERRY_LOGS).add(
				SCContent.REINFORCED_CHERRY_LOG.key(),
				SCContent.REINFORCED_CHERRY_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_CHERRY_LOG.key(),
				SCContent.REINFORCED_STRIPPED_CHERRY_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_COBBLESTONE).add(
				SCContent.REINFORCED_COBBLESTONE.key(),
				SCContent.REINFORCED_MOSSY_COBBLESTONE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_CONCRETE).addAll(SCContent.REINFORCED_CONCRETE);
		blockItemTag(SCTags.BlockItems.REINFORCED_CRIMSON_STEMS).add(
				SCContent.REINFORCED_CRIMSON_STEM.key(),
				SCContent.REINFORCED_CRIMSON_HYPHAE.key(),
				SCContent.REINFORCED_STRIPPED_CRIMSON_STEM.key(),
				SCContent.REINFORCED_STRIPPED_CRIMSON_HYPHAE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_DARK_OAK_LOGS).add(
				SCContent.REINFORCED_DARK_OAK_LOG.key(),
				SCContent.REINFORCED_DARK_OAK_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_DARK_OAK_LOG.key(),
				SCContent.REINFORCED_STRIPPED_DARK_OAK_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_DIRT).add(
				SCContent.REINFORCED_DIRT.key(),
				SCContent.REINFORCED_COARSE_DIRT.key(),
				SCContent.REINFORCED_ROOTED_DIRT.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_END_STONES).add(
				SCContent.REINFORCED_END_STONE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_FENCES).addTag(SCTags.BlockItems.REINFORCED_WOODEN_FENCES).add(
				SCContent.REINFORCED_NETHER_BRICK_FENCE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_GLASS_PANES)
				.add(SCContent.REINFORCED_GLASS_PANE.key())
				.addAll(SCContent.REINFORCED_STAINED_GLASS_PANE);
		blockItemTag(SCTags.BlockItems.REINFORCED_GLAZED_TERRACOTTA).addAll(SCContent.REINFORCED_GLAZED_TERRACOTTA);
		blockItemTag(SCTags.BlockItems.REINFORCED_GRASS_BLOCKS).add(
				SCContent.REINFORCED_GRASS_BLOCK.key(),
				SCContent.REINFORCED_PODZOL.key(),
				SCContent.REINFORCED_MYCELIUM.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_ICE).add(
				SCContent.REINFORCED_ICE.key(),
				SCContent.REINFORCED_PACKED_ICE.key(),
				SCContent.REINFORCED_BLUE_ICE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_JUNGLE_LOGS).add(
				SCContent.REINFORCED_JUNGLE_LOG.key(),
				SCContent.REINFORCED_JUNGLE_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_JUNGLE_LOG.key(),
				SCContent.REINFORCED_STRIPPED_JUNGLE_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_ACACIA_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_BIRCH_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_CHERRY_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_CRIMSON_STEMS)
				.addTag(SCTags.BlockItems.REINFORCED_DARK_OAK_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_JUNGLE_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_MANGROVE_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_OAK_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_PALE_OAK_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_SPRUCE_LOGS)
				.addTag(SCTags.BlockItems.REINFORCED_WARPED_STEMS);
		blockItemTag(SCTags.BlockItems.REINFORCED_MANGROVE_LOGS).add(
				SCContent.REINFORCED_MANGROVE_LOG.key(),
				SCContent.REINFORCED_MANGROVE_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_MANGROVE_LOG.key(),
				SCContent.REINFORCED_STRIPPED_MANGROVE_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_MOSS_BLOCKS).add(SCContent.REINFORCED_MOSS_BLOCK.key(), SCContent.REINFORCED_PALE_MOSS_BLOCK.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_MUD).add(SCContent.REINFORCED_MUD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_NYLIUM).add(
				SCContent.REINFORCED_CRIMSON_NYLIUM.key(),
				SCContent.REINFORCED_WARPED_NYLIUM.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_OAK_LOGS).add(
				SCContent.REINFORCED_OAK_LOG.key(),
				SCContent.REINFORCED_OAK_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_OAK_LOG.key(),
				SCContent.REINFORCED_STRIPPED_OAK_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_PALE_OAK_LOGS).add(
				SCContent.REINFORCED_PALE_OAK_LOG.key(),
				SCContent.REINFORCED_PALE_OAK_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_PALE_OAK_LOG.key(),
				SCContent.REINFORCED_STRIPPED_PALE_OAK_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_PLANKS).add(
				SCContent.REINFORCED_ACACIA_PLANKS.key(),
				SCContent.REINFORCED_BAMBOO_PLANKS.key(),
				SCContent.REINFORCED_BIRCH_PLANKS.key(),
				SCContent.REINFORCED_CHERRY_PLANKS.key(),
				SCContent.REINFORCED_CRIMSON_PLANKS.key(),
				SCContent.REINFORCED_DARK_OAK_PLANKS.key(),
				SCContent.REINFORCED_JUNGLE_PLANKS.key(),
				SCContent.REINFORCED_MANGROVE_PLANKS.key(),
				SCContent.REINFORCED_OAK_PLANKS.key(),
				SCContent.REINFORCED_PALE_OAK_PLANKS.key(),
				SCContent.REINFORCED_SPRUCE_PLANKS.key(),
				SCContent.REINFORCED_WARPED_PLANKS.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_PRESSURE_PLATES).addTag(SCTags.BlockItems.REINFORCED_WOODEN_PRESSURE_PLATES).addTag(SCTags.BlockItems.REINFORCED_STONE_PRESSURE_PLATES);
		blockItemTag(SCTags.BlockItems.REINFORCED_SAND).add(
				SCContent.REINFORCED_RED_SAND.key(),
				SCContent.REINFORCED_SAND.key(),
				SCContent.SUSPICIOUS_SAND_MINE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_SLABS).addTag(SCTags.BlockItems.REINFORCED_WOODEN_SLABS);
		blockItemTag(SCTags.BlockItems.REINFORCED_SPRUCE_LOGS).add(
				SCContent.REINFORCED_SPRUCE_LOG.key(),
				SCContent.REINFORCED_SPRUCE_WOOD.key(),
				SCContent.REINFORCED_STRIPPED_SPRUCE_LOG.key(),
				SCContent.REINFORCED_STRIPPED_SPRUCE_WOOD.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_STAIRS).addTag(SCTags.BlockItems.REINFORCED_WOODEN_STAIRS);
		blockItemTag(SCTags.BlockItems.REINFORCED_STONE).add(
				SCContent.REINFORCED_ANDESITE.key(),
				SCContent.REINFORCED_DIORITE.key(),
				SCContent.REINFORCED_GRANITE.key(),
				SCContent.REINFORCED_STONE.key(),
				SCContent.REINFORCED_POLISHED_ANDESITE.key(),
				SCContent.REINFORCED_POLISHED_DIORITE.key(),
				SCContent.REINFORCED_POLISHED_GRANITE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_STONE_BRICKS).add(
				SCContent.REINFORCED_STONE_BRICKS.key(),
				SCContent.REINFORCED_MOSSY_STONE_BRICKS.key(),
				SCContent.REINFORCED_CRACKED_STONE_BRICKS.key(),
				SCContent.REINFORCED_CHISELED_STONE_BRICKS.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_STONE_PRESSURE_PLATES).add(
				SCContent.REINFORCED_STONE_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_POLISHED_BLACKSTONE_PRESSURE_PLATE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_TERRACOTTA).addAll(SCContent.REINFORCED_DYED_TERRACOTTA);
		blockItemTag(SCTags.BlockItems.REINFORCED_WARPED_STEMS).add(
				SCContent.REINFORCED_WARPED_STEM.key(),
				SCContent.REINFORCED_WARPED_HYPHAE.key(),
				SCContent.REINFORCED_STRIPPED_WARPED_STEM.key(),
				SCContent.REINFORCED_STRIPPED_WARPED_HYPHAE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_WOODEN_BUTTONS).add(
				SCContent.REINFORCED_OAK_BUTTON.key(),
				SCContent.REINFORCED_SPRUCE_BUTTON.key(),
				SCContent.REINFORCED_BIRCH_BUTTON.key(),
				SCContent.REINFORCED_JUNGLE_BUTTON.key(),
				SCContent.REINFORCED_ACACIA_BUTTON.key(),
				SCContent.REINFORCED_DARK_OAK_BUTTON.key(),
				SCContent.REINFORCED_MANGROVE_BUTTON.key(),
				SCContent.REINFORCED_CHERRY_BUTTON.key(),
				SCContent.REINFORCED_PALE_OAK_BUTTON.key(),
				SCContent.REINFORCED_BAMBOO_BUTTON.key(),
				SCContent.REINFORCED_CRIMSON_BUTTON.key(),
				SCContent.REINFORCED_WARPED_BUTTON.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_WOODEN_FENCES).add(
				SCContent.REINFORCED_OAK_FENCE.key(),
				SCContent.REINFORCED_SPRUCE_FENCE.key(),
				SCContent.REINFORCED_BIRCH_FENCE.key(),
				SCContent.REINFORCED_JUNGLE_FENCE.key(),
				SCContent.REINFORCED_ACACIA_FENCE.key(),
				SCContent.REINFORCED_DARK_OAK_FENCE.key(),
				SCContent.REINFORCED_MANGROVE_FENCE.key(),
				SCContent.REINFORCED_CHERRY_FENCE.key(),
				SCContent.REINFORCED_PALE_OAK_FENCE.key(),
				SCContent.REINFORCED_BAMBOO_FENCE.key(),
				SCContent.REINFORCED_CRIMSON_FENCE.key(),
				SCContent.REINFORCED_WARPED_FENCE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_WOODEN_FENCE_GATES).add(
				SCContent.REINFORCED_OAK_FENCE_GATE.key(),
				SCContent.REINFORCED_SPRUCE_FENCE_GATE.key(),
				SCContent.REINFORCED_BIRCH_FENCE_GATE.key(),
				SCContent.REINFORCED_JUNGLE_FENCE_GATE.key(),
				SCContent.REINFORCED_ACACIA_FENCE_GATE.key(),
				SCContent.REINFORCED_DARK_OAK_FENCE_GATE.key(),
				SCContent.REINFORCED_MANGROVE_FENCE_GATE.key(),
				SCContent.REINFORCED_CHERRY_FENCE_GATE.key(),
				SCContent.REINFORCED_PALE_OAK_FENCE_GATE.key(),
				SCContent.REINFORCED_BAMBOO_FENCE_GATE.key(),
				SCContent.REINFORCED_CRIMSON_FENCE_GATE.key(),
				SCContent.REINFORCED_WARPED_FENCE_GATE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_WOODEN_PRESSURE_PLATES).add(
				SCContent.REINFORCED_OAK_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_SPRUCE_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_BIRCH_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_JUNGLE_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_ACACIA_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_DARK_OAK_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_MANGROVE_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_CHERRY_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_PALE_OAK_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_BAMBOO_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_CRIMSON_PRESSURE_PLATE.key(),
				SCContent.REINFORCED_WARPED_PRESSURE_PLATE.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_WOODEN_SHELVES).add(
				SCContent.REINFORCED_OAK_SHELF.key(),
				SCContent.REINFORCED_SPRUCE_SHELF.key(),
				SCContent.REINFORCED_BIRCH_SHELF.key(),
				SCContent.REINFORCED_JUNGLE_SHELF.key(),
				SCContent.REINFORCED_ACACIA_SHELF.key(),
				SCContent.REINFORCED_DARK_OAK_SHELF.key(),
				SCContent.REINFORCED_MANGROVE_SHELF.key(),
				SCContent.REINFORCED_CHERRY_SHELF.key(),
				SCContent.REINFORCED_PALE_OAK_SHELF.key(),
				SCContent.REINFORCED_BAMBOO_SHELF.key(),
				SCContent.REINFORCED_CRIMSON_SHELF.key(),
				SCContent.REINFORCED_WARPED_SHELF.key());
		blockItemTag(SCTags.BlockItems.REINFORCED_WOODEN_SLABS).add(woodenSlabs.toArray(new ResourceKey[0]));
		blockItemTag(SCTags.BlockItems.REINFORCED_WOODEN_STAIRS).add(woodenStairs.toArray(new ResourceKey[0]));
		blockItemTag(SCTags.BlockItems.REINFORCED_WOOL).addAll(SCContent.REINFORCED_WOOL);
		blockItemTag(SCTags.BlockItems.REINFORCED_WOOL_CARPETS).addAll(SCContent.REINFORCED_CARPET);

		AutomaticBlockItemAppender reinforcedSlabs = blockItemTag(BlockItems.REINFORCED_SLABS);
		AutomaticBlockItemAppender reinforcedStairs = blockItemTag(BlockItems.REINFORCED_STAIRS);
		AutomaticBlockItemAppender reinforcedWalls = blockItemTag(BlockItems.REINFORCED_WALLS);

		for (DeferredHolder<Block, ? extends Block> ro : SCContent.BLOCKS.getEntries()) {
			Block block = ro.get();
			ResourceKey<Block> key = ro.key();

			switch (block) {
				case ReinforcedSlabBlock _ when !woodenSlabs.contains(key) -> reinforcedSlabs.add(key);
				case ReinforcedStairsBlock _ when !woodenStairs.contains(key) -> reinforcedStairs.add(key);
				case ReinforcedWallBlock _ -> reinforcedWalls.add(key);
				default -> {
				}
			}
		}
	}

	public AutomaticBlockItemAppender blockItemTag(BlockItemTagId tag) {
		return new AutomaticBlockItemAppender(tag);
	}

	public final class AutomaticBlockItemAppender {
		private final CombinedAppender appender;

		private AutomaticBlockItemAppender(BlockItemTagId tagId) {
			appender = tag(tagId);
		}

		public AutomaticBlockItemAppender add(ResourceKey<Block> id) {
			appender.add(combine(id));
			return this;
		}

		public AutomaticBlockItemAppender add(ResourceKey<Block>... ids) {
			addAll(Arrays.stream(ids));
			return this;
		}

		public AutomaticBlockItemAppender add(Collection<ResourceKey<Block>> ids) {
			addAll(ids.stream());
			return this;
		}

		public AutomaticBlockItemAppender addTag(BlockItemTagId id) {
			appender.addTag(id);
			return this;
		}

		public AutomaticBlockItemAppender addAll(Group<? extends DeferredBlock<? extends Block>> group) {
			addAll(BlockTagGenerator.keysFromCollection(group));
			return this;
		}

		public AutomaticBlockItemAppender addAll(WeatheringCopperCollection.ByState<? extends DeferredBlock<? extends Block>> collection) {
			addAll(BlockTagGenerator.keysFromCollection(collection));
			return this;
		}

		public AutomaticBlockItemAppender addAll(Stream<ResourceKey<Block>> ids) {
			ids.forEach(id -> appender.add(combine(id)));
			return this;
		}

		private BlockItemId combine(ResourceKey<Block> id) {
			return new BlockItemId(id, ResourceKey.create(Registries.ITEM, id.identifier()));
		}
	}
}
