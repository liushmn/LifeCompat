package de.crafty.lifecompat;

import de.crafty.lifecompat.energy.blockentity.renderer.SimpleEnergyBlockRenderer;
import de.crafty.lifecompat.init.LifeCompatModelLayers;
import de.crafty.lifecompat.network.LifeCompatNetworkClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

public class LifeCompatClient implements ClientModInitializer {


    @Override
    public void onInitializeClient() {

        ModelLayerRegistry.registerModelLayer(LifeCompatModelLayers.ENERGY_IO_NONE, SimpleEnergyBlockRenderer::createIONoneLayer);
        ModelLayerRegistry.registerModelLayer(LifeCompatModelLayers.ENERGY_IO_INPUT, SimpleEnergyBlockRenderer::createInputLayer);
        ModelLayerRegistry.registerModelLayer(LifeCompatModelLayers.ENERGY_IO_OUTPUT, SimpleEnergyBlockRenderer::createOutputLayer);
        ModelLayerRegistry.registerModelLayer(LifeCompatModelLayers.ENERGY_IO_IO, SimpleEnergyBlockRenderer::createIOLayer);


        LifeCompatNetworkClient.registerClientReceivers();
    }

}
