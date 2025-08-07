package org.apache.commons.net.util;

import java.nio.charset.Charset;

public class Charsets {
    public static Charset toCharset(String s) {
    }

    public static Charset toCharset(String s, String s1) {
        return s == null ? Charset.forName(s1) : Charset.forName(s);
    }
}

