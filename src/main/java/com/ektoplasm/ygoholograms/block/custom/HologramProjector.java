package com.ektoplasm.ygoholograms.block.custom;

import com.ektoplasm.ygoholograms.block.entity.HologramProjectorEntity;
import com.ektoplasm.ygoholograms.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

public class HologramProjector extends BaseEntityBlock {

    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    public HologramProjector(Properties pProperties) {
        super(pProperties);
    }

//    @Override
//    public void setPlacedBy(Level pLevel, BlockPos pPos, BlockState pState, @Nullable LivingEntity pPlacer, ItemStack pStack) {
//        if (pLevel instanceof ServerLevel)
//            PETIT_ANGEL.get().spawn((ServerLevel) pLevel, null, null, pPos.offset(3, 0, 0),
//                    MobSpawnType.SPAWN_EGG, false, false);
//    }

//    @Override
//    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
//        ItemStack itemstack = pPlayer.getItemInHand(pHand);
//        Item item = itemstack.getItem();
//        if (item instanceof CardItem) {
//            CardHolder holder = ((CardItem) item).getCardHolder(itemstack);
//            if (pLevel.isClientSide) {
//                return InteractionResult.SUCCESS;
//            } else {
//                if (holder.card.id == 38142739) {
//                    PETIT_ANGEL.get().spawn((ServerLevel) pLevel, null, null, pPos.offset(3, 0, 0),
//                            MobSpawnType.SPAWN_EGG, false, false);
//                } else if (holder.card.id == 16768387) {
//                    BIG_EYE.get().spawn((ServerLevel) pLevel, null, null, pPos.offset(3, 0, 0),
//                            MobSpawnType.SPAWN_EGG, false, false);
//                }
//                return InteractionResult.CONSUME;
//            }
//        } else {
//            return InteractionResult.FAIL;
//        }
//    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        if (pState.getBlock() != pNewState.getBlock()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            if (entity instanceof HologramProjectorEntity) {
                HologramProjectorEntity HPEntity = (HologramProjectorEntity) entity;
                HPEntity.drops();
                if (pLevel instanceof ServerLevel) {
                    HPEntity.killSummon((ServerLevel) pLevel);
                }
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
    }

    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (!pLevel.isClientSide()) {
            BlockEntity entity = pLevel.getBlockEntity(pPos);
            if (entity instanceof HologramProjectorEntity) {
                NetworkHooks.openScreen((ServerPlayer) pPlayer, (HologramProjectorEntity) entity, pPos);
            }
        }
        return InteractionResult.sidedSuccess(pLevel.isClientSide());
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new HologramProjectorEntity(pPos, pState);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(FACING);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
        return createTickerHelper(pBlockEntityType, ModBlockEntities.HOLOGRAM_PROJECTOR.get(),
                HologramProjectorEntity::tick);
    }
}
