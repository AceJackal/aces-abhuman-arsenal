package net.theacej.abhumanarsenal.Item;

import com.mojang.datafixers.types.Func;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.theacej.abhumanarsenal.AcesAbhumanArsenal;

import java.util.function.Function;

public class Moditems {
    //Artificer's Items
    public static final Item spawner_scrap = registerItem("spawner_scrap", Item::new);
    public static final Item fausteel_nugget = registerItem("fausteel_nugget", Item::new);
    public static final Item fausteel_ingot = registerItem("fausteel_ingot", Item::new);
    public static final Item fausteel_blade = registerItem("fausteel_blade", Item::new);
    //Occultist's Items
    public static final Item ravaged_flesh = registerItem("ravaged_flesh", Item::new);


    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(AcesAbhumanArsenal.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM,Identifier.fromNamespaceAndPath(AcesAbhumanArsenal.MOD_ID ,name)))));
    }


    public static void registerModItems() {
        AcesAbhumanArsenal.LOGGER.info("Registering Mod Items For" + AcesAbhumanArsenal.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            //Artificer's Items
            output.accept(spawner_scrap);
            output.accept(fausteel_nugget);
            output.accept(fausteel_ingot);
            output.accept(fausteel_blade);
            //Occultist's Items
            output.accept(ravaged_flesh);
        });
    }
}
