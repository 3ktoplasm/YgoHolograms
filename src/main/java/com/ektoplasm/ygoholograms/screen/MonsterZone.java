package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.block.entity.HologramProjectorEntity;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.network.HologramProjectorMessages;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.CardItem;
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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.block.custom.HologramProjector.FACING;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;
import static com.ektoplasm.ygoholograms.screen.HologramProjectorScreen.*;

public class MonsterZone {

    private int zoneId;
    private BlockPos pos;
    private float yRot;
    private HologramProjectorEntity blockEntity;

    private int xSlot;
    private int ySlot;
    public int xUpAtkButton;
    public int yUpAtkButton;
    public int xUpDefButton;
    public int yUpDefButton;
    public int xDownAtkButton;
    public int yDownAtkButton;
    public int xDownDefButton;
    public int yDownDefButton;

    private boolean isSummoned = false;
    private boolean isMonsterSpawned = false;
    private UUID monsterUUID = null;
    private UUID cardUUID = null;
    private BattlePosition battlePosition = BattlePosition.DOWN_DEFENSE;

    protected ImageButton upAtkButton;
    protected ImageButton upDefButton;
    protected ImageButton downAtkButton;
    protected ImageButton downDefButton;

    public MonsterZone(int zoneId, BlockPos pos, HologramProjectorEntity blockEntity, int xSlot, int ySlot) {
        this.zoneId = zoneId;
        this.pos = pos;
        this.yRot = blockEntity.getBlockState().getValue(FACING).toYRot();
        this.blockEntity = blockEntity;
        this.xSlot = xSlot;
        this.ySlot = ySlot;

        xUpAtkButton = xSlot - 1;
        yUpAtkButton = ySlot - 11;
        xUpDefButton = xSlot + 8;
        yUpDefButton = ySlot - 11;
        xDownAtkButton = xSlot - 1;
        yDownAtkButton = ySlot - 20;
        xDownDefButton = xSlot + 8;
        yDownDefButton = ySlot - 20;
    }

    public int getZoneId() {
        return zoneId;
    }

    public int getXSlot() {
        return xSlot;
    }

    public int getYSlot() {
        return ySlot;
    }

    public boolean isSummoned() {
        return isSummoned;
    }

    public void setSummoned(boolean summoned) {
        isSummoned = summoned;
        if (!summoned) setMonsterSpawned(false);
        this.blockEntity.setChanged();
    }

    public boolean isMonsterSpawned() {
        return isMonsterSpawned;
    }

    public void setMonsterSpawned(boolean monsterSpawned) {
        isMonsterSpawned = monsterSpawned;
        if (monsterSpawned) setSummoned(true);
        this.blockEntity.setChanged();
    }

    public UUID getMonsterUUID() {
        return monsterUUID;
    }

    public void setMonsterUUID(UUID monsterUUID) {
        this.monsterUUID = monsterUUID;
        this.blockEntity.setChanged();
    }

    public UUID getCardUUID() {
        return cardUUID;
    }

    public void setCardUUID(UUID cardUUID) {
        this.cardUUID = cardUUID;
        this.blockEntity.setChanged();
    }

    public BattlePosition getBattlePosition() {
        return battlePosition;
    }

    public void setBattlePosition(BattlePosition battlePosition) {
        BattlePosition prevBattlePosition = this.battlePosition;
        this.battlePosition = battlePosition;
        this.blockEntity.setChanged();
        if (blockEntity.getLevel() != null && !blockEntity.getLevel().isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) blockEntity.getLevel();
            Entity card;
            if ((card = serverLevel.getEntity(getCardUUID())) != null) {
                if (prevBattlePosition.isFaceUp() && battlePosition.isFaceDown()) {
                    if (isMonsterSpawned()) {
                        Entity monster;
                        if ((monster = serverLevel.getEntity(getMonsterUUID())) != null) {
                            monster.remove(Entity.RemovalReason.DISCARDED);
                        }
                        setMonsterSpawned(false);
                    }
                    card.remove(Entity.RemovalReason.DISCARDED);
                    setSummoned(false);
                } else if (prevBattlePosition.isFaceDown() && battlePosition.isFaceUp()) {
                    card.remove(Entity.RemovalReason.DISCARDED);
                    setSummoned(false);
                }
                syncEntitiesWithItem(serverLevel);
                if (isSummoned()) {
                    card.setYRot(getCardYRot());
                    card.setYHeadRot(getCardYRot());
                    card.setYBodyRot(getCardYRot());
                }
            }
        }
    }

    public String getName() { return "M" + zoneId; }

    public void syncEntitiesWithItem(ServerLevel level) {
        ItemStack itemstack = blockEntity.getItemHandler().getStackInSlot(this.zoneId);
        if (!isSummoned()) {
            Item item = itemstack.getItem();
            if (item instanceof CardItem) {
                CardHolder holder = ((CardItem) item).getCardHolder(itemstack);
                spawnCardAndMonster(level, holder);
            }
        } else {
            if (itemstack.isEmpty()) {
                killSummon(level);
            }
        }
    }

    public void killSummon(ServerLevel level) {
        Entity monster, card;
        if ((monster = level.getEntity(monsterUUID)) != null) {
            monster.kill();
        }
        if ((card = level.getEntity(cardUUID)) != null) {
            card.kill();
        }
        setSummoned(false);
    }

    public float getCardYRot() {
        return yRot - (battlePosition.isAttack() ? 0.0f : 90.0f);
    }

    public void spawnCardAndMonster(ServerLevel level, CardHolder holder) {
        if (getBattlePosition().isFaceUp()) {
            EntityType<CardHologramEntity> cardEntityType = NORMAL_MONSTER_CARD.get();
            if (holder.getCard().getIsMonster() && holder.getCard() instanceof MonsterProperties properties) {
                if (properties.getMonsterType() == null && properties.hasEffect) {
                    cardEntityType = EFFECT_MONSTER_CARD.get();
                } else if (properties.getMonsterType() == MonsterType.FUSION) {
                    cardEntityType = FUSION_MONSTER_CARD.get();
                } else if (properties.getMonsterType() == MonsterType.RITUAL) {
                    cardEntityType = RITUAL_MONSTER_CARD.get();
                }
            }
            setCardUUID(spawnHere(cardEntityType, level, getCardYRot(), 0.0f).getUUID());
            if (YGO_MONSTERS.containsKey(holder.getCard().getId())) {
                setMonsterUUID(spawnHere((YGO_MONSTERS.get(holder.getCard().getId())).get(),
                        level, yRot, 0.0f).getUUID());
                setMonsterSpawned(true);
            }
        } else {
            setCardUUID(spawnHere(CARD_BACK.get(), level, getCardYRot(), 0.0f).getUUID());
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

    public void saveAdditional(CompoundTag pTag) {
        pTag.putBoolean(getName() + "isSummoned", isSummoned);
        pTag.putBoolean(getName() + "isMonsterSpawned", isMonsterSpawned);
        if (isSummoned && cardUUID != null) {
            pTag.putUUID(getName() + "cardUUID", cardUUID);
            if (isMonsterSpawned && monsterUUID != null) {
                pTag.putUUID(getName() + "monsterUUID", monsterUUID);
            }
        }
        pTag.putInt(getName() + "battlePosition", battlePosition.ordinal());
    }

    public void load(@NotNull CompoundTag pTag) {
        setSummoned(pTag.getBoolean(getName() + "isSummoned"));
        setMonsterSpawned(pTag.getBoolean(getName() + "isMonsterSpawned"));
        if (isSummoned) {
            setCardUUID(pTag.getUUID(getName() + "cardUUID"));
            if (isMonsterSpawned) {
                setMonsterUUID(pTag.getUUID(getName() + "monsterUUID"));
            }
        }
        setBattlePosition(BattlePosition.fromOrdinal(pTag.getInt(getName() + "battlePosition")));
    }

    public void onButtonClicked(Button button) {
        if (button == upAtkButton) {
            setBattlePosition(BattlePosition.UP_ATTACK);
            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                    new HologramProjectorMessages.ChangeBattlePosition(blockEntity.getBlockPos(), zoneId, BattlePosition.UP_ATTACK));
        } else if (button == upDefButton) {
            setBattlePosition(BattlePosition.UP_DEFENSE);
            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                    new HologramProjectorMessages.ChangeBattlePosition(blockEntity.getBlockPos(), zoneId, BattlePosition.UP_DEFENSE));
        } else if (button == downAtkButton) {
            setBattlePosition(BattlePosition.DOWN_ATTACK);
            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                    new HologramProjectorMessages.ChangeBattlePosition(blockEntity.getBlockPos(), zoneId, BattlePosition.DOWN_ATTACK));
        } else if (button == downDefButton) {
            setBattlePosition(BattlePosition.DOWN_DEFENSE);
            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                    new HologramProjectorMessages.ChangeBattlePosition(blockEntity.getBlockPos(), zoneId, BattlePosition.DOWN_DEFENSE));
        }
    }
}
