package guideme.fabric;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

import com.mojang.brigadier.CommandDispatcher;
import guideme.Guides;
import guideme.PageAnchor;
import guideme.internal.GuideMEClient;
import guideme.internal.GuidebookText;
import guideme.internal.command.GuideIdArgument;
import guideme.internal.command.PageAnchorArgument;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

/**
 * The client command /guidemec on Fabric. Same tree as {@code guideme.internal.command.GuideClientCommand}, which is
 * written against the command source of NeoForge's client commands (CommandSourceStack), while Fabric's client commands
 * use {@link FabricClientCommandSource}. Fabric adds {@code /guideme-config} ({@link FabricConfigScreen}).
 */
public final class FabricGuideClientCommand {
    private FabricGuideClientCommand() {
    }

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        var rootCommand = literal("guidemec");

        rootCommand.then(
                argument("guide", GuideIdArgument.argument())
                        .then(literal("export")
                                .executes(context -> {
                                    // Not implemented upstream either
                                    return 0;
                                }))
                        .then(literal("open")
                                .executes(context -> {
                                    var guideId = GuideIdArgument.getGuide(context, "guide");
                                    var guide = Guides.getById(guideId);
                                    if (guide == null) {
                                        context.getSource()
                                                .sendError(GuidebookText.ItemInvalidGuideId.text(guideId.toString()));
                                        return 1;
                                    }

                                    GuideMEClient.openGuideAtPreviousPage(guide, guide.getStartPage());
                                    return 0;
                                })
                                .then(
                                        argument("page", PageAnchorArgument.argument())
                                                .executes(context -> {
                                                    var guideId = GuideIdArgument.getGuide(context, "guide");
                                                    var guide = Guides.getById(guideId);
                                                    var anchor = context.getArgument("page", PageAnchor.class);
                                                    GuideMEClient.openGuideAtAnchor(guide, anchor);
                                                    return 0;
                                                }))

                        ));

        dispatcher.register(rootCommand);

        // Fabric only: /guideme-config opens GuideME's settings (NeoForge has them in its mod list, Fabric only with
        // Mod Menu). Its own command: "config" under /guidemec would be ambiguous with a guide id. Opened after the
        // command, when the chat screen has closed itself
        dispatcher.register(literal("guideme-config").executes(context -> {
            var client = context.getSource().getClient();
            client.tell(() -> client.setScreen(new FabricConfigScreen(null)));
            return 0;
        }));
    }
}
