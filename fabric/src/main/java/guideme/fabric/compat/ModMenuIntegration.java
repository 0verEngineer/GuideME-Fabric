package guideme.fabric.compat;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import guideme.fabric.FabricConfigScreen;

/**
 * The "modmenu" entrypoint (fabric.mod.json): Mod Menu's configure button of GuideME opens {@link FabricConfigScreen}.
 * Fabric Loader only loads this class when Mod Menu asks for its entrypoints, so Mod Menu stays optional (compile
 * only).
 */
public final class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return FabricConfigScreen::new;
    }
}
