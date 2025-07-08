package com.ektoplasm.ygoholograms.event;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.ModEntityTypes;
import com.ektoplasm.ygoholograms.entity.custom.monster.BigEyeEntity;
import com.ektoplasm.ygoholograms.entity.custom.card.NormalMonsterCardEntity;
import com.ektoplasm.ygoholograms.entity.custom.monster.BlueEyesWhiteDragonEntity;
import com.ektoplasm.ygoholograms.entity.custom.monster.PetitAngelEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ModEvents {

    @Mod.EventBusSubscriber(modid = YGOHolograms.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModEventBusEvents {
        @SubscribeEvent
        public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
            event.put(ModEntityTypes.PETIT_ANGEL.get(), PetitAngelEntity.setAttributes());
            event.put(ModEntityTypes.BIG_EYE.get(), BigEyeEntity.setAttributes());
            event.put(ModEntityTypes.BLUE_EYES_WHITE_DRAGON.get(), BlueEyesWhiteDragonEntity.setAttributes());
            event.put(ModEntityTypes.TRI_HORNED_DRAGON.get(), BlueEyesWhiteDragonEntity.setAttributes());

            event.put(ModEntityTypes.NORMAL_MONSTER_CARD.get(), NormalMonsterCardEntity.setAttributes());
        }
    }
}
