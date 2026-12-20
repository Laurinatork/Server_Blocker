package com.serverblocker;

import net.minecraft.client.gui.GuiGraphics;

public final class BarrierCube {
    public static final int W = 48, H = 46, A = 24, E = 22;
    private static final int[][] PIXELS = create();
    private static int[][] create() {
        int[][] p = new int[H][W];
        for (int y = 0; y < H; y++) for (int x = 0; x < W; x++) {
            double dx = x + 0.5 - A, yy = y + 0.5;
            double s = (dx / A + yy / (A / 2.0)) / 2;
            double t = (yy / (A / 2.0) - dx / A) / 2;
            double u, v, light;
            if (s >= 0 && s <= 1 && t >= 0 && t <= 1) { u = s; v = t; light = 1; }
            else if (dx < 0) {
                u = (x + 0.5) / A; v = (yy - (A / 2.0 + (x + 0.5) / 2)) / E; light = .76;
            } else {
                u = dx / A; v = (yy - (A - dx / 2)) / E; light = .54;
            }
            if (u < 0 || u > 1 || v < 0 || v >= 1) continue;
            int a = Math.min(15, (int)(u * 16)), b = Math.min(15, (int)(v * 16));
            double xx = a - 7.5, zz = b - 7.5, r = Math.hypot(xx, zz);
            boolean ring = r >= 4.6 && r <= 7.6, slash = Math.abs(xx - zz) <= 1.7 && r <= 7.6;
            int color;
            if (ring || slash) color = (r >= 5.4 && r <= 6.8 || Math.abs(xx - zz) <= .9 && r <= 6.8) ? 0xFFE82424 : 0xFFA01010;
            else if (a == 0 || b == 0 || a == 15 || b == 15) color = 0xFF6A2A2A;
            else color = (a + b) % 2 == 0 ? 0xFF4A1A1A : 0xFF531F1F;
            p[y][x] = 0xFF000000 | ((int)(((color >> 16) & 255) * light) << 16)
                | ((int)(((color >> 8) & 255) * light) << 8) | (int)((color & 255) * light);
        }
        int[][] result = new int[H][W];
        for (int y = 0; y < H; y++) for (int x = 0; x < W; x++) {
            if (p[y][x] == 0) continue;
            boolean edge = x == 0 || y == 0 || x == W-1 || y == H-1
                || p[y-1][x] == 0 || p[y+1][x] == 0 || p[y][x-1] == 0 || p[y][x+1] == 0;
            result[y][x] = edge ? 0xFF140404 : p[y][x];
        }
        return result;
    }
    public static void render(GuiGraphics g, int x, int y, int scale) {
        for (int row = 0; row < H; row++) {
            for (int col = 0; col < W;) {
                int color = PIXELS[row][col], end = col + 1;
                while (end < W && PIXELS[row][end] == color) end++;
                if (color != 0) g.fill(x + col * scale, y + row * scale, x + end * scale, y + (row + 1) * scale, color);
                col = end;
            }
        }
    }
    public static void renderFloating(GuiGraphics g, int x, int y, int scale) {
        int bob = (int)Math.round(Math.sin(System.currentTimeMillis() / 450.0) * 2) * scale;
        int bottom = y + H * scale + 2 * scale;
        for (int i = 0; i < 3; i++) {
            int half = new int[]{15, 12, 8}[i] * scale;
            g.fill(x + W * scale / 2 - half, bottom + i * scale, x + W * scale / 2 + half, bottom + (i+1) * scale, 0x50000000);
        }
        render(g, x, y + bob, scale);
    }
}
