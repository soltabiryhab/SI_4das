
package tn.esprit.autoloc.utils;

public final class Utils {

    private Utils() {
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.isBlank();
    }
}
