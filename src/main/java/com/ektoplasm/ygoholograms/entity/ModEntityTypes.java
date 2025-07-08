package com.ektoplasm.ygoholograms.entity;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.monster.BigEyeEntity;
import com.ektoplasm.ygoholograms.entity.custom.card.NormalMonsterCardEntity;
import com.ektoplasm.ygoholograms.entity.custom.monster.BlueEyesWhiteDragonEntity;
import com.ektoplasm.ygoholograms.entity.custom.monster.PetitAngelEntity;
import com.ektoplasm.ygoholograms.entity.custom.monster.TriHornedDragonEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;

import static net.minecraft.resources.ResourceLocation.fromNamespaceAndPath;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, YGOHolograms.MODID);

    public static final RegistryObject<EntityType<PetitAngelEntity>> PETIT_ANGEL =
            ENTITY_TYPES.register("petit_angel",
                    () -> EntityType.Builder.of(PetitAngelEntity::new, MobCategory.MISC)
                            .sized(0.8f, 1.0f) // Height = 14 pixels, maybe pixels/20 + 0.3
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "petit_angel").toString()));

    public static final RegistryObject<EntityType<BigEyeEntity>> BIG_EYE =
            ENTITY_TYPES.register("big_eye",
                    () -> EntityType.Builder.of(BigEyeEntity::new, MobCategory.MISC)
                            .sized(0.8f, 1.75f) // Height = 29 pixels
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "big_eye").toString()));

    public static final RegistryObject<EntityType<BlueEyesWhiteDragonEntity>> BLUE_EYES_WHITE_DRAGON =
            ENTITY_TYPES.register("blue_eyes_white_dragon",
                    () -> EntityType.Builder.of(BlueEyesWhiteDragonEntity::new, MobCategory.MISC)
                            .sized(0.8f, 3.0f)
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "blue_eyes_white_dragon").toString()));

    public static final RegistryObject<EntityType<TriHornedDragonEntity>> TRI_HORNED_DRAGON =
            ENTITY_TYPES.register("tri_horned_dragon",
                    () -> EntityType.Builder.of(TriHornedDragonEntity::new, MobCategory.MISC)
                            .sized(0.8f, 3.0f)
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "tri_horned_dragon").toString()));

    public static final RegistryObject<EntityType<NormalMonsterCardEntity>> NORMAL_MONSTER_CARD =
            ENTITY_TYPES.register("normal_monster_card",
                    () -> EntityType.Builder.of(NormalMonsterCardEntity::new, MobCategory.MISC)
                            .sized(0.8f, 0.1f)
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "normal_monster_card").toString()));

    public static Map<Long, RegistryObject<?>> YGO_MONSTERS = new HashMap<>();

    public static void register(IEventBus eventBus) {
        YGO_MONSTERS.put(38142739L, PETIT_ANGEL);
        YGO_MONSTERS.put(16768387L, BIG_EYE);
        YGO_MONSTERS.put(89631139L, BLUE_EYES_WHITE_DRAGON);
        YGO_MONSTERS.put(39111158L, TRI_HORNED_DRAGON);
        ENTITY_TYPES.register(eventBus);
    }
}
