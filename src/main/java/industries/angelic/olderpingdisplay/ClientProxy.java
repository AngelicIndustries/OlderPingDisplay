package industries.angelic.olderpingdisplay;

import net.minecraft.client.Minecraft;

import cpw.mods.fml.client.config.GuiConfigEntries;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;

@SuppressWarnings("unused")
public class ClientProxy extends CommonProxy {

    static void registerColorPickers() {
        if (!Loader.isModLoaded("angellib")) return;
        try {
            Class<? extends GuiConfigEntries.IConfigEntry> entry = Class
                .forName("industries.angelic.angellib.gui.ColorEntry$Rgb")
                .asSubclass(GuiConfigEntries.IConfigEntry.class);
            for (String key : new String[] { "textColor", "barColor" }) {
                Config.getRawConfig()
                    .getCategory(Config.Categories.general)
                    .get(key)
                    .setConfigEntryClass(entry);
            }
        } catch (ClassNotFoundException | LinkageError unavailable) {
            // Older AngelLib versions keep Forge's text fields.
        }
    }

    public void init(FMLInitializationEvent event) {
        super.init(event);
    }

    public void postInit(FMLPostInitializationEvent event) {
        ClientVars.mc = Minecraft.getMinecraft();
        super.postInit(event);
    }
}
