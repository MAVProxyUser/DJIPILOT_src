package dji.thirdparty.sanselan.common;

import dji.thirdparty.sanselan.ImageReadException;
import java.io.IOException;
import java.io.InputStream;

public class BinaryFileParser extends BinaryFileFunctions {
    private int byteOrder;

    public BinaryFileParser() {
    }

    public BinaryFileParser(int v) {
    }

    public static boolean byteArrayHasPrefix(byte[] arr_b, byte[] arr_b1) {
        if(arr_b != null && arr_b.length >= arr_b1.length) {
            for(int v = 0; v < arr_b1.length; ++v) {
                if(arr_b[v] != arr_b1[v]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    protected final int convertByteArrayToInt(String s, int v, byte[] arr_b) {
        return this.convertByteArrayToInt(s, arr_b, v, this.byteOrder);
    }

    protected final int convertByteArrayToInt(String s, byte[] arr_b) {
    }

    public final int convertByteArrayToShort(String s, int v, byte[] arr_b) throws ImageReadException {
    }

    public final int convertByteArrayToShort(String s, byte[] arr_b) throws ImageReadException {
        return this.convertByteArrayToShort(s, arr_b, this.byteOrder);
    }

    protected int getByteOrder() {
    }

    protected final byte[] int2ToByteArray(int v) {
    }

    public final int read2Bytes(String s, InputStream inputStream0, String s1) throws ImageReadException, IOException {
    }

    public final int read3Bytes(String s, InputStream inputStream0, String s1) throws ImageReadException, IOException {
        return this.read3Bytes(s, inputStream0, s1, this.byteOrder);
    }

    public final int read4Bytes(String s, InputStream inputStream0, String s1) throws ImageReadException, IOException {
    }

    protected void setByteOrder(int v) {
        this.byteOrder = v;
    }

    protected void setByteOrder(int v, int v1) throws ImageReadException, IOException {
    }
}

