package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import okio.BufferedSink;
import okio.BufferedSource;

public abstract class JsonReader implements Closeable {
    public static final class Options {
        final okio.Options bjQ;
        final String[] strings;

        private Options(String[] arr_s, okio.Options options0) {
            this.strings = arr_s;
            this.bjQ = options0;
        }

        public static Options Wwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Token extends Enum {
        public static final enum Token BEGIN_ARRAY;
        public static final enum Token BEGIN_OBJECT;
        public static final enum Token BOOLEAN;
        public static final enum Token END_ARRAY;
        public static final enum Token END_DOCUMENT;
        public static final enum Token END_OBJECT;
        public static final enum Token NAME;
        public static final enum Token NULL;
        public static final enum Token NUMBER;
        public static final enum Token STRING;
        private static final Token[] bjR;

        static {
            Token.BEGIN_ARRAY = new Token("BEGIN_ARRAY", 0);
            Token.END_ARRAY = new Token("END_ARRAY", 1);
            Token.BEGIN_OBJECT = new Token("BEGIN_OBJECT", 2);
            Token.END_OBJECT = new Token("END_OBJECT", 3);
            Token.NAME = new Token("NAME", 4);
            Token.STRING = new Token("STRING", 5);
            Token.NUMBER = new Token("NUMBER", 6);
            Token.BOOLEAN = new Token("BOOLEAN", 7);
            Token.NULL = new Token("NULL", 8);
            Token.END_DOCUMENT = new Token("END_DOCUMENT", 9);
            Token.bjR = new Token[]{Token.BEGIN_ARRAY, Token.END_ARRAY, Token.BEGIN_OBJECT, Token.END_OBJECT, Token.NAME, Token.STRING, Token.NUMBER, Token.BOOLEAN, Token.NULL, Token.END_DOCUMENT};
        }

        private Token(String s, int v) {
        }

        public static Token valueOf(String s) {
        }

        public static Token[] values() {
        }
    }

    private static final String[] REPLACEMENT_CHARS;
    int[] bjO;
    boolean bjP;
    boolean lenient;
    int[] pathIndices;
    String[] pathNames;
    int stackSize;

    static {
    }

    final JsonEncodingException Sssss(String s) throws JsonEncodingException {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedSink bufferedSink0, String s) throws IOException {
    }

    public static JsonReader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedSource bufferedSource0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedSink bufferedSink0, String s) throws IOException {
    }

    public abstract int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Options arg1) throws IOException;

    public abstract void beginArray() throws IOException;

    public abstract void beginObject() throws IOException;

    final void dk(int v) {
    }

    public abstract void endArray() throws IOException;

    public abstract void endObject() throws IOException;

    public final String getPath() {
    }

    public abstract boolean hasNext() throws IOException;

    public abstract boolean nextBoolean() throws IOException;

    public abstract double nextDouble() throws IOException;

    public abstract int nextInt() throws IOException;

    public abstract String nextName() throws IOException;

    public abstract String nextString() throws IOException;

    public abstract void skipValue() throws IOException;

    public abstract Token wB() throws IOException;

    public abstract void wC() throws IOException;
}

