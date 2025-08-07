package org.bouncycastle.pqc.crypto.xmss;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import org.bouncycastle.crypto.Digest;

public class XMSSUtil {
    public static long bytesToXBigEndian(byte[] arr_b, int v, int v1) {
    }

    public static int calculateTau(int v, int v1) {
    }

    public static byte[] cloneArray(byte[] arr_b) {
    }

    public static byte[][] cloneArray(byte[][] arr2_b) {
        if(!XMSSUtil.hasNullPointer(arr2_b)) {
            byte[][] arr2_b1 = new byte[arr2_b.length][];
            for(int v = 0; v < arr2_b.length; ++v) {
                arr2_b1[v] = new byte[arr2_b[v].length];
                for(int v1 = 0; v1 < arr2_b[v].length; ++v1) {
                    arr2_b1[v][v1] = arr2_b[v][v1];
                }
            }
            return arr2_b1;
        }
        throw new NullPointerException("in has null pointers");
    }

    public static boolean compareByteArray(byte[] arr_b, byte[] arr_b1) {
    }

    public static boolean compareByteArray(byte[][] arr2_b, byte[][] arr2_b1) {
    }

    public static byte[] concat(byte[][] arr2_b) {
    }

    public static void copyBytesAtOffset(byte[] arr_b, byte[] arr_b1, int v) {
    }

    public static Object deserialize(byte[] arr_b) throws IOException, ClassNotFoundException {
        return new ObjectInputStream(new ByteArrayInputStream(arr_b)).readObject();
    }

    public static void dumpByteArray(byte[][] arr2_b) {
    }

    public static byte[] extractBytesAtOffset(byte[] arr_b, int v, int v1) {
    }

    public static int getDigestSize(Digest digest0) {
    }

    public static int getLeafIndex(long v, int v1) {
    }

    public static long getTreeIndex(long v, int v1) {
    }

    public static boolean hasNullPointer(byte[][] arr2_b) {
    }

    public static void intToBytesBigEndianOffset(byte[] arr_b, int v, int v1) {
    }

    public static boolean isIndexValid(int v, long v1) {
    }

    public static boolean isNewAuthenticationPathNeeded(long v, int v1, int v2) {
    }

    public static boolean isNewBDSInitNeeded(long v, int v1, int v2) {
    }

    public static int log2(int v) {
    }

    public static void longToBytesBigEndianOffset(byte[] arr_b, long v, int v1) {
    }

    public static byte[] serialize(Object object0) throws IOException {
    }

    public static byte[] toBytesBigEndian(long v, int v1) {
    }
}

