package dji.thirdparty.sanselan.common.mylzw;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public final class MyLZWDecompressor {
    public interface Listener {
        void code(int arg1);

        void init(int arg1, int arg2);
    }

    private static final int MAX_TABLE_SIZE;
    private final int byteOrder;
    private final int clearCode;
    private int codeSize;
    private int codes;
    private final int eoiCode;
    private final int initialCodeSize;
    private final Listener listener;
    private final byte[][] table;
    private boolean tiffLZWMode;
    private int written;

    public MyLZWDecompressor(int v, int v1) {
    }

    public MyLZWDecompressor(int v, int v1, Listener myLZWDecompressor$Listener0) {
    }

    private final void InitializeTable() {
    }

    private final void addStringToTable(byte[] arr_b) throws IOException {
    }

    private final byte[] appendBytes(byte[] arr_b, byte b) {
    }

    private final void checkCodeSize() {
        if(this.codes == (this.tiffLZWMode ? (1 << this.codeSize) - 1 : 1 << this.codeSize)) {
            this.incrementCodeSize();
        }
    }

    private final void clearTable() {
    }

    public byte[] decompress(InputStream inputStream0, int v) throws IOException {
    }

    private final byte firstChar(byte[] arr_b) {
    }

    private final int getNextCode(MyBitInputStream myBitInputStream0) throws IOException {
        int v = myBitInputStream0.readBits(this.codeSize);
        Listener myLZWDecompressor$Listener0 = this.listener;
        if(myLZWDecompressor$Listener0 != null) {
            myLZWDecompressor$Listener0.code(v);
        }
        return v;
    }

    private final void incrementCodeSize() {
    }

    private final boolean isInTable(int v) {
    }

    public void setTiffLZWMode() {
    }

    private final byte[] stringFromCode(int v) throws IOException {
        if(v < this.codes && v >= 0) {
            return this.table[v];
        }
        throw new IOException("Bad Code: " + v + " codes: " + this.codes + " code_size: " + this.codeSize + ", table: " + this.table.length);
    }

    private final void writeToResult(OutputStream outputStream0, byte[] arr_b) throws IOException {
    }
}

