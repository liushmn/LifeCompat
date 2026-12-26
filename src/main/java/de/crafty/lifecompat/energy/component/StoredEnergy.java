package de.crafty.lifecompat.energy.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.crafty.lifecompat.energy.block.BaseEnergyBlock;
import de.crafty.lifecompat.util.EnergyUnitConverter;
import net.minecraft.ChatFormatting;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public record StoredEnergy(BaseEnergyBlock.Type type, int energy, int capacity, boolean renderTooltip) implements TooltipProvider {

    public static final Codec<StoredEnergy> CODEC = RecordCodecBuilder.create(i ->
        i.group(
                Codec.STRING.xmap(BaseEnergyBlock.Type::valueOf, BaseEnergyBlock.Type::name).fieldOf("type").forGetter(StoredEnergy::type),
                Codec.INT.fieldOf("energy").forGetter(StoredEnergy::energy),
                Codec.INT.fieldOf("capacity").forGetter(StoredEnergy::capacity),
                Codec.BOOL.optionalFieldOf("renderTooltip", true).forGetter(StoredEnergy::renderTooltip)
        ).apply(i, StoredEnergy::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, StoredEnergy> STREAM_CODEC = StreamCodec.composite(
            BaseEnergyBlock.Type.STREAM_CODEC,
            StoredEnergy::type,
            ByteBufCodecs.INT,
            StoredEnergy::energy,
            ByteBufCodecs.INT,
            StoredEnergy::capacity,
            ByteBufCodecs.BOOL,
            StoredEnergy::renderTooltip,
            StoredEnergy::new
    );



    public static StoredEnergy withCapacity(BaseEnergyBlock.Type type, int capacity){
        return new StoredEnergy(type, 0, capacity, true);
    }

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        if(!this.renderTooltip)
            return;

        ChatFormatting energyColor = ChatFormatting.RED;

        float filledPercentage = (float) this.energy() / (float) this.capacity();

        if(filledPercentage >= 0.2F)
            energyColor = ChatFormatting.YELLOW;
        if(filledPercentage >= 0.8F)
            energyColor = ChatFormatting.GREEN;

        consumer.accept(Component.translatable("energy.lifecompat.stored." + this.type().name().toLowerCase())
                .append(": ")
                .append(Component.literal(EnergyUnitConverter.formatRaw(this.energy())).withStyle(energyColor))
                .append("/").withStyle(ChatFormatting.GRAY)
                .append(Component.literal(EnergyUnitConverter.format(this.capacity())).withStyle(ChatFormatting.GRAY))
        );
    }
}
