package de.crafty.lifecompat.energy.screen;

import de.crafty.lifecompat.LifeCompat;
import de.crafty.lifecompat.energy.menu.AbstractEnergyContainerMenu;
import de.crafty.lifecompat.util.EnergyUnitConverter;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import org.joml.Matrix3x2fStack;

public abstract class AbstractEnergyContainerScreen<T extends AbstractEnergyContainerMenu> extends AbstractContainerScreen<T> {

    private static final Identifier ENERGY_BAR = Identifier.fromNamespaceAndPath(LifeCompat.MODID, "textures/gui/container/energy_bar_horizontal.png");

    private int currentEnergy = 0;
    private int energyCapacity = 0;
    private float fillStatus = 0.0F;

    private int energyBarTick = 0;
    private boolean energyBarTickUp = true;

    public AbstractEnergyContainerScreen(T abstractContainerMenu, Inventory inventory, Component component) {
        super(abstractContainerMenu, inventory, component);
    }


    @Override
    protected void containerTick() {

        if (this.energyBarTickUp)
            this.energyBarTick++;
        else
            this.energyBarTick--;

        if (this.energyBarTick <= 0)
            this.energyBarTickUp = true;

        if (this.energyBarTick >= 31)
            this.energyBarTickUp = false;

        this.currentEnergy = this.getMenu().getStoredEnergy();
        this.energyCapacity = this.getMenu().getCapacity();

        this.fillStatus = (float) this.currentEnergy / (float) this.energyCapacity;
    }

    public int getCurrentEnergy() {
        return this.currentEnergy;
    }

    public int getEnergyCapacity() {
        return this.energyCapacity;
    }

    public float getFillStatus() {
        return this.fillStatus;
    }

    protected void renderHorizontalEnergyBar(GuiGraphicsExtractor guiGraphics, int x, int y, float partialTicks) {
        float scale = 0.75F;

        float barX = this.width / 2.0F - (152 * scale) / 2;
        float barY = y - (18 * scale) - 2;

        Matrix3x2fStack poseStack = guiGraphics.pose();

        poseStack.pushMatrix();
        poseStack.translate(barX, barY);
        poseStack.scale(scale, scale);
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, ENERGY_BAR, 0, 0, 0, 0, 152, 18, 256, 256);
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, ENERGY_BAR, 0, 0, 0, 18 + (this.energyBarTick / 4.0F) * 18, 2 + Math.round(148 * this.getFillStatus()), 18, 256, 256);
        poseStack.popMatrix();

        //Info Rndering
        float infoScale = 0.5F;

        float infoWidth = 96 * infoScale;
        float infoHeight = 18 * infoScale;

        float infoX = (this.width - infoWidth) / 2.0F;
        float infoY = barY - infoHeight - 0.75F;

        poseStack.pushMatrix();
        poseStack.translate(infoX, infoY);
        poseStack.scale(infoScale, infoScale);
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, ENERGY_BAR, 0, 0, 152, 0, 96, 18, 256, 256);
        poseStack.popMatrix();

        float fontScale = 0.5F;

        Component energy = Component.literal(EnergyUnitConverter.formatRaw(this.getCurrentEnergy())).withStyle(ChatFormatting.GRAY)
                .append("/")
                .append(Component.literal(EnergyUnitConverter.format(this.getEnergyCapacity())).withStyle(ChatFormatting.RED));

        poseStack.pushMatrix();
        poseStack.translate(this.width / 2.0F - this.font.width(energy) / 2.0F * fontScale, infoY + (infoHeight / 2.0F - this.font.lineHeight / 2.0F * fontScale) + 0.5F);
        poseStack.scale(fontScale, fontScale);
        guiGraphics.text(this.font, energy, 0, 0, ChatFormatting.DARK_GRAY.getColor());
        poseStack.popMatrix();
    }
}
