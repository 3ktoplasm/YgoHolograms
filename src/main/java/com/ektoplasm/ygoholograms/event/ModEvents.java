package com.ektoplasm.ygoholograms.event;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.ModEntityTypes;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ModEvents {

    @Mod.EventBusSubscriber(modid = YGOHolograms.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModEventBusEvents {
        @SubscribeEvent
        public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
//            ModEntityTypes.YGO_MONSTERS.forEach((name, monster) ->
//                    event.put(monster.get(), MonsterHologramEntity.setAttributes()));
            event.put(ModEntityTypes.YGO_MONSTER.get(), MonsterHologramEntity.setAttributes());
            event.put(ModEntityTypes.YGO_CARD.get(), CardHologramEntity.setAttributes());
            event.put(ModEntityTypes.YGO_CARD_VERTICAL.get(), CardHologramEntity.setAttributes());
        }
    }
}
