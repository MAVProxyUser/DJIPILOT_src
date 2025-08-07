package dji.thirdparty.sanselan.common;

import dji.thirdparty.sanselan.ImageReadException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

public class BinaryInputStream extends InputStream implements BinaryConstants {
    private int byteOrder;
    protected boolean debug;
    private final InputStream is;

    public BinaryInputStream(InputStream inputStream0) {
    }

    public BinaryInputStream(InputStream inputStream0, int v) {
    }

    public BinaryInputStream(byte[] arr_b, int v) {
    }

    protected static final int CharsToQuad(char c, char c1, char c2, char c3) {
        return (c & 0xFF) << 24 | (c1 & 0xFF) << 16 | (c2 & 0xFF) << 8 | c3 & 0xFF;
    }

    public final boolean compareByteArrays(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    protected final int convertByteArrayToInt(String s, byte[] arr_b) {
    }

    protected final int convertByteArrayToInt(String s, byte[] arr_b, int v) {
    }

    protected final int convertByteArrayToInt(String s, byte[] arr_b, int v, int v1, int v2) {
        int v3 = arr_b[v];
        int v4 = arr_b[v + 1];
        int v5 = arr_b[v + 2];
        int v6 = v1 == 4 ? arr_b[v + 3] : 0;
        int v7 = v2 == 77 ? ((v3 & 0xFF) << 24) + ((v4 & 0xFF) << 16) + ((v5 & 0xFF) << 8) + (v6 & 0xFF) : (v3 & 0xFF) + (((v6 & 0xFF) << 24) + ((v5 & 0xFF) << 16) + ((v4 & 0xFF) << 8));
        if(this.debug) {
            this.debugNumber(s, v7, 4);
        }
        return v7;
    }

    protected final int[] convertByteArrayToIntArray(String s, byte[] arr_b, int v, int v1, int v2) {
    }

    protected final RationalNumber convertByteArrayToRational(String s, byte[] arr_b, int v) {
    }

    protected final RationalNumber convertByteArrayToRational(String s, byte[] arr_b, int v, int v1) {
    }

    protected final RationalNumber[] convertByteArrayToRationalArray(String s, byte[] arr_b, int v, int v1, int v2) {
    }

    public final int convertByteArrayToShort(String s, int v, byte[] arr_b) {
    }

    protected final int convertByteArrayToShort(String s, int v, byte[] arr_b, int v1) {
    }

    public final int convertByteArrayToShort(String s, byte[] arr_b) {
    }

    protected final int convertByteArrayToShort(String s, byte[] arr_b, int v) {
    }

    protected final int[] convertByteArrayToShortArray(String s, byte[] arr_b, int v, int v1, int v2) {
    }

    protected final void debugByteArray(String s, byte[] arr_b) {
        System.out.println(s + ": " + arr_b.length);
        for(int v = 0; v < arr_b.length && v < 50; ++v) {
            this.debugNumber(s + " (" + v + ")", ((int)arr_b[v]));
        }
    }

    public final void debugNumber(String s, int v) {
    }

    public final void debugNumber(String s, int v, int v1) {
        System.out.print(s + ": " + v + " (");
        int v3 = v;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(v2 > 0) {
                System.out.print(",");
            }
            System.out.print(((char)(v3 & 0xFF)) + " [" + (v3 & 0xFF) + "]");
            v3 >>= 8;
        }
        System.out.println(") [0x" + Integer.toHexString(v) + ", " + Integer.toBinaryString(v) + "]");
    }

    protected final void debugNumberArray(String s, int[] arr_v, int v) {
    }

    public final int findNull(byte[] arr_b) {
    }

    public final int findNull(byte[] arr_b, int v) {
    }

    protected int getByteOrder() {
    }

    protected final byte[] getBytearrayHead(String s, byte[] arr_b, int v) {
    }

    protected final byte[] getBytearrayTail(String s, byte[] arr_b, int v) {
    }

    public final boolean getDebug() {
        return this.debug;
    }

    protected final byte[] getRAFBytes(RandomAccessFile randomAccessFile0, long v, int v1, String s) throws IOException {
    }

    protected final void printByteBits(String s, byte b) {
    }

    protected final void printCharQuad(String s, int v) {
    }

    @Override
    public int read() throws IOException {
    }

    public final int read1ByteInteger(String s) throws ImageReadException, IOException {
    }

    public final int read2ByteInteger(String s) throws ImageReadException, IOException {
    }

    public final int read2Bytes(String s, String s1) throws ImageReadException, IOException {
    }

    protected final int read2Bytes(String s, String s1, int v) throws ImageReadException, IOException {
    }

    public final int read3Bytes(String s, String s1) throws ImageReadException, IOException {
        return this.read3Bytes(s, s1, this.byteOrder);
    }

    protected final int read3Bytes(String s, String s1, int v) throws ImageReadException, IOException {
    }

    public final int read4ByteInteger(String s) throws ImageReadException, IOException {
        int v = this.is.read();
        int v1 = this.is.read();
        int v2 = this.is.read();
        int v3 = this.is.read();
        if(v >= 0 && v1 >= 0 && v2 >= 0 && v3 >= 0) {
            return this.byteOrder == 77 ? ((v & 0xFF) << 24) + ((v1 & 0xFF) << 16) + ((v2 & 0xFF) << 8) + (v3 & 0xFF) : ((v3 & 0xFF) << 24) + ((v2 & 0xFF) << 16) + ((v1 & 0xFF) << 8) + (v & 0xFF);
        }
        throw new ImageReadException(s);
    }

    public final int read4Bytes(String s, String s1) throws ImageReadException, IOException {
    }

    protected final int read4Bytes(String s, String s1, int v) throws ImageReadException, IOException {
    }

    protected final void readAndVerifyBytes(String s, byte[] arr_b, String s1) throws ImageReadException, IOException {
    }

    public final void readAndVerifyBytes(byte[] arr_b, String s) throws ImageReadException, IOException {
        int v = 0;
        while(v < arr_b.length) {
            int v1 = this.is.read();
            int v2 = (byte)(v1 & 0xFF);
            if(v1 >= 0 && v2 == arr_b[v]) {
                ++v;
                continue;
            }
            System.out.println("i: " + v);
            this.debugByteArray("expected", arr_b);
            this.debugNumber("data[" + v + "]", v2);
            throw new ImageReadException(s);
        }
    }

    public final byte readByte(String s, String s1) throws IOException {
    }

    public final byte[] readByteArray(int v, String s) throws ImageReadException, IOException {
    }

    public final byte[] readByteArray(int v, String s, boolean z, boolean z1) throws ImageReadException, IOException {
        byte[] arr_b = new byte[v];
        int v1;
        for(v1 = 0; true; v1 += v2) {
            int v2 = this.read(arr_b, v1, v - v1);
            if(v2 <= 0) {
                break;
            }
        }
        if(v1 < v) {
            if(!z1) {
                if(z) {
                    System.out.println(s);
                }
                return null;
            }
            throw new ImageReadException(s);
        }
        return arr_b;
    }

    public final byte[] readByteArray(String s, int v, String s1) throws ImageReadException, IOException {
    }

    public final byte[] readBytearray(String s, byte[] arr_b, int v, int v1) {
    }

    protected final void readRandomBytes() throws ImageReadException, IOException {
    }

    protected final void scanForByte(byte b) throws IOException {
        int v1 = 0;
        for(int v = 0; v1 < 3; ++v) {
            int v2 = this.is.read();
            if(v2 < 0) {
                return;
            }
            if((v2 & 0xFF) == b) {
                System.out.println("\t" + v + ": match.");
                ++v1;
            }
        }
    }

    protected void setByteOrder(int v) {
    }

    protected void setByteOrder(int v, int v1) throws ImageReadException, IOException {
    }

    public final void setDebug(boolean z) {
    }

    protected void skipBytes(int v) throws IOException {
    }

    public final void skipBytes(int v, String s) throws IOException {
    }
}

