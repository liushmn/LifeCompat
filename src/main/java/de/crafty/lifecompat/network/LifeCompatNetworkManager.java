package de.crafty.lifecompat.network;

import de.crafty.lifecompat.LifeCompat;
import de.crafty.lifecompat.network.payload.LifeCompatSetMenuPositionPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.resources.Identifier;

public class LifeCompatNetworkManager {

    public static final Identifier SET_MENU_POSITION_PACKET = Identifier.fromNamespaceAndPath(LifeCompat.MODID, "set_menu_position");

    public static void registerNetworkPackets(){

        PayloadTypeRegistry.clientboundPlay().register(LifeCompatSetMenuPositionPayload.ID, LifeCompatSetMenuPositionPayload.CODEC);

    }

}
