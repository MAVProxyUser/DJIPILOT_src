package org.bouncycastle.util;

import java.io.IOException;
import java.io.OutputStream;
import java.security.PrivilegedAction;
import java.util.ArrayList;

public final class Strings {
    static class StringListImpl extends ArrayList implements StringList {
        private StringListImpl() {
        }

        StringListImpl(org.bouncycastle.util.Strings.1 strings$10) {
        }

        @Override
        public void add(int v, Object object0) {
        }

        public void add(int v, String s) {
        }

        @Override
        public boolean add(Object object0) {
        }

        @Override  // org.bouncycastle.util.StringList
        public boolean add(String s) {
        }

        @Override  // org.bouncycastle.util.StringList
        public String get(int v) {
        }

        @Override
        public Object set(int v, Object object0) {
        }

        public String set(int v, String s) {
        }

        @Override  // org.bouncycastle.util.StringList
        public String[] toStringArray() {
            String[] arr_s = new String[this.size()];
            for(int v = 0; v != arr_s.length; ++v) {
                arr_s[v] = (String)this.get(v);
            }
            return arr_s;
        }

        @Override  // org.bouncycastle.util.StringList
        public String[] toStringArray(int v, int v1) {
        }
    }

    private static String LINE_SEPARATOR;

    static {
    }

    public static char[] asCharArray(byte[] arr_b) {
    }

    public static String fromByteArray(byte[] arr_b) {
    }

    public static String fromUTF8ByteArray(byte[] arr_b) {
    }

    // String Decryptor: 2 succeeded, 0 failed
    public static String lineSeparator() {
    }

    public static StringList newList() {
    }

    public static String[] split(String s, char c) {
    }

    public static int toByteArray(String s, byte[] arr_b, int v) {
    }

    public static byte[] toByteArray(String s) {
    }

    public static byte[] toByteArray(char[] arr_c) {
    }

    public static String toLowerCase(String s) {
    }

    public static void toUTF8ByteArray(char[] arr_c, OutputStream outputStream0) throws IOException {
    }

    public static byte[] toUTF8ByteArray(String s) {
    }

    public static byte[] toUTF8ByteArray(char[] arr_c) {
    }

    public static String toUpperCase(String s) {
    }

    final class org.bouncycastle.util.Strings.1 implements PrivilegedAction {
        @Override
        public Object run() {
        }

        public String run() {
        }
    }

}

