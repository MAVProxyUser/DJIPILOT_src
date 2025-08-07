package com.amap.api.mapcore.util;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class gr {
    public static class a extends FilterOutputStream {
        private boolean a;
        private int b;
        private byte[] c;
        private int d;
        private int e;
        private boolean f;
        private byte[] g;
        private boolean h;
        private int i;
        private byte[] j;

        public a(OutputStream outputStream0, int v) {
        }

        public void a() throws IOException {
        }

        @Override
        public void close() throws IOException {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    static final boolean a;
    private static final byte[] b;
    private static final byte[] c;
    private static final byte[] d;
    private static final byte[] e;
    private static final byte[] f;
    private static final byte[] g;

    static {
    }

    static int a(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    public static String a(byte[] arr_b) {
    }

    public static String a(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }

    static byte[] a(int v) {
    }

    public static byte[] a(String s) throws IOException {
    }

    public static byte[] a(String s, int v) throws IOException {
    }

    private static byte[] a(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2, int v3) {
    }

    static byte[] a(byte[] arr_b, byte[] arr_b1, int v, int v1) {
    }

    private static int b(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    private static final byte[] b(int v) {
    }

    public static byte[] b(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }

    private static byte[] b(byte[] arr_b, byte[] arr_b1, int v, int v1) {
        gr.a(arr_b1, 0, v, arr_b, 0, v1);
        return arr_b;
    }

    private static final byte[] c(int v) {
        if((v & 16) == 16) {
            return gr.e;
        }
        return (v & 0x20) == 0x20 ? gr.g : gr.c;
    }

    public static byte[] c(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }
}

