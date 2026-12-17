package dev.korinetwork.nullbrand.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** The legacy path used where MiniMessage is missing (BungeeCord, plain Spigot). */
class ColorUtilTest {
    private static final String HEX_FF00FF = "§x§f§f§0§0§f§f";
    private static final String HEX_00FFFF = "§x§0§0§f§f§f§f";

    @Test void gradientBecomesOneHexColourPerCharacter() {
        String out = ColorUtil.translate("<gradient:#ff00ff:#00ffff>Abc</gradient>");
        assertFalse(out.contains("<") || out.contains("gradient"), out);
        assertTrue(out.startsWith(HEX_FF00FF + "A"), out);
        assertTrue(out.endsWith(HEX_00FFFF + "c"), out);
        assertEquals(3, out.split("§x", -1).length - 1, out);
    }

    @Test void gradientWithoutClosingTagRunsToTheEnd() {
        String out = ColorUtil.translate("<gradient:#ff00ff:#00ffff>NullBrand Network");
        assertFalse(out.contains("<"), out);
        assertTrue(out.endsWith(HEX_00FFFF + "k"), out);
    }

    @Test void gradientKeepsBoldOnEveryCharacter() {
        String out = ColorUtil.translate("<gradient:#ff00ff:#00ffff>&lAb</gradient>");
        assertEquals(HEX_FF00FF + "§lA" + HEX_00FFFF + "§lb", out);
    }

    @Test void namedColourTagsAndClosingTags() {
        assertEquals("§7▶ §f0§r players", ColorUtil.translate("&7▶ <white>0</white> players"));
        assertEquals("§lHi§r", ColorUtil.translate("<bold>Hi</bold>"));
    }

    @Test void rainbowAndUnknownTags() {
        String out = ColorUtil.translate("<rainbow>ab</rainbow>");
        assertTrue(out.startsWith("§x§f§f§0§0§0§0a"), out);
        assertEquals("<unknown>x", ColorUtil.translate("<unknown>x"));
        assertEquals("a < b > c", ColorUtil.translate("a < b > c"));
    }

    @Test void plainLegacyAndHexStillWork() {
        assertEquals("§cHi", ColorUtil.translate("&cHi"));
        assertEquals(HEX_FF00FF + "x", ColorUtil.translate("&#ff00ffx"));
        assertEquals(HEX_FF00FF + "x", ColorUtil.translate("<#ff00ff>x"));
    }
}
