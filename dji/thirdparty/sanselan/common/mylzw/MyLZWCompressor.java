package dji.thirdparty.sanselan.common.mylzw;

import java.io.IOException;
import java.util.Map;

public class MyLZWCompressor {
    static final class ByteArray {
        private final byte[] bytes;
        private final int hash;
        private final int length;
        private final int start;

        public ByteArray(byte[] arr_b) {
        }

        public ByteArray(byte[] arr_b, int v, int v1) {
        }

        @Override
        public final boolean equals(Object object0) {
        }

        @Override
        public final int hashCode() {
        }
    }

    public interface Listener {
        void clearCode(int arg1);

        void dataCode(int arg1);

        void eoiCode(int arg1);

        void init(int arg1, int arg2);
    }

    private final int byteOrder;
    private final int clearCode;
    private int codeSize;
    private int codes;
    private final boolean earlyLimit;
    private final int eoiCode;
    private final int initialCodeSize;
    private final Listener listener;
    private final Map map;

    public MyLZWCompressor(int v, int v1, boolean z) {
    }

    public MyLZWCompressor(int v, int v1, boolean z, Listener myLZWCompressor$Listener0) {
    }

    private final void InitializeStringTable() {
    }

    private final boolean addTableEntry(MyBitOutputStream myBitOutputStream0, Object object0) throws IOException {
        boolean z;
        if(this.codes != (this.earlyLimit ? (1 << this.codeSize) - 1 : 1 << this.codeSize)) {
            z = false;
        }
        else if(this.codeSize < 12) {
            this.incrementCodeSize();
            z = false;
        }
        else {
            this.writeClearCode(myBitOutputStream0);
            this.clearTable();
            z = true;
        }
        if(!z) {
            this.map.put(object0, new Integer(this.codes));
            ++this.codes;
        }
        return z;
    }

    private final boolean addTableEntry(MyBitOutputStream myBitOutputStream0, byte[] arr_b, int v, int v1) throws IOException {
    }

    private final Object arrayToKey(byte b) {
    }

    private final Object arrayToKey(byte[] arr_b, int v, int v1) {
        return new ByteArray(arr_b, v, v1);
    }

    private final void clearTable() {
    }

    private final int codeFromString(byte[] arr_b, int v, int v1) throws IOException {
    }

    public byte[] compress(byte[] arr_b) throws IOException {
    }

    private final void incrementCodeSize() {
    }

    private final boolean isInTable(byte[] arr_b, int v, int v1) {
    }

    private final void writeClearCode(MyBitOutputStream myBitOutputStream0) throws IOException {
        Listener myLZWCompressor$Listener0 = this.listener;
        if(myLZWCompressor$Listener0 != null) {
            myLZWCompressor$Listener0.dataCode(this.clearCode);
        }
        this.writeCode(myBitOutputStream0, this.clearCode);
    }

    private final void writeCode(MyBitOutputStream myBitOutputStream0, int v) throws IOException {
        myBitOutputStream0.writeBits(v, this.codeSize);
    }

    private final void writeDataCode(MyBitOutputStream myBitOutputStream0, int v) throws IOException {
    }

    private final void writeEoiCode(MyBitOutputStream myBitOutputStream0) throws IOException {
    }
}

