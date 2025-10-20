package com.feliscape.converse.content.menu;

import com.feliscape.converse.registry.ConverseDataAttachments;
import com.feliscape.converse.registry.ConverseMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class DialogueMenu extends AbstractContainerMenu {
    @Nullable
    Entity entity = null;

    public DialogueMenu(int pContainerId, Inventory inv, FriendlyByteBuf extraData){
        this(pContainerId, inv, getEntityFromData(extraData.readInt(), inv.player.level()));
    }

    private static Entity getEntityFromData(int id, Level level) {
        if (id < 0)
            return null;
        return level.getEntity(id);
    }

    public DialogueMenu(int containerId, Inventory inv, Entity entity) {
        super(ConverseMenuTypes.DIALOGUE.get(), containerId);
        if (entity != null){
            this.entity = entity;
            entity.getData(ConverseDataAttachments.DIALOGUE_LOCK.get());
        }
    }

    @Nullable
    public Entity getEntity(){
        return entity;
    }

    @Override
    public void removed(Player player) {
        if (entity != null)
            entity.removeData(ConverseDataAttachments.DIALOGUE_LOCK.get());
        super.removed(player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive() && (entity == null || entity.isAlive() && player.distanceTo(entity) <= 4.0D);
    }
}
