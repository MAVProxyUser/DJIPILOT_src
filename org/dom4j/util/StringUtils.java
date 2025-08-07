package org.dom4j.util;

public final class StringUtils {
    public static boolean endsWithWhitespace(CharSequence charSequence0) {
        return charSequence0.length() == 0 ? false : Character.isWhitespace(charSequence0.charAt(charSequence0.length() - 1));
    }

    public static boolean startsWithWhitespace(CharSequence charSequence0) {
    }
}

