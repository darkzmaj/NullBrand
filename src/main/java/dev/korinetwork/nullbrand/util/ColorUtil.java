package dev.korinetwork.nullbrand.util;

public final class ColorUtil {

    private static final char SECTION = '\u00A7';
    private static final int HEX_RGB_LEN = 6;

    private ColorUtil() {
    }

    public static String translate(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        String value = expandMiniTags(input);
        value = replaceHexTags(value);
        value = replaceHexCodes(value);
        return translateLegacy(value);
    }

    private static final String[] NAMED = {"black", "dark_blue", "dark_green", "dark_aqua", "dark_red",
            "dark_purple", "gold", "gray", "dark_gray", "blue", "green", "aqua", "red", "light_purple",
            "yellow", "white"};
    private static final String[][] DECORATIONS = {{"obfuscated", "k"}, {"obf", "k"}, {"bold", "l"}, {"b", "l"},
            {"strikethrough", "m"}, {"st", "m"}, {"underlined", "n"}, {"u", "n"}, {"italic", "o"}, {"i", "o"},
            {"em", "o"}, {"reset", "r"}};

    /**
     * Platforms without MiniMessage (BungeeCord, plain Spigot) get the common MiniMessage tags as legacy codes:
     * gradients and rainbow become one hex colour per character, named colours and decorations become
     * {@code &} codes, and closing tags reset formatting. Unknown tags are left as they are.
     */
    static String expandMiniTags(String input) {
        if (input.indexOf('<') < 0) {
            return input;
        }
        StringBuilder out = new StringBuilder(input.length() * 2);
        int i = 0;
        while (i < input.length()) {
            char c = input.charAt(i);
            int end = c == '<' ? input.indexOf('>', i + 1) : -1;
            if (end < 0) {
                out.append(c);
                i++;
                continue;
            }
            String tag = input.substring(i + 1, end).toLowerCase(java.util.Locale.ROOT);
            if (tag.startsWith("gradient:") || tag.equals("rainbow") || tag.startsWith("rainbow:")) {
                boolean rainbow = tag.startsWith("rainbow");
                String close = rainbow ? "</rainbow>" : "</gradient>";
                int closeAt = input.toLowerCase(java.util.Locale.ROOT).indexOf(close, end + 1);
                int textEnd = closeAt < 0 ? input.length() : closeAt;
                int[] stops = rainbow ? null : parseStops(tag.substring("gradient:".length()));
                if (rainbow || stops != null) {
                    out.append(colourEach(expandMiniTags(input.substring(end + 1, textEnd)), stops));
                    i = closeAt < 0 ? input.length() : closeAt + close.length();
                    continue;
                }
            }
            String code = tagCode(tag);
            if (code != null) {
                out.append('&').append(code);
                i = end + 1;
                continue;
            }
            if (tag.startsWith("/") && tagCode(tag.substring(1)) != null) {
                out.append("&r");
                i = end + 1;
                continue;
            }
            out.append(c);
            i++;
        }
        return out.toString();
    }

    private static String tagCode(String tag) {
        for (int n = 0; n < NAMED.length; n++) {
            if (NAMED[n].equals(tag) || ("grey".equals(tag) && n == 7) || ("dark_grey".equals(tag) && n == 8)) {
                return Integer.toHexString(n);
            }
        }
        for (String[] d : DECORATIONS) {
            if (d[0].equals(tag)) {
                return d[1];
            }
        }
        return null;
    }

    private static int[] parseStops(String spec) {
        String[] parts = spec.split(":");
        java.util.List<Integer> stops = new java.util.ArrayList<>();
        for (String p : parts) {
            String hex = p.startsWith("#") ? p.substring(1) : p;
            if (isHex(hex)) {
                stops.add(Integer.parseInt(hex, 16));
            } else {
                int n = java.util.Arrays.asList(NAMED).indexOf(p);
                if (n >= 0) stops.add(NAMED_RGB[n]);
            }
        }
        return stops.size() >= 2 ? stops.stream().mapToInt(Integer::intValue).toArray() : null;
    }

    private static final int[] NAMED_RGB = {0x000000, 0x0000AA, 0x00AA00, 0x00AAAA, 0xAA0000, 0xAA00AA, 0xFFAA00,
            0xAAAAAA, 0x555555, 0x5555FF, 0x55FF55, 0x55FFFF, 0xFF5555, 0xFF55FF, 0xFFFF55, 0xFFFFFF};

    /** One {@code &#RRGGBB} before every visible character; {@code stops == null} means rainbow. */
    private static String colourEach(String text, int[] stops) {
        int visible = 0;
        for (int k = 0; k < text.length(); k++) {
            if (isCodeAt(text, k)) { k++; continue; }
            if (text.charAt(k) != '\n') visible++;
        }
        StringBuilder out = new StringBuilder(text.length() * 9);
        StringBuilder formats = new StringBuilder();
        int index = 0;
        for (int k = 0; k < text.length(); k++) {
            char ch = text.charAt(k);
            if (isCodeAt(text, k)) {
                char code = Character.toLowerCase(text.charAt(k + 1));
                if (code == 'r') formats.setLength(0); else if (code >= 'k' && code <= 'o') formats.append('&').append(code);
                k++;
                continue;
            }
            if (ch == '\n' || ch == ' ') {
                out.append(ch);
                if (ch != '\n') index++;
                continue;
            }
            double t = visible <= 1 ? 0 : (double) index / (visible - 1);
            int rgb = stops == null ? rainbow(t) : interpolate(stops, t);
            out.append("&#").append(String.format("%06X", rgb)).append(formats).append(ch);
            index++;
        }
        return out.toString();
    }

    private static boolean isCodeAt(String s, int k) {
        return (s.charAt(k) == '&' || s.charAt(k) == SECTION) && k + 1 < s.length()
                && s.charAt(k + 1) != '#' && isLegacy(s.charAt(k + 1));
    }

    private static int interpolate(int[] stops, double t) {
        double pos = t * (stops.length - 1);
        int seg = Math.min((int) pos, stops.length - 2);
        double f = pos - seg;
        int a = stops[seg], b = stops[seg + 1];
        int r = (int) Math.round(((a >> 16) & 0xFF) + (((b >> 16) & 0xFF) - ((a >> 16) & 0xFF)) * f);
        int g = (int) Math.round(((a >> 8) & 0xFF) + (((b >> 8) & 0xFF) - ((a >> 8) & 0xFF)) * f);
        int bl = (int) Math.round((a & 0xFF) + ((b & 0xFF) - (a & 0xFF)) * f);
        return (r << 16) | (g << 8) | bl;
    }

    private static int rainbow(double t) {
        return java.awt.Color.HSBtoRGB((float) t, 1f, 1f) & 0xFFFFFF;
    }

    /**
     * Hover text must not support hex colors. We strip common hex syntaxes and only translate legacy palette
     * colors (&0 - &f) to section sign formatting.
     */
    public static String translateHover(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        String stripped = stripHexEverywhere(input);
        return translatePaletteColors(stripped);
    }

    private static String replaceHexTags(String input) {
        StringBuilder out = new StringBuilder(input.length());
        int i = 0;
        while (i < input.length()) {
            char c = input.charAt(i);
            if (c == '<' && i + 8 < input.length() && input.charAt(i + 1) == '#') {
                String hex = input.substring(i + 2, i + 8);
                if (isHex(hex) && input.charAt(i + 8) == '>') {
                    out.append(toLegacyHex(hex));
                    i += 9;
                    continue;
                }
            }
            if (c == '<' && i + 3 < input.length() && input.charAt(i + 1) == '/' && input.charAt(i + 2) == '#') {
                int end = input.indexOf('>', i + 3);
                if (end != -1) {
                    out.append(SECTION).append('r');
                    i = end + 1;
                    continue;
                }
            }
            out.append(c);
            i++;
        }
        return out.toString();
    }

    private static String replaceHexCodes(String input) {
        StringBuilder out = new StringBuilder(input.length());
        int i = 0;
        while (i < input.length()) {
            char c = input.charAt(i);
            if (c == '&' && i + 7 < input.length() && input.charAt(i + 1) == '#') {
                String hex = input.substring(i + 2, i + 8);
                if (isHex(hex)) {
                    out.append(toLegacyHex(hex));
                    i += 8;
                    continue;
                }
            }
            if (c == '#' && i + 6 < input.length()) {
                String hex = input.substring(i + 1, i + 7);
                if (isHex(hex)) {
                    out.append(toLegacyHex(hex));
                    i += 7;
                    continue;
                }
            }
            out.append(c);
            i++;
        }
        return out.toString();
    }

    private static String translateLegacy(String input) {
        StringBuilder out = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '&' && i + 1 < input.length()) {
                char code = input.charAt(i + 1);
                if (isLegacy(code)) {
                    out.append(SECTION).append(Character.toLowerCase(code));
                    i++;
                    continue;
                }
            }
            out.append(c);
        }
        return out.toString();
    }

    private static String translatePaletteColors(String input) {
        StringBuilder out = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '&' && i + 1 < input.length()) {
                char code = input.charAt(i + 1);
                if (isPaletteColor(code)) {
                    out.append(SECTION).append(Character.toLowerCase(code));
                    i++;
                    continue;
                }
            }
            out.append(c);
        }
        return out.toString();
    }

    private static String stripHexEverywhere(String input) {
        StringBuilder out = new StringBuilder(input.length());
        int i = 0;
        while (i < input.length()) {
            char c = input.charAt(i);

            // &#RRGGBB
            if (c == '&' && i + 2 + HEX_RGB_LEN <= input.length() && input.charAt(i + 1) == '#') {
                String hex = input.substring(i + 2, i + 2 + HEX_RGB_LEN);
                if (isHex(hex)) {
                    i += 2 + HEX_RGB_LEN;
                    continue;
                }
            }

            // #RRGGBB
            if (c == '#' && i + HEX_RGB_LEN < input.length()) {
                String hex = input.substring(i + 1, i + 1 + HEX_RGB_LEN);
                if (isHex(hex)) {
                    i += 1 + HEX_RGB_LEN;
                    continue;
                }
            }

            // <#RRGGBB> and </#...>
            if (c == '<') {
                if (i + 2 + HEX_RGB_LEN < input.length() && input.charAt(i + 1) == '#') {
                    String hex = input.substring(i + 2, i + 2 + HEX_RGB_LEN);
                    if (isHex(hex) && input.charAt(i + 2 + HEX_RGB_LEN) == '>') {
                        i += 3 + HEX_RGB_LEN;
                        continue;
                    }
                }
                if (i + 3 < input.length() && input.charAt(i + 1) == '/' && input.charAt(i + 2) == '#') {
                    int end = input.indexOf('>', i + 3);
                    if (end != -1) {
                        i = end + 1;
                        continue;
                    }
                }
            }

            // §x§R§R§G§G§B§B
            if (c == SECTION && i + 13 < input.length() && (input.charAt(i + 1) == 'x' || input.charAt(i + 1) == 'X')) {
                boolean ok = true;
                for (int j = 0; j < 6; j++) {
                    int base = i + 2 + (j * 2);
                    if (input.charAt(base) != SECTION || !isHexChar(input.charAt(base + 1))) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    i += 14;
                    continue;
                }
            }

            out.append(c);
            i++;
        }
        return out.toString();
    }

    private static String toLegacyHex(String hex) {
        StringBuilder out = new StringBuilder(14);
        out.append(SECTION).append('x');
        for (int i = 0; i < hex.length(); i++) {
            out.append(SECTION).append(Character.toLowerCase(hex.charAt(i)));
        }
        return out.toString();
    }

    private static boolean isHex(String hex) {
        if (hex.length() != 6) {
            return false;
        }
        for (int i = 0; i < hex.length(); i++) {
            if (!isHexChar(hex.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isHexChar(char c) {
        return (c >= '0' && c <= '9')
                || (c >= 'a' && c <= 'f')
                || (c >= 'A' && c <= 'F');
    }

    private static boolean isPaletteColor(char c) {
        return (c >= '0' && c <= '9')
                || (c >= 'a' && c <= 'f')
                || (c >= 'A' && c <= 'F');
    }

    private static boolean isLegacy(char c) {
        return (c >= '0' && c <= '9')
                || (c >= 'a' && c <= 'f')
                || (c >= 'A' && c <= 'F')
                || (c >= 'k' && c <= 'o')
                || (c >= 'K' && c <= 'O')
                || c == 'r'
                || c == 'R';
    }
}
