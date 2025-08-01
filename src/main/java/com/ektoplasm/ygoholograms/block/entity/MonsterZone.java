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

public class MonsterZone extends CardZone {

    public int xUpAtkButton;
    public int yUpAtkButton;
    public int xUpDefButton;
    public int yUpDefButton;
    public int xDownAtkButton;
    public int yDownAtkButton;
    public int xDownDefButton;
    public int yDownDefButton;

    private boolean isMonsterSpawned = false;
    private UUID monsterUUID = null;

    public ImageButton upAtkButton;
    public ImageButton upDefButton;
    public ImageButton downAtkButton;
    public ImageButton downDefButton;

    public MonsterZone(int zoneId, BlockPos pos, HologramProjectorEntity blockEntity, int xSlot, int ySlot) {
        super(zoneId, pos, blockEntity, xSlot, ySlot);
        this.setBattlePosition(BattlePosition.DOWN_DEFENSE);

        xUpAtkButton = xSlot - 1;
        yUpAtkButton = ySlot - 11;
        xUpDefButton = xSlot + 8;
        yUpDefButton = ySlot - 11;
        xDownAtkButton = xSlot - 1;
        yDownAtkButton = ySlot - 20;
        xDownDefButton = xSlot + 8;
        yDownDefButton = ySlot - 20;
    }

    public void setSummoned(boolean summoned) {
        super.setSummoned(summoned);
        if (!summoned) setMonsterSpawned(false);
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

    @Override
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

    @Override
    public void killEntities(ServerLevel level) {
        super.killEntities(level);
        Entity monster;
        if ((monster = level.getEntity(monsterUUID)) != null) {
            monster.kill();
        }
    }

    public float getCardYRot() {
        return yRot - (battlePosition.isAttack() ? 0.0f : 90.0f);
    }

    // This function converts the original name of a card (with uppercase letters, spaces, and special symbols)
    // into the corresponding name used in the texture/geo/animation files (which must be compliant with the
    // restrictions on the naming of such resources i.e. only lowercase alphanumeric symbols and underscore).
    public static String simplifyName(String name) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            int codePoint = name.codePointAt(i);
            if (Character.isAlphabetic(codePoint) || Character.isDigit(codePoint)) {
                sb.append(Character.toLowerCase(name.charAt(i)));
            } else {
                sb.append('_');
            }
        }
        return sb.toString();
    }

    public void spawnEntities(ServerLevel level, CardHolder holder) {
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
            } else {
                if (holder.getCard().getIsSpell()) {
                    cardEntityType = SPELL_CARD.get();
                } else if (holder.getCard().getIsTrap()) {
                    cardEntityType = TRAP_CARD.get();
                }
            }
            CardHologramEntity cardEntity = spawnHere(cardEntityType, level, getCardYRot(), 0.0f);

            // Save card information in the card entity and sync it with client
            cardEntity.setHolder(holder);

            setCardUUID(cardEntity.getUUID());

            // Spawn corresponding monster model
            String name = simplifyName(holder.getCard().getName());
            if (YGO_MONSTERS.containsKey(name)) {
                setMonsterUUID(spawnHere((YGO_MONSTERS.get(name)).get(),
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

    public void saveAdditional(@NotNull CompoundTag pTag) {
        super.saveAdditional(pTag);
        pTag.putBoolean(zoneId + "isMonsterSpawned", isMonsterSpawned);
        if (isSummoned && cardUUID != null) {
            pTag.putUUID(zoneId + "cardUUID", cardUUID);
            if (isMonsterSpawned && monsterUUID != null) {
                pTag.putUUID(zoneId + "monsterUUID", monsterUUID);
            }
        }
    }

    public void load(@NotNull CompoundTag pTag) {
        super.load(pTag);
        setMonsterSpawned(pTag.getBoolean(zoneId + "isMonsterSpawned"));
        if (isSummoned) {
            setCardUUID(pTag.getUUID(zoneId + "cardUUID"));
            if (isMonsterSpawned) {
                setMonsterUUID(pTag.getUUID(zoneId + "monsterUUID"));
            }
        }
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
