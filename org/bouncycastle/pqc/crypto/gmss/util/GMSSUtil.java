package org.bouncycastle.pqc.crypto.gmss.util;

public class GMSSUtil {
    public int bytesToIntLittleEndian(byte[] arr_b) {
    }

    public int bytesToIntLittleEndian(byte[] arr_b, int v) {
    }

    public byte[] concatenateArray(byte[][] arr2_b) {
    }

    public int getLog(int v) {
    }

    public byte[] intToBytesLittleEndian(int v) {
    }

    public void printArray(String s, byte[] arr_b) {
    }

    public void printArray(String s, byte[][] arr2_b) {
    }

    public boolean testPowerOfTwo(int v) {
        int v1;
        for(v1 = 1; v1 < v; v1 <<= 1) {
        }
        return v == v1;
    }
}

