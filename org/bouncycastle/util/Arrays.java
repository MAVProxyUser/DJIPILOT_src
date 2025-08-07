package org.bouncycastle.util;

import java.math.BigInteger;

public final class Arrays {
    public static class Iterator implements java.util.Iterator {
        private final Object[] dataArray;
        private int position;

        public Iterator(Object[] arr_object) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        @Override
        public void remove() {
        }
    }

    public static byte[] append(byte[] arr_b, byte b) {
    }

    public static int[] append(int[] arr_v, int v) {
    }

    public static String[] append(String[] arr_s, String s) {
        if(arr_s == null) {
            return new String[]{s};
        }
        String[] arr_s1 = new String[arr_s.length + 1];
        System.arraycopy(arr_s, 0, arr_s1, 0, arr_s.length);
        arr_s1[arr_s.length] = s;
        return arr_s1;
    }

    public static short[] append(short[] arr_v, short v) {
        if(arr_v == null) {
            return new short[]{v};
        }
        short[] arr_v1 = new short[arr_v.length + 1];
        System.arraycopy(arr_v, 0, arr_v1, 0, arr_v.length);
        arr_v1[arr_v.length] = v;
        return arr_v1;
    }

    public static boolean areEqual(byte[] arr_b, byte[] arr_b1) {
        if(arr_b == arr_b1) {
            return true;
        }
        if(arr_b != null && arr_b1 != null) {
            if(arr_b.length != arr_b1.length) {
                return false;
            }
            for(int v = 0; v != arr_b.length; ++v) {
                if(arr_b[v] != arr_b1[v]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean areEqual(char[] arr_c, char[] arr_c1) {
    }

    public static boolean areEqual(int[] arr_v, int[] arr_v1) {
        if(arr_v == arr_v1) {
            return true;
        }
        if(arr_v != null && arr_v1 != null) {
            if(arr_v.length != arr_v1.length) {
                return false;
            }
            for(int v = 0; v != arr_v.length; ++v) {
                if(arr_v[v] != arr_v1[v]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean areEqual(long[] arr_v, long[] arr_v1) {
    }

    public static boolean areEqual(Object[] arr_object, Object[] arr_object1) {
        if(arr_object == arr_object1) {
            return true;
        }
        if(arr_object != null && arr_object1 != null) {
            if(arr_object.length != arr_object1.length) {
                return false;
            }
            int v = 0;
            while(v != arr_object.length) {
                Object object0 = arr_object[v];
                Object object1 = arr_object1[v];
                if(object0 == null) {
                    if(object1 == null) {
                        goto label_14;
                    }
                    return false;
                }
                if(!object0.equals(object1)) {
                    return false;
                }
            label_14:
                ++v;
            }
            return true;
        }
        return false;
    }

    public static boolean areEqual(short[] arr_v, short[] arr_v1) {
        if(arr_v == arr_v1) {
            return true;
        }
        if(arr_v != null && arr_v1 != null) {
            if(arr_v.length != arr_v1.length) {
                return false;
            }
            for(int v = 0; v != arr_v.length; ++v) {
                if(arr_v[v] != arr_v1[v]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean areEqual(boolean[] arr_z, boolean[] arr_z1) {
    }

    public static byte[] clone(byte[] arr_b) {
    }

    public static byte[] clone(byte[] arr_b, byte[] arr_b1) {
    }

    public static char[] clone(char[] arr_c) {
    }

    public static int[] clone(int[] arr_v) {
        if(arr_v == null) {
            return null;
        }
        int[] arr_v1 = new int[arr_v.length];
        System.arraycopy(arr_v, 0, arr_v1, 0, arr_v.length);
        return arr_v1;
    }

    public static long[] clone(long[] arr_v) {
    }

    public static long[] clone(long[] arr_v, long[] arr_v1) {
    }

    public static BigInteger[] clone(BigInteger[] arr_bigInteger) {
    }

    public static short[] clone(short[] arr_v) {
    }

    public static byte[][] clone(byte[][] arr2_b) {
    }

    public static byte[][][] clone(byte[][][] arr3_b) {
    }

    public static int compareUnsigned(byte[] arr_b, byte[] arr_b1) {
    }

    public static byte[] concatenate(byte[] arr_b, byte[] arr_b1) {
    }

    public static byte[] concatenate(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
        if(arr_b != null && arr_b1 != null && arr_b2 != null) {
            byte[] arr_b3 = new byte[arr_b.length + arr_b1.length + arr_b2.length];
            System.arraycopy(arr_b, 0, arr_b3, 0, arr_b.length);
            System.arraycopy(arr_b1, 0, arr_b3, arr_b.length, arr_b1.length);
            System.arraycopy(arr_b2, 0, arr_b3, arr_b.length + arr_b1.length, arr_b2.length);
            return arr_b3;
        }
        if(arr_b == null) {
            return Arrays.concatenate(arr_b1, arr_b2);
        }
        return arr_b1 == null ? Arrays.concatenate(arr_b, arr_b2) : Arrays.concatenate(arr_b, arr_b1);
    }

    public static byte[] concatenate(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3) {
    }

    public static byte[] concatenate(byte[][] arr2_b) {
    }

    public static int[] concatenate(int[] arr_v, int[] arr_v1) {
    }

    public static boolean constantTimeAreEqual(byte[] arr_b, byte[] arr_b1) {
    }

    public static boolean contains(int[] arr_v, int v) {
    }

    public static boolean contains(short[] arr_v, short v) {
    }

    public static byte[] copyOf(byte[] arr_b, int v) {
    }

    public static char[] copyOf(char[] arr_c, int v) {
    }

    public static int[] copyOf(int[] arr_v, int v) {
    }

    public static long[] copyOf(long[] arr_v, int v) {
    }

    public static BigInteger[] copyOf(BigInteger[] arr_bigInteger, int v) {
    }

    public static byte[] copyOfRange(byte[] arr_b, int v, int v1) {
    }

    public static int[] copyOfRange(int[] arr_v, int v, int v1) {
    }

    public static long[] copyOfRange(long[] arr_v, int v, int v1) {
    }

    public static BigInteger[] copyOfRange(BigInteger[] arr_bigInteger, int v, int v1) {
    }

    public static void fill(byte[] arr_b, byte b) {
    }

    public static void fill(char[] arr_c, char c) {
    }

    public static void fill(int[] arr_v, int v) {
    }

    public static void fill(long[] arr_v, long v) {
    }

    public static void fill(short[] arr_v, short v) {
    }

    private static int getLength(int v, int v1) {
    }

    public static int hashCode(byte[] arr_b) {
    }

    public static int hashCode(byte[] arr_b, int v, int v1) {
    }

    public static int hashCode(char[] arr_c) {
    }

    public static int hashCode(int[] arr_v) {
    }

    public static int hashCode(int[] arr_v, int v, int v1) {
    }

    public static int hashCode(long[] arr_v) {
    }

    public static int hashCode(long[] arr_v, int v, int v1) {
    }

    public static int hashCode(Object[] arr_object) {
        if(arr_object == null) {
            return 0;
        }
        int v = arr_object.length;
        int v1;
        for(v1 = v + 1; true; v1 = v1 * 0x101 ^ arr_object[v].hashCode()) {
            --v;
            if(v < 0) {
                return v1;
            }
        }
        return v1;
    }

    public static int hashCode(short[] arr_v) {
    }

    public static int hashCode(int[][] arr2_v) {
    }

    public static int hashCode(short[][] arr2_v) {
    }

    public static int hashCode(short[][][] arr3_v) {
    }

    public static byte[] prepend(byte[] arr_b, byte b) {
    }

    public static int[] prepend(int[] arr_v, int v) {
    }

    public static short[] prepend(short[] arr_v, short v) {
    }

    public static byte[] reverse(byte[] arr_b) {
    }

    public static int[] reverse(int[] arr_v) {
    }
}

