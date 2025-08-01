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
            ModEntityTypes.YGO_MONSTERS.forEach((name, monster) ->
                    event.put(monster.get(), MonsterHologramEntity.setAttributes()));

            ModEntityTypes.YGO_CARDS.forEach((name, card) ->
                    event.put(card.get(), MonsterHologramEntity.setAttributes()));

            ModEntityTypes.YGO_CARDS_VERTICAL.forEach((name, card) ->
                    event.put(card.get(), MonsterHologramEntity.setAttributes()));
        }
    }
}
