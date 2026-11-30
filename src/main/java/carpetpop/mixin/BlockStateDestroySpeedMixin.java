package carpetpop.mixin;

import carpetpop.CarpetPopSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockStateBase.class)
public abstract class BlockStateDestroySpeedMixin {
    @Inject(method = "getDestroySpeed", at = @At("RETURN"), cancellable = true)
    private void carpetpop$overrideDestroySpeed(BlockGetter level, BlockPos pos, CallbackInfoReturnable<Float> cir) {
        BlockState state = (BlockState) (Object) this;
        Block block = state.getBlock();
        if (block == Blocks.END_PORTAL_FRAME) {
            if (CarpetPopSettings.mineableEndPortalFrame) {
                cir.setReturnValue(50.0F);
            }
        } else if (block == Blocks.END_PORTAL && CarpetPopSettings.breakableEndPortal) {
            cir.setReturnValue(0.3F);
        }
    }
}
