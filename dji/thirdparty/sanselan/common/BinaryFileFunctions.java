package dji.thirdparty.sanselan.common;

import dji.thirdparty.sanselan.ImageReadException;
import dji.thirdparty.sanselan.ImageWriteException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;

public class BinaryFileFunctions implements BinaryConstants {
    protected boolean debug;

    public static final int CharsToQuad(char c, char c1, char c2, char c3) {
        return (c & 0xFF) << 24 | (c1 & 0xFF) << 16 | (c2 & 0xFF) << 8 | c3 & 0xFF;
    }

    public final boolean compareByteArrays(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    public final boolean compareByteArrays(byte[] arr_b, byte[] arr_b1) {
    }

    public static final boolean compareBytes(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    public static final boolean compareBytes(byte[] arr_b, byte[] arr_b1) {
        return arr_b.length == arr_b1.length ? BinaryFileFunctions.compareBytes(arr_b, 0, arr_b1, 0, arr_b.length) : false;
    }

    protected final double convertByteArrayToDouble(String s, byte[] arr_b, int v) {
    }

    protected final double convertByteArrayToDouble(String s, byte[] arr_b, int v, int v1) {
        int v2 = arr_b[v];
        int v3 = arr_b[v + 1];
        int v4 = arr_b[v + 2];
        int v5 = arr_b[v + 3];
        int v6 = arr_b[v + 4];
        int v7 = arr_b[v + 5];
        int v8 = arr_b[v + 6];
        int v9 = arr_b[v + 7];
        return v1 == 77 ? Double.longBitsToDouble((v2 & 0xFF) << 56 | (v3 & 0xFF) << 0x30 | (v4 & 0xFF) << 40 | (v5 & 0xFF) << 0x20 | (v6 & 0xFF) << 24 | (v7 & 0xFF) << 16 | (v8 & 0xFF) << 8 | v9 & 0xFF) : Double.longBitsToDouble(v2 & 0xFF | ((v9 & 0xFF) << 56 | (v8 & 0xFF) << 0x30 | (v7 & 0xFF) << 40 | (v6 & 0xFF) << 0x20 | (v5 & 0xFF) << 24 | (v4 & 0xFF) << 16 | (v3 & 0xFF) << 8));
    }

    protected final double[] convertByteArrayToDoubleArray(String s, byte[] arr_b, int v, int v1, int v2) {
    }

    protected final float convertByteArrayToFloat(String s, byte[] arr_b, int v) {
    }

    protected final float convertByteArrayToFloat(String s, byte[] arr_b, int v, int v1) {
    }

    protected final float[] convertByteArrayToFloatArray(String s, byte[] arr_b, int v, int v1, int v2) {
    }

    protected final int convertByteArrayToInt(String s, byte[] arr_b, int v) {
        return this.convertByteArrayToInt(s, arr_b, 0, v);
    }

    protected final int convertByteArrayToInt(String s, byte[] arr_b, int v, int v1) {
        int v2 = arr_b[v];
        int v3 = arr_b[v + 1];
        int v4 = arr_b[v + 2];
        int v5 = arr_b[v + 3];
        int v6 = v1 == 77 ? v5 & 0xFF | ((v2 & 0xFF) << 24 | (v3 & 0xFF) << 16 | (v4 & 0xFF) << 8) : (v5 & 0xFF) << 24 | (v4 & 0xFF) << 16 | (v3 & 0xFF) << 8 | v2 & 0xFF;
        if(this.debug) {
            this.debugNumber(s, v6, 4);
        }
        return v6;
    }

    protected final int[] convertByteArrayToIntArray(String s, byte[] arr_b, int v, int v1, int v2) {
        int v3 = v1 * 4 + v;
        if(arr_b.length < v3) {
            System.out.println(s + ": expected length: " + v3 + ", actual length: " + arr_b.length);
            return null;
        }
        int[] arr_v = new int[v1];
        for(int v4 = 0; v4 < v1; ++v4) {
            arr_v[v4] = this.convertByteArrayToInt(s, arr_b, v4 * 4 + v, v2);
        }
        return arr_v;
    }

    protected final RationalNumber convertByteArrayToRational(String s, byte[] arr_b, int v) {
        return this.convertByteArrayToRational(s, arr_b, 0, v);
    }

    protected final RationalNumber convertByteArrayToRational(String s, byte[] arr_b, int v, int v1) {
    }

    protected final RationalNumber[] convertByteArrayToRationalArray(String s, byte[] arr_b, int v, int v1, int v2) {
        int v3 = v1 * 8 + v;
        if(arr_b.length < v3) {
            System.out.println(s + ": expected length: " + v3 + ", actual length: " + arr_b.length);
            return null;
        }
        RationalNumber[] arr_rationalNumber = new RationalNumber[v1];
        for(int v4 = 0; v4 < v1; ++v4) {
            arr_rationalNumber[v4] = this.convertByteArrayToRational(s, arr_b, v4 * 8 + v, v2);
        }
        return arr_rationalNumber;
    }

    protected final int convertByteArrayToShort(String s, int v, byte[] arr_b, int v1) throws ImageReadException {
    }

    protected final int convertByteArrayToShort(String s, byte[] arr_b, int v) throws ImageReadException {
    }

    protected final int[] convertByteArrayToShortArray(String s, byte[] arr_b, int v, int v1, int v2) throws ImageReadException {
    }

    protected final byte[] convertDoubleArrayToByteArray(double[] arr_f, int v) {
    }

    protected final byte[] convertDoubleToByteArray(double f, int v) {
    }

    protected final byte[] convertFloatArrayToByteArray(float[] arr_f, int v) {
    }

    protected final byte[] convertFloatToByteArray(float f, int v) {
    }

    protected final byte[] convertIntArrayToByteArray(int[] arr_v, int v) {
    }

    protected final byte[] convertIntArrayToRationalArray(int[] arr_v, int[] arr_v1, int v) throws ImageWriteException {
    }

    protected final byte[] convertRationalArrayToByteArray(RationalNumber[] arr_rationalNumber, int v) throws ImageWriteException {
    }

    protected final byte[] convertRationalToByteArray(RationalNumber rationalNumber0, int v) throws ImageWriteException {
    }

    protected final byte[] convertShortArrayToByteArray(int[] arr_v, int v) {
    }

    protected final byte[] convertShortToByteArray(int v, int v1) {
    }

    public final void copyStreamToStream(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    public final void debugByteArray(String s, byte[] arr_b) {
        System.out.println(s + ": " + arr_b.length);
        for(int v = 0; v < arr_b.length && v < 50; ++v) {
            this.debugNumber("\t (" + v + ")", arr_b[v] & 0xFF);
        }
    }

    public final void debugNumber(PrintWriter printWriter0, String s, int v) {
    }

    public final void debugNumber(PrintWriter printWriter0, String s, int v, int v1) {
        printWriter0.print(s + ": " + v + " (");
        int v3 = v;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(v2 > 0) {
                printWriter0.print(",");
            }
            printWriter0.print(((char)(v3 & 0xFF)) + " [" + (v3 & 0xFF) + "]");
            v3 >>= 8;
        }
        printWriter0.println(") [0x" + Integer.toHexString(v) + ", " + Integer.toBinaryString(v) + "]");
        printWriter0.flush();
    }

    public final void debugNumber(String s, int v) {
    }

    public final void debugNumber(String s, int v, int v1) {
        PrintWriter printWriter0 = new PrintWriter(System.out);
        this.debugNumber(printWriter0, s, v, v1);
        printWriter0.flush();
    }

    protected final void debugNumberArray(String s, int[] arr_v, int v) {
    }

    public final int findNull(byte[] arr_b) {
    }

    public final int findNull(byte[] arr_b, int v) {
    }

    protected final byte[] getByteArrayTail(String s, byte[] arr_b, int v) throws ImageReadException {
    }

    protected final byte[] getBytearrayHead(String s, byte[] arr_b, int v) throws ImageReadException {
    }

    public final boolean getDebug() {
    }

    protected final byte[] getRAFBytes(RandomAccessFile randomAccessFile0, long v, int v1, String s) throws IOException {
    }

    public final byte[] getStreamBytes(InputStream inputStream0) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        this.copyStreamToStream(inputStream0, byteArrayOutputStream0);
        return byteArrayOutputStream0.toByteArray();
    }

    public static final byte[] head(byte[] arr_b, int v) {
    }

    protected static final byte[] int2ToByteArray(int v, int v1) {
    }

    protected final void printByteBits(String s, byte b) {
    }

    protected final void printCharQuad(PrintWriter printWriter0, String s, int v) {
    }

    protected final void printCharQuad(String s, int v) {
    }

    protected final int read2Bytes(String s, InputStream inputStream0, String s1, int v) throws ImageReadException, IOException {
    }

    protected final int read3Bytes(String s, InputStream inputStream0, String s1, int v) throws ImageReadException, IOException {
    }

    protected final int read4Bytes(String s, InputStream inputStream0, String s1, int v) throws ImageReadException, IOException {
    }

    public final void readAndVerifyBytes(InputStream inputStream0, byte[] arr_b, String s) throws ImageReadException, IOException {
    }

    protected final void readAndVerifyBytes(String s, InputStream inputStream0, byte[] arr_b, String s1) throws ImageReadException, IOException {
    }

    public final byte readByte(String s, InputStream inputStream0, String s1) throws ImageReadException, IOException {
    }

    public final byte[] readByteArray(String s, int v, InputStream inputStream0) throws IOException {
        return this.readByteArray(s, v, inputStream0, s + " could not be read.");
    }

    public final byte[] readByteArray(String s, int v, InputStream inputStream0, String s1) throws IOException {
    }

    public final byte[] readBytearray(String s, byte[] arr_b, int v, int v1) throws ImageReadException {
    }

    public final byte[] readBytes(InputStream inputStream0, int v) throws ImageReadException, IOException {
    }

    protected final void readRandomBytes(InputStream inputStream0) throws ImageReadException, IOException {
    }

    protected final void scanForByte(InputStream inputStream0, byte b) throws IOException {
    }

    public final void setDebug(boolean z) {
    }

    protected void skipBytes(InputStream inputStream0, int v) throws IOException {
    }

    public final void skipBytes(InputStream inputStream0, int v, String s) throws IOException {
    }

    public static final byte[] slice(byte[] arr_b, int v, int v1) {
    }

    public final boolean startsWith(byte[] arr_b, byte[] arr_b1) {
    }

    public static final byte[] tail(byte[] arr_b, int v) {
        if(v > arr_b.length) {
            v = arr_b.length;
        }
        return BinaryFileFunctions.slice(arr_b, arr_b.length - v, v);
    }

    protected final void writeIntInToByteArray(int v, byte[] arr_b, int v1, int v2) {
    }
}

