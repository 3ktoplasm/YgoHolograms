package com.ektoplasm.ygoholograms.event;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.ModEntityTypes;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ModEvents {

    @Mod.EventBusSubscriber(modid = YGOHolograms.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModEventBusEvents {
        @SubscribeEvent
        public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
            event.put(ModEntityTypes.TRI_HORNED_DRAGON.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.BLUE_EYES_WHITE_DRAGON.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.HITOTSU_ME_GIANT.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.FLAME_SWORDSMAN.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.SKULL_SERVANT.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.DARK_MAGICIAN.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.GAIA_THE_FIERCE_KNIGHT.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.CELTIC_GUARDIAN.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.BASIC_INSECT.get(), MonsterHologramEntity.setAttributes());

            event.put(ModEntityTypes.PETIT_ANGEL.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.BIG_EYE.get(), MonsterHologramEntity.setAttributes());

            event.put(ModEntityTypes.NORMAL_MONSTER_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.CARD_BACK.get(), CardHologramEntity.setAttributes());
        }
    }
}
