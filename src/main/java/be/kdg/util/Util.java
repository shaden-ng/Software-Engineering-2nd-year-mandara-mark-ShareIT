package be.kdg.util;

public final class Util {

    private Util() {
    }

    public static String truncateString(String str) {
        if (str.length() <= 20) {
            return str;
        }
        return str.substring(0, 20 - 3) + "...";
    }
}