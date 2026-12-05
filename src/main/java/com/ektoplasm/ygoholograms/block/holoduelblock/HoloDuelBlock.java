package com.ektoplasm.ygoholograms.block.holoduelblock;

import com.ektoplasm.ygoholograms.ModBlockEntities;
import com.ektoplasm.ygoholograms.block.hologramprojector.HologramProjectorEntity;
import de.cas_ual_ty.ydm.duel.block.DuelBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class HoloDuelBlock extends DuelBlock {
    public HoloDuelBlock(Properties properties, VoxelShape shape) {
        super(properties, shape);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return ModBlockEntities.HOLO_DUEL.get().create(pPos, pState);
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        BlockEntity entity = pLevel.getBlockEntity(pPos);
        if (entity instanceof HoloDuelTileEntity) {
            HoloDuelTileEntity HDTEntity = (HoloDuelTileEntity) entity;
            if (pLevel instanceof ServerLevel && HDTEntity.isActive()) {
                HDTEntity.getHoloZones().forEach(zone -> zone.killEntities((ServerLevel) pLevel));
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
    }

    @Override
    public InteractionResult use(BlockState state, Level worldIn, BlockPos pos, Player player, InteractionHand handIn, BlockHitResult hit)
    {
        if(!worldIn.isClientSide && player instanceof ServerPlayer)
        {
            // Check which HoloDuelBlock will actually handle the duel
            Direction facingDirection = state.getValue(HorizontalDirectionalBlock.FACING).getOpposite();
            BlockPos linkPos = HoloDuelTileEntity.getLinkPos(pos, facingDirection);
            if (!HoloDuelTileEntity.isActive(pos, linkPos)) {
                // I delegate to the other one
                BlockState linkState = worldIn.getBlockState(linkPos);
                if (linkState != null && linkState.getBlock() instanceof HoloDuelBlock linkDuelBlock) {
                    return linkDuelBlock.use(linkState, worldIn, linkPos, player, handIn, hit);
                }
            }
            // I handle it myself
            NetworkHooks.openScreen((ServerPlayer) player, getHTE(worldIn, pos), pos);
        }

        return InteractionResult.SUCCESS;
    }

    public HoloDuelTileEntity getHTE(@NotNull Level world, BlockPos pos)
    {
        BlockEntity te = world.getBlockEntity(pos);
        return te instanceof HoloDuelTileEntity ? (HoloDuelTileEntity) te : null;
    }

    @javax.annotation.Nullable
    protected static <E extends BlockEntity, A extends BlockEntity> BlockEntityTicker<A> createTickerHelper(BlockEntityType<A> pServerType, BlockEntityType<E> pClientType, BlockEntityTicker<? super E> pTicker) {
        return pClientType == pServerType ? (BlockEntityTicker<A>)pTicker : null;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
        return createTickerHelper(pBlockEntityType, ModBlockEntities.HOLO_DUEL.get(), HoloDuelTileEntity::tick);
    }
}
