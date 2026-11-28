package net.theacej.abhumanarsenal.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.theacej.abhumanarsenal.AcesAbhumanArsenal;

import java.util.function.Function;

public class ModBlocks {
    public static final Block CLOCKWORKING_BENCH = registerblock("clockworking_bench",
            properties -> new Block(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER)));




   private static Block registerblock(String name, Function<BlockBehaviour.Properties,Block> function) {
       Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(AcesAbhumanArsenal.MOD_ID, name))));
   registerBlockItem(name, toRegister);
   return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(AcesAbhumanArsenal.MOD_ID, name),toRegister);
   }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(AcesAbhumanArsenal.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(AcesAbhumanArsenal.MOD_ID, name)))));

    }


    public static void registerModBlocks() {
        AcesAbhumanArsenal.LOGGER.info("Registering Blocks For" + AcesAbhumanArsenal.MOD_ID);
    }
}
