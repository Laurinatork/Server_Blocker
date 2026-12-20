package com.serverblocker;
import net.minecraft.client.gui.GuiGraphics;
public final class Ui {
    public static void panel(GuiGraphics g, int x, int y, int w, int h) {
        g.fill(x,y,x+w,y+h,0xFF000000);
        g.fill(x+1,y+1,x+w-1,y+h-1,0xFFFFFFFF);
        g.fill(x+3,y+3,x+w-1,y+h-1,0xFF555555);
        g.fill(x+3,y+3,x+w-3,y+h-3,0xFFC6C6C6);
    }
    public static void slot(GuiGraphics g, int x, int y, int w, int h) {
        g.fill(x,y,x+w,y+h,0xFF373737);
        g.fill(x+1,y+1,x+w,y+h,0xFFFFFFFF);
        g.fill(x+1,y+1,x+w-1,y+h-1,0xFF8B8B8B);
    }
}
