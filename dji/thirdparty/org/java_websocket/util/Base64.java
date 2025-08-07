package dji.thirdparty.org.java_websocket.util;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;

public class Base64 {
    public static class InputStream extends FilterInputStream {
        private boolean breakLines;
        private byte[] buffer;
        private int bufferLength;
        private byte[] decodabet;
        private boolean encode;
        private int lineLength;
        private int numSigBytes;
        private int options;
        private int position;

        public InputStream(java.io.InputStream inputStream0) {
        }

        public InputStream(java.io.InputStream inputStream0, int v) {
        }

        @Override
        public int read() throws IOException {
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    public static class OutputStream extends FilterOutputStream {
        private byte[] b4;
        private boolean breakLines;
        private byte[] buffer;
        private int bufferLength;
        private byte[] decodabet;
        private boolean encode;
        private int lineLength;
        private int options;
        private int position;
        private boolean suspendEncoding;

        public OutputStream(java.io.OutputStream outputStream0) {
        }

        public OutputStream(java.io.OutputStream outputStream0, int v) {
        }

        @Override
        public void close() throws IOException {
            this.flushBase64();
            super.close();
            this.buffer = null;
            this.out = null;
        }

        public void flushBase64() throws IOException {
        }

        public void resumeEncoding() {
        }

        public void suspendEncoding() throws IOException {
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    static final boolean $assertionsDisabled;
    public static final int DECODE;
    public static final int DONT_GUNZIP;
    public static final int DO_BREAK_LINES;
    public static final int ENCODE;
    private static final byte EQUALS_SIGN;
    private static final byte EQUALS_SIGN_ENC;
    public static final int GZIP;
    private static final int MAX_LINE_LENGTH;
    private static final byte NEW_LINE;
    public static final int NO_OPTIONS;
    public static final int ORDERED;
    private static final String PREFERRED_ENCODING;
    public static final int URL_SAFE;
    private static final byte WHITE_SPACE_ENC;
    private static final byte[] _ORDERED_ALPHABET;
    private static final byte[] _ORDERED_DECODABET;
    private static final byte[] _STANDARD_ALPHABET;
    private static final byte[] _STANDARD_DECODABET;
    private static final byte[] _URL_SAFE_ALPHABET;
    private static final byte[] _URL_SAFE_DECODABET;

    static {
    }

    static byte[] access$000(int v) {
    }

    static byte[] access$100(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2, int v3) {
        return Base64.encode3to4(arr_b, v, v1, arr_b1, v2, v3);
    }

    static int access$200(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    static byte[] access$300(byte[] arr_b, byte[] arr_b1, int v, int v1) {
    }

    public static byte[] decode(String s) throws IOException {
    }

    public static byte[] decode(String s, int v) throws IOException {
    }

    public static byte[] decode(byte[] arr_b) throws IOException {
    }

    public static byte[] decode(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }

    private static int decode4to3(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    public static void decodeFileToFile(String s, String s1) throws IOException {
    }

    public static byte[] decodeFromFile(String s) throws IOException {
        byte[] arr_b1;
        InputStream base64$InputStream1;
        byte[] arr_b;
        File file0;
        InputStream base64$InputStream0 = null;
        try {
            file0 = new File(s);
            if(file0.length() > 0x7FFFFFFFL) {
                throw new IOException("File is too big for this convenience method (" + file0.length() + " bytes).");
            }
            arr_b = new byte[((int)file0.length())];
            base64$InputStream1 = new InputStream(new BufferedInputStream(new FileInputStream(file0)), 0);
        }
        catch(IOException iOException0) {
            throw iOException0;
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
        int v = 0;
        try {
            while(true) {
                int v1 = base64$InputStream1.read(arr_b, v, 0x1000);
                if(v1 < 0) {
                    break;
                }
                v += v1;
            }
            arr_b1 = new byte[v];
            System.arraycopy(arr_b, 0, arr_b1, 0, v);
            goto label_19;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            base64$InputStream0 = base64$InputStream1;
            goto label_26;
        }
        base64$InputStream0 = base64$InputStream1;
        throw iOException0;
        try {
        label_19:
            base64$InputStream1.close();
        }
        catch(Exception unused_ex) {
        }
        return arr_b1;
        try {
            throw new IOException("File is too big for this convenience method (" + file0.length() + " bytes).");
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
        try {
            throw iOException0;
        }
        catch(Throwable throwable0) {
        }
        try {
        label_26:
            base64$InputStream0.close();
        }
        catch(Exception unused_ex) {
        }
        throw throwable0;
    }

    public static void decodeToFile(String s, String s1) throws IOException {
    }

    public static Object decodeToObject(String s) throws IOException, ClassNotFoundException {
        return Base64.decodeToObject(s, 0, null);
    }

    public static Object decodeToObject(String s, int v, ClassLoader classLoader0) throws IOException, ClassNotFoundException {

        final class dji.thirdparty.org.java_websocket.util.Base64.1 extends ObjectInputStream {
            final ClassLoader val$loader;

            dji.thirdparty.org.java_websocket.util.Base64.1(java.io.InputStream inputStream0, ClassLoader classLoader0) {
                this.val$loader = classLoader0;
                super(inputStream0);
            }

            @Override
            public Class resolveClass(ObjectStreamClass objectStreamClass0) throws IOException, ClassNotFoundException {
                Class class0 = Class.forName(objectStreamClass0.getName(), false, this.val$loader);
                return class0 == null ? super.resolveClass(objectStreamClass0) : class0;
            }
        }

    }

    public static void encode(ByteBuffer byteBuffer0, ByteBuffer byteBuffer1) {
    }

    public static void encode(ByteBuffer byteBuffer0, CharBuffer charBuffer0) {
    }

    private static byte[] encode3to4(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2, int v3) {
    }

    private static byte[] encode3to4(byte[] arr_b, byte[] arr_b1, int v, int v1) {
    }

    public static String encodeBytes(byte[] arr_b) {
    }

    public static String encodeBytes(byte[] arr_b, int v) throws IOException {
    }

    public static String encodeBytes(byte[] arr_b, int v, int v1) {
        try {
            return Base64.encodeBytes(arr_b, v, v1, 0);
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    public static String encodeBytes(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }

    public static byte[] encodeBytesToBytes(byte[] arr_b) {
    }

    public static byte[] encodeBytesToBytes(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }

    public static void encodeFileToFile(String s, String s1) throws IOException {
    }

    public static String encodeFromFile(String s) throws IOException {
    }

    public static String encodeObject(Serializable serializable0) throws IOException {
    }

    public static String encodeObject(Serializable serializable0, int v) throws IOException {
    }

    public static void encodeToFile(byte[] arr_b, String s) throws IOException {
    }

    private static final byte[] getAlphabet(int v) {
    }

    private static final byte[] getDecodabet(int v) {
    }
}

