package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.network.HologramProjectorMessages;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.MonsterProperties;
import de.cas_ual_ty.ydm.card.properties.MonsterType;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.CARD_BACK;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.RITUAL_MONSTER_CARD;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.SPELL_CARD;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.TRAP_CARD;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.YGO_MONSTERS;

public class SpellTrapZone extends CardZone {
    private UUID cardUUID = null;

    public int xUpButton;
    public int yUpButton;
    public int xDownButton;
    public int yDownButton;

    public ImageButton upButton;
    public ImageButton downButton;

    public SpellTrapZone(int zoneId, BlockPos pos, HologramProjectorEntity blockEntity, int xSlot, int ySlot) {
        super(zoneId, pos, blockEntity, xSlot, ySlot);
        this.setBattlePosition(BattlePosition.DOWN_ATTACK);

        xUpButton = xSlot - 1;
        yUpButton = ySlot + 18;
        xDownButton = xSlot + 8;
        yDownButton = ySlot + 18;
    }

    public UUID getCardUUID() {
        return cardUUID;
    }

    public void setCardUUID(UUID cardUUID) {
        this.cardUUID = cardUUID;
        this.blockEntity.setChanged();
    }

    @Override
    public void setBattlePosition(BattlePosition battlePosition) {
        BattlePosition prevBattlePosition = this.battlePosition;
        this.battlePosition = battlePosition;
        this.blockEntity.setChanged();
        if (blockEntity.getLevel() != null && !blockEntity.getLevel().isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) blockEntity.getLevel();
            Entity card;
            if ((card = serverLevel.getEntity(getCardUUID())) != null) {
                if ((prevBattlePosition.isFaceUp() && battlePosition.isFaceDown()) || (prevBattlePosition.isFaceDown() && battlePosition.isFaceUp())) {
                    card.remove(Entity.RemovalReason.DISCARDED);
                    setSummoned(false);
                }
                syncEntitiesWithItem(serverLevel);
            }
        }
    }

    @Override
    public void killEntities(ServerLevel level) {
        Entity card;
        if ((card = level.getEntity(cardUUID)) != null) {
            card.remove(Entity.RemovalReason.DISCARDED);
        }
        setSummoned(false);
    }

    @Override
    public void spawnEntities(ServerLevel level, CardHolder holder) {
        if (getBattlePosition().isFaceUp()) {
            EntityType<CardHologramEntity> cardEntityType = NORMAL_MONSTER_CARD_VERTICAL.get();
            if (holder.getCard().getIsSpell()) {
                cardEntityType = SPELL_CARD_VERTICAL.get();
            } else if (holder.getCard().getIsTrap()) {
                cardEntityType = TRAP_CARD_VERTICAL.get();
            }
            setCardUUID(spawnHere(cardEntityType, level, yRot, 0.0f).getUUID());
        } else {
            setCardUUID(spawnHere(CARD_BACK.get(), level, yRot, 0.0f).getUUID());
        }
        setSummoned(true);
    }

    public <T extends Entity> T spawnHere(EntityType<T> entityType, ServerLevel level, float yRot, float xRot) {
        T entity = entityType.create(level);
        if (entity != null) {
            entity.moveTo(pos, yRot, xRot);
            if (entity instanceof Mob mob) {
                mob.yHeadRot = mob.getYRot();
                mob.yBodyRot = mob.getYRot();
            }
            level.addFreshEntityWithPassengers(entity);
        }
        return entity;
    }

    public void saveAdditional(@NotNull CompoundTag pTag) {
        super.saveAdditional(pTag);
        if (isSummoned && cardUUID != null) {
            pTag.putUUID(zoneId + "cardUUID", cardUUID);
        }
    }

    public void load(@NotNull CompoundTag pTag) {
        super.load(pTag);
        if (isSummoned) {
            setCardUUID(pTag.getUUID(zoneId + "cardUUID"));
        }
    }

    public void onButtonClicked(Button button) {
        if (button == upButton) {
            setBattlePosition(BattlePosition.UP_ATTACK);
            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                    new HologramProjectorMessages.ChangeBattlePosition(blockEntity.getBlockPos(), zoneId, BattlePosition.UP_ATTACK));
        } else if (button == downButton) {
            setBattlePosition(BattlePosition.DOWN_ATTACK);
            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                    new HologramProjectorMessages.ChangeBattlePosition(blockEntity.getBlockPos(), zoneId, BattlePosition.DOWN_ATTACK));
        }
    }
}
