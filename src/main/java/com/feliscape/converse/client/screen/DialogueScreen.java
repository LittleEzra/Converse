package com.feliscape.converse.client.screen;

import com.feliscape.converse.Converse;
import com.feliscape.converse.content.menu.DialogueMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DialogueScreen extends AbstractContainerScreen<DialogueMenu> {
    private float xMouse;
    private float yMouse;

    public static final ResourceLocation DIALOGUE_BOX = Converse.location("dialogue/box");
    public static final ResourceLocation NAMEPLATE = Converse.location("dialogue/nameplate");

    //@Nullable private Dialogue dialogue;
    private Component lastText = CommonComponents.EMPTY;
    int boxHeight;
    int boxWidth;

    //private List<OptionButton> optionButtons = new ArrayList<>();
    private static final int MAX_OPTIONS = 5;

    public DialogueScreen(DialogueMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {

    }

    @Override
    protected void init() {
        super.init();
        this.boxHeight = Mth.floor(height * 0.25);
        this.boxWidth = width - 64;
        this.leftPos = 32;
        this.topPos = (height - boxHeight - 8);

        /*dialogue = ErosDialogues.getDialogue(this.menu.getMob().getType());

        if (dialogue != null)
            lastText = dialogue.entry();

        for (int i = 0; i < MAX_OPTIONS; i++){
            var option = new OptionButton(this.boxWidth - 122 - 64, this.topPos - (20 + 8) * (i + 1), 122, 20, i);
            optionButtons.add(option);
            this.addRenderableWidget(option);
        }
        updateChoices();*/
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.xMouse = mouseX;
        this.yMouse = mouseY;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        var entity = this.menu.getEntity();

        if (entity != null) {
            if (entity instanceof LivingEntity living) {
                InventoryScreen.renderEntityInInventoryFollowsMouse(guiGraphics,
                        this.width - 132, this.topPos - 128,
                        this.width - 132 + 108, this.topPos + 24,
                        60, 0.125f, this.xMouse, this.yMouse, living);
            }

            // Nameplate
            guiGraphics.blitSprite(NAMEPLATE,
                    this.leftPos + 6, this.topPos - 19,
                    89, 19);
            guiGraphics.drawString(this.minecraft.font, this.menu.getEntity().getDisplayName(), this.leftPos + 6 + 8, this.topPos - 19 + 8, -1);
        }
        // Box
        guiGraphics.blitSprite(DIALOGUE_BOX,
                this.leftPos, this.topPos,
                this.boxWidth, this.boxHeight);

        /*if (this.dialogue != null) {
            guiGraphics.drawString(this.minecraft.font, lastText, this.leftPos + 8, this.topPos + 8, -1);
        }*/
    }
}
