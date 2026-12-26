package de.crafty.lifecompat;

import de.crafty.lifecompat.api.fluid.BucketCompatibility;
import de.crafty.lifecompat.api.event.EventListener;
import de.crafty.lifecompat.api.event.EventManager;
import de.crafty.lifecompat.api.fluid.FluidCompatibility;
import de.crafty.lifecompat.component.LCDataComponents;
import de.crafty.lifecompat.events.BaseEvents;
import de.crafty.lifecompat.events.game.GamePostInitEvent;
import de.crafty.lifecompat.network.LifeCompatNetworkManager;
import de.crafty.lifecompat.network.LifeCompatNetworkServer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LifeCompat implements ModInitializer {

	public static final String MODID = "lifecompat";
    public static final Logger LOGGER = LoggerFactory.getLogger("LifeCompat");

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Minecraft!");

		LCDataComponents.perform();

		//Since MC 26.1.2 we need to call itemstack related registry stuff at the end of server startup to prevent 'components not bound' exceptions
		//TODO create better concept for registry
		BucketCompatibility.registerBucketGroup(Identifier.withDefaultNamespace("iron"), Items.BUCKET, Items.WATER_BUCKET, Items.LAVA_BUCKET, Items.POWDER_SNOW_BUCKET);

		FluidCompatibility.addCauldronSupport(Fluids.WATER, Blocks.WATER_CAULDRON, SoundEvents.BUCKET_FILL, SoundEvents.BUCKET_EMPTY);
		FluidCompatibility.addCauldronSupport(Fluids.LAVA, Blocks.LAVA_CAULDRON, SoundEvents.BUCKET_FILL_LAVA, SoundEvents.BUCKET_EMPTY_LAVA);

		FluidCompatibility.addCauldronSupport(Blocks.POWDER_SNOW, Blocks.POWDER_SNOW_CAULDRON, SoundEvents.BUCKET_FILL_POWDER_SNOW, SoundEvents.BUCKET_EMPTY_POWDER_SNOW);

		EventManager.registerListener(BaseEvents.GAME_POST_INIT, new PostInitListener());

		LifeCompatNetworkManager.registerNetworkPackets();
		LifeCompatNetworkServer.registerServerReceivers();

		ItemComponentTooltipProviderRegistry.addLast(LCDataComponents.STORED_ENERGY);
	}



	static class PostInitListener implements EventListener<GamePostInitEvent.Callback> {

		@Override
		public void onEventCallback(GamePostInitEvent.Callback callback) {
			BucketCompatibility.bootstrap();
			FluidCompatibility.bootstrap();
		}
	}
}