package com.drew.lang;

import java.nio.charset.Charset;

public final class Charsets {
    public static final Charset ISO_8859_1;
    public static final Charset UTF_16;
    public static final Charset UTF_16BE;
    public static final Charset UTF_16LE;
    public static final Charset UTF_8;
    public static final Charset ali;

    static {
        Charsets.UTF_8 = Charset.forName("UTF-8");
        Charsets.UTF_16 = Charset.forName("UTF-16");
        Charsets.ISO_8859_1 = Charset.forName("ISO-8859-1");
        Charsets.ali = Charset.forName("US-ASCII");
        Charsets.UTF_16BE = Charset.forName("UTF-16BE");
        Charsets.UTF_16LE = Charset.forName("UTF-16LE");
    }
}

