package de.crafty.lifecompat.component;

import de.crafty.lifecompat.energy.component.StoredEnergy;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.function.UnaryOperator;

public class LCDataComponents {

    public static final DataComponentType<StoredEnergy> STORED_ENERGY = register("stored_energy", b -> b.persistent(StoredEnergy.CODEC).networkSynchronized(StoredEnergy.STREAM_CODEC).cacheEncoding());

    private static <T> DataComponentType<T> register(final String id, final UnaryOperator<DataComponentType.Builder<T>> builder) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id, (builder.apply(DataComponentType.builder())).build());
    }

    public static void perform(){

    }
}
