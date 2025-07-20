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
            ModEntityTypes.YGO_MONSTERS.forEach((id, monster) ->
                    event.put(monster.get(), MonsterHologramEntity.setAttributes()));

            event.put(ModEntityTypes.NORMAL_MONSTER_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.EFFECT_MONSTER_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.FUSION_MONSTER_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.RITUAL_MONSTER_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.SPELL_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.TRAP_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.SPELL_CARD_VERTICAL.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.TRAP_CARD_VERTICAL.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.NORMAL_MONSTER_CARD_VERTICAL.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.CARD_BACK.get(), CardHologramEntity.setAttributes());
        }
    }
}
