package carpetpop.mixin;

import carpetpop.CarpetPopSettings;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerDestroySpeedMixin {
    @Inject(method = "getDestroySpeed", at = @At("RETURN"), cancellable = true)
    private void carpetpop$stripEfficiencyForEndPortal(BlockState state, CallbackInfoReturnable<Float> cir) {
        if (!CarpetPopSettings.breakableEndPortal || state.getBlock() != Blocks.END_PORTAL) {
            return;
        }

        Player player = (Player) (Object) this;
        float base = player.getMainHandItem().getDestroySpeed(state);
        if (base <= 1.0F) {
            return;
        }

        float efficiency = (float) player.getAttributeValue(Attributes.MINING_EFFICIENCY);
        float withEfficiency = base + efficiency;
        if (withEfficiency > 0.0F) {
            cir.setReturnValue(cir.getReturnValue() * (base / withEfficiency));
        }
    }
}
