package carpetpop.command;

import carpetpop.CarpetPopMod;
import carpetpop.CarpetPopSettings;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Locale;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

public final class ScaleCommand {
    public static final String NAME = "scale";
    public static final String[] PRESETS = {"0.1", "0.5", "1.0"};

    private ScaleCommand() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        if (dispatcher.getRoot().getChild(NAME) != null) {
            CarpetPopMod.LOGGER.info("已存在 /scale 指令，跳过注册");
            return;
        }

        LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal(NAME);
        for (String preset : PRESETS) {
            root.then(Commands.literal(preset).executes(context -> setScale(context.getSource(), preset)));
        }
        root.then(Commands.literal("query").executes(ScaleCommand::queryScale));
        root.then(Commands.literal("get").executes(ScaleCommand::queryScale));
        root.executes(context -> {
            context.getSource().sendSuccess(() -> Component.translatable("carpet-pop.msg.scale.usage"), false);
            return 1;
        });
        dispatcher.register(root);
    }

    private static int setScale(CommandSourceStack source, String preset) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        if (!CarpetPopSettings.scaleCommand) {
            source.sendFailure(Component.translatable("carpet-pop.msg.scale.disabled"));
            return 0;
        }

        AttributeInstance instance = player.getAttribute(Attributes.SCALE);
        if (instance == null) {
            source.sendFailure(Component.translatable("carpet-pop.msg.scale.no_attribute"));
            return 0;
        }

        instance.setBaseValue(Double.parseDouble(preset));
        source.sendSuccess(() -> Component.translatable("carpet-pop.msg.scale.set", preset), false);
        return 1;
    }

    private static int queryScale(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = source.getPlayerOrException();
        AttributeInstance instance = player.getAttribute(Attributes.SCALE);
        if (instance == null) {
            source.sendFailure(Component.translatable("carpet-pop.msg.scale.no_attribute"));
            return 0;
        }

        String base = format(instance.getBaseValue());
        String current = format(instance.getValue());
        source.sendSuccess(() -> Component.translatable("carpet-pop.msg.scale.query", base, current), false);
        return 1;
    }

    private static String format(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
