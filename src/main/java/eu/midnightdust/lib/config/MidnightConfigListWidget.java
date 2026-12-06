package eu.midnightdust.lib.config;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
//? if >= 26.4-rc-1 {
import net.minecraft.client.gui.GuiPipeline;
//?} elif >= 1.21.6 {
//import net.minecraft.client.renderer.RenderPipelines;
//?} else {
/*import net.minecraft.client.renderer.RenderType;
*///?}


public class MidnightConfigListWidget extends ContainerObjectSelectionList<@NotNull ButtonEntry> {
    public boolean renderHeaderSeparator = true;

    public MidnightConfigListWidget(Minecraft client, int width, int height, int y, int itemHeight) {
         super(client, width, height, y, itemHeight);
    }

    @Override
    public int /*? if >= 1.21.4 {*/ scrollBarX() /*?} else {*/ /*getScrollbarPosition() *//*?}*/ {
        return this.width - 7;
    }

    @Override
    public void extractListSeparators(GuiGraphicsExtractor context) {
        if (renderHeaderSeparator)
            super.extractListSeparators(context);
        else
            context.blit(
                    //? if >= 26.4-rc-1 {
                    GuiPipeline.TEXTURED,
                    //?} elif >= 1.21.6 {
                    //RenderPipelines.GUI_TEXTURED,
                    //?} elif >= 1.21.4 {
                    /*RenderType::guiTextured,
                    *///?}
                    this.minecraft.level == null ? Screen.FOOTER_SEPARATOR : Identifier.withDefaultNamespace("textures/gui/inworld_footer_separator.png"),
                    this.getX(),
                    this.getBottom(),
                    0,
                    0,
                    this.getWidth(),
                    2,
                    32,
                    2
            );
    }

    public void addButton(List<AbstractWidget> buttons, Component text, EntryInfo info) {
        this.addEntry(new ButtonEntry(buttons, text, info));
    }

    public void clear() {
        this.clearEntries();
    }

    @Override
    public int getRowWidth() {
        return 10000;
    }
}
