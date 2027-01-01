package dev.worldw1.pearlpulse;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.*;

public final class PearlPulse implements ClientModInitializer {
  private static final Config C =
      new Config("refill", "0", "width", "90", "hideReady", "1", "x", "8", "y", "52", "color", "0x89EBDA");

  public static int num(String key, int fallback) {
    return switch (key) {
      case "refill" -> C.number(key, fallback, 0, 1);
      case "width" -> C.number(key, fallback, 1, 500);
      case "hideReady" -> C.number(key, fallback, 0, 1);
      case "x" -> C.number(key, fallback, 0, 16384);
      case "y" -> C.number(key, fallback, 0, 16384);
      case "color" -> C.number(key, fallback, 0, 16777215);
      default -> fallback;
    };
  }

  public void onInitializeClient() {
    HudElementRegistry.addLast(
        Identifier.fromNamespaceAndPath("pearlpulse", "hud"),
        (g, time) -> {
          var mc = Minecraft.getInstance();
          var p = mc.player;
          if (p == null || mc.screen != null || mc.options.hideGui || p.isSpectator()) return;
          int x = num("x", 8), y = num("y", 8), color = 0xff000000 | num("color", 0x89EBDA);
          String label = "";
          var stack = Items.ENDER_PEARL.getDefaultInstance();
          label = "Pearl ";
          float left =
              p.getCooldowns()
                  .getCooldownPercent(
                      stack, mc.getDeltaTracker().getGameTimeDeltaPartialTick(false));
          if (left <= 0 && num("hideReady", 0) == 1) return;
          label += left > 0 ? (int) Math.ceil(left * 100) + "%" : "Ready";
          g.fill(x, y + 11, x + (int) ((num("refill",0)==1?1-left:left) * num("width", 90)), y + 13, color);
          if (!label.isEmpty()) {
            g.fill(x, y, x + mc.font.width(label) + 8, y + 12, 0xb0101724);
            g.drawString(mc.font, label, x + 4, y + 2, color, true);
          }
        });
  }
}
