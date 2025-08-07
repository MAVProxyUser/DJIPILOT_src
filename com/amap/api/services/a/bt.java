package com.amap.api.services.a;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPInputStream;

public class bt {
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
            super(outputStream0);
            boolean z = true;
            this.f = (v & 8) != 0;
            if((v & 1) == 0) {
                z = false;
            }
            this.a = z;
            this.d = this.a ? 3 : 4;
            this.c = new byte[this.d];
            this.b = 0;
            this.e = 0;
            this.h = false;
            this.g = new byte[4];
            this.i = v;
            this.j = bt.a(v);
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
        GZIPInputStream gZIPInputStream0;
        ByteArrayInputStream byteArrayInputStream0;
        ByteArrayOutputStream byteArrayOutputStream1;
        byte[] arr_b;
        if(s != null) {
            try {
                arr_b = s.getBytes("US-ASCII");
            }
            catch(UnsupportedEncodingException unused_ex) {
                arr_b = s.getBytes();
            }
            byte[] arr_b1 = bt.c(arr_b, 0, arr_b.length, v);
            if(arr_b1 != null && arr_b1.length >= 4 && (v & 4) == 0 && 0x8B1F == (arr_b1[0] & 0xFF | arr_b1[1] << 8 & 0xFF00)) {
                byte[] arr_b2 = new byte[0x800];
                ByteArrayOutputStream byteArrayOutputStream0 = null;
                try {
                    byteArrayOutputStream1 = new ByteArrayOutputStream();
                }
                catch(IOException iOException0) {
                    byteArrayInputStream0 = null;
                    gZIPInputStream0 = null;
                    goto label_46;
                }
                catch(Throwable throwable0) {
                    byteArrayOutputStream1 = null;
                    byteArrayInputStream0 = null;
                    goto label_56;
                }
                try {
                    byteArrayInputStream0 = new ByteArrayInputStream(arr_b1);
                }
                catch(IOException iOException0) {
                    byteArrayInputStream0 = null;
                    gZIPInputStream0 = null;
                    goto label_44;
                }
                catch(Throwable throwable0) {
                    byteArrayInputStream0 = null;
                    goto label_56;
                }
                try {
                    gZIPInputStream0 = new GZIPInputStream(byteArrayInputStream0);
                }
                catch(IOException iOException0) {
                    gZIPInputStream0 = null;
                    goto label_44;
                }
                catch(Throwable throwable0) {
                    goto label_56;
                }
                try {
                    while(true) {
                        int v1 = gZIPInputStream0.read(arr_b2);
                        if(v1 < 0) {
                            break;
                        }
                        byteArrayOutputStream1.write(arr_b2, 0, v1);
                    }
                    arr_b1 = byteArrayOutputStream1.toByteArray();
                    goto label_60;
                }
                catch(IOException iOException0) {
                label_44:
                    byteArrayOutputStream0 = byteArrayOutputStream1;
                    try {
                    label_46:
                        iOException0.printStackTrace();
                    }
                    catch(Throwable throwable0) {
                        byteArrayOutputStream1 = byteArrayOutputStream0;
                        goto label_55;
                    }
                    try {
                        byteArrayOutputStream0.close();
                    }
                    catch(Exception unused_ex) {
                    }
                    goto label_61;
                }
                catch(Throwable throwable0) {
                }
            label_55:
                byteArrayOutputStream0 = gZIPInputStream0;
                try {
                label_56:
                    byteArrayOutputStream1.close();
                }
                catch(Exception unused_ex) {
                }
                try {
                    ((GZIPInputStream)byteArrayOutputStream0).close();
                }
                catch(Exception unused_ex) {
                }
                try {
                    byteArrayInputStream0.close();
                }
                catch(Exception unused_ex) {
                }
                throw throwable0;
                try {
                label_60:
                    byteArrayOutputStream1.close();
                }
                catch(Exception unused_ex) {
                }
                try {
                label_61:
                    gZIPInputStream0.close();
                }
                catch(Exception unused_ex) {
                }
                try {
                    byteArrayInputStream0.close();
                }
                catch(Exception unused_ex) {
                }
            }
            return arr_b1;
        }
        throw new NullPointerException("Input string was null.");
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
    }

    private static final byte[] c(int v) {
    }

    public static byte[] c(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }
}

