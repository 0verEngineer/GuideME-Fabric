package guideme.fabric;

import guideme.internal.GuideMEClient;
import java.util.Locale;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

/**
 * GuideME's settings on Fabric: the values of config/guideme.toml as on/off buttons, grouped by the sections of the
 * file. NeoForge generates such a screen from the config spec (its mod list's "Config" button); Fabric has none, so
 * this screen is opened from Mod Menu's mod list ({@link guideme.fabric.compat.ModMenuIntegration}) or with
 * {@code /guideme-config}. It uses the translations of NeoForge's screen (guideme.configuration.*). A change applies at
 * once, like on NeoForge; the file is written when the screen is closed.
 */
public final class FabricConfigScreen extends Screen {
    private static final int BUTTON_WIDTH = 250;

    @Nullable
    private final Screen parent;
    private final FabricClientConfig config;
    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);

    public FabricConfigScreen(@Nullable Screen parent) {
        super(Component.translatable("guideme.configuration.title"));
        this.parent = parent;
        this.config = GuideMEClient.instance().getClientConfig();
    }

    @Override
    protected void init() {
        layout.addTitleHeader(title, font);

        var grid = new GridLayout().rowSpacing(4);
        grid.defaultCellSetting().alignHorizontallyCenter();
        var rows = grid.createRowHelper(1);
        String section = null;
        for (var value : config.values()) {
            if (!value.section().equals(section)) {
                var header = new StringWidget(sectionTitle(value.section()), font);
                rows.addChild(header, rows.newCellSettings().paddingTop(section == null ? 0 : 6));
                section = value.section();
            }
            var key = "guideme.configuration." + value.key();
            var button = CycleButton.onOffBuilder(value.getAsBoolean())
                    .create(0, 0, BUTTON_WIDTH, 20, Component.translatableWithFallback(key, label(value.key())),
                            (cycleButton, enabled) -> value.set(enabled));
            button.setTooltip(Tooltip.create(Component.translatableWithFallback(key + ".tooltip", value.comment())));
            rows.addChild(button);
        }
        layout.addToContents(grid);

        layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, b -> onClose()).width(200).build());
        layout.visitWidgets(this::addRenderableWidget);
        repositionElements();
    }

    @Override
    protected void repositionElements() {
        layout.arrangeElements();
    }

    @Override
    public void onClose() {
        config.save();
        minecraft.gui.setScreen(parent);
    }

    private static Component sectionTitle(String section) {
        // the translation keys of NeoForge's screen (the section "guides" is "guide" there)
        var key = "guideme.configuration." + (section.equals("guides") ? "guide" : section);
        return Component.translatableWithFallback(key, label(section)).withStyle(s -> s.withBold(true));
    }

    /** hideMissingRecipeErrors -> Hide Missing Recipe Errors (for keys without a translation). */
    private static String label(String key) {
        var words = key.replaceAll("([a-z])([A-Z])", "$1 $2");
        return words.substring(0, 1).toUpperCase(Locale.ROOT) + words.substring(1);
    }
}
