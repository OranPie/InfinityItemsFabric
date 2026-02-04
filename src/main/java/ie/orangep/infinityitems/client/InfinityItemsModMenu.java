package ie.orangep.infinityitems.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.Screen;

public class InfinityItemsModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            if (!FabricLoader.getInstance().isModLoaded("cloth-config2")) {
                return new MissingConfigScreen(parent);
            }
            try {
                Class<?> screenClass = Class.forName("ie.orangep.infinityitems.client.InfinityItemsConfigScreen");
                return (Screen) screenClass.getMethod("create", Screen.class).invoke(null, parent);
            } catch (ReflectiveOperationException ex) {
                return new MissingConfigScreen(parent);
            }
        };
    }
}
