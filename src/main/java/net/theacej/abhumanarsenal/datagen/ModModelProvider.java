package net.theacej.abhumanarsenal.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.theacej.abhumanarsenal.Item.Moditems;
import net.theacej.abhumanarsenal.block.ModBlocks;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.CLOCKWORKING_BENCH);

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        //Artificer's Items
        itemModelGenerators.generateFlatItem(Moditems.spawner_scrap, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Moditems.fausteel_nugget, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Moditems.fausteel_ingot, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(Moditems.fausteel_blade, ModelTemplates.FLAT_ITEM);
        //Occultist's Items
        itemModelGenerators.generateFlatItem(Moditems.ravaged_flesh, ModelTemplates.FLAT_ITEM);

    }
}
