package com.ektoplasm.ygoholograms.entity;

import com.ektoplasm.ygoholograms.ModEntityTypes;
import com.ektoplasm.ygoholograms.YgoHolograms;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class HologramEvents {

    @Mod.EventBusSubscriber(modid = YgoHolograms.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModEventBusEvents {
        @SubscribeEvent
        public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
            event.put(ModEntityTypes.YGO_MONSTER.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.YGO_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.YGO_CARD_VERTICAL.get(), CardHologramEntity.setAttributes());
        }
    }
}
