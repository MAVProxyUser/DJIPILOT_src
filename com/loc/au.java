package com.loc;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

public final class au {
    public static final Charset a;
    static final Charset b;

    static {
        au.a = Charset.forName("US-ASCII");
        au.b = Charset.forName("UTF-8");
    }

    static void a(Closeable closeable0) {
    }

    static void a(File file0) throws IOException {
    }
}

