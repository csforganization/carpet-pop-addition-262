package carpetpop.recipe;

import carpetpop.CarpetPopMod;
import carpetpop.CarpetPopSettings;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps.RegistryInfoLookup;

public record RecipeRuleCondition(String rule) implements ResourceCondition {
    public static final ResourceConditionType<RecipeRuleCondition> TYPE = ResourceConditionType.create(
            Identifier.fromNamespaceAndPath(CarpetPopMod.MOD_ID, "rule"),
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Codec.STRING.fieldOf("rule").forGetter(RecipeRuleCondition::rule)
            ).apply(instance, RecipeRuleCondition::new)));

    public static void register() {
        ResourceConditions.register(TYPE);
    }

    @Override
    public ResourceConditionType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean test(RegistryInfoLookup registryInfo) {
        return isRuleEnabled(rule);
    }

    public static boolean isRuleEnabled(String ruleName) {
        if (ruleName == null) {
            return false;
        }
        return switch (ruleName) {
            case "craftableEndPortalFrame" -> CarpetPopSettings.craftableEndPortalFrame;
            case "mineableEndPortalFrame" -> CarpetPopSettings.mineableEndPortalFrame;
            case "breakableEndPortal" -> CarpetPopSettings.breakableEndPortal;
            case "scaleCommand" -> CarpetPopSettings.scaleCommand;
            default -> {
                CarpetPopMod.LOGGER.warn("未知的 carpet-pop 规则条件: {}", ruleName);
                yield false;
            }
        };
    }
}
