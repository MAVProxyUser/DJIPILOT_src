package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;

final class Hpack {
    static final class Reader {
        Header[] dynamicTable;
        int dynamicTableByteCount;
        int headerCount;
        private final List headerList;
        private final int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        int nextHeaderIndex;
        private final BufferedSource source;

        Reader(int v, int v1, Source source0) {
        }

        Reader(int v, Source source0) {
        }

        private void adjustDynamicTableByteCount() {
        }

        private void clearDynamicTable() {
        }

        private int dynamicTableIndex(int v) {
        }

        private int evictToRecoverBytes(int v) {
        }

        public List getAndResetHeaderList() {
        }

        private ByteString getName(int v) throws IOException {
        }

        private void insertIntoDynamicTable(int v, Header header0) {
        }

        private boolean isStaticHeader(int v) {
        }

        int maxDynamicTableByteCount() {
        }

        private int readByte() throws IOException {
        }

        ByteString readByteString() throws IOException {
            int v = this.readByte();
            int v1 = this.readInt(v, 0x7F);
            return (v & 0x80) == 0x80 ? ByteString.of(Huffman.get().decode(this.source.readByteArray(((long)v1)))) : this.source.readByteString(((long)v1));
        }

        void readHeaders() throws IOException {
            while(!this.source.exhausted()) {
                int v = this.source.readByte() & 0xFF;
                if(v != 0x80) {
                    if((v & 0x80) == 0x80) {
                        this.readIndexedHeader(this.readInt(v, 0x7F) - 1);
                        continue;
                    }
                    if(v == 0x40) {
                        this.readLiteralHeaderWithIncrementalIndexingNewName();
                        continue;
                    }
                    if((v & 0x40) == 0x40) {
                        this.readLiteralHeaderWithIncrementalIndexingIndexedName(this.readInt(v, 0x3F) - 1);
                        continue;
                    }
                    if((v & 0x20) == 0x20) {
                        this.maxDynamicTableByteCount = this.readInt(v, 0x1F);
                        if(this.maxDynamicTableByteCount >= 0 && this.maxDynamicTableByteCount <= this.headerTableSizeSetting) {
                            this.adjustDynamicTableByteCount();
                            continue;
                        }
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                    }
                    switch(v) {
                        case 0: 
                        case 16: {
                            this.readLiteralHeaderWithoutIndexingNewName();
                            continue;
                        }
                    }
                    this.readLiteralHeaderWithoutIndexingIndexedName(this.readInt(v, 15) - 1);
                    continue;
                }
                throw new IOException("index == 0");
            }
        }

        private void readIndexedHeader(int v) throws IOException {
        }

        int readInt(int v, int v1) throws IOException {
        }

        private void readLiteralHeaderWithIncrementalIndexingIndexedName(int v) throws IOException {
            this.insertIntoDynamicTable(-1, new Header(this.getName(v), this.readByteString()));
        }

        private void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
        }

        private void readLiteralHeaderWithoutIndexingIndexedName(int v) throws IOException {
        }

        private void readLiteralHeaderWithoutIndexingNewName() throws IOException {
        }
    }

    static final class Writer {
        private static final int SETTINGS_HEADER_TABLE_SIZE;
        private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT;
        Header[] dynamicTable;
        int dynamicTableByteCount;
        private boolean emitDynamicTableSizeUpdate;
        int headerCount;
        int headerTableSizeSetting;
        int maxDynamicTableByteCount;
        int nextHeaderIndex;
        private final Buffer out;
        private int smallestHeaderTableSizeSetting;
        private final boolean useCompression;

        Writer(int v, boolean z, Buffer buffer0) {
        }

        Writer(Buffer buffer0) {
        }

        private void adjustDynamicTableByteCount() {
        }

        private void clearDynamicTable() {
        }

        private int evictToRecoverBytes(int v) {
        }

        private void insertIntoDynamicTable(Header header0) {
        }

        void setHeaderTableSizeSetting(int v) {
        }

        void writeByteString(ByteString byteString0) throws IOException {
        }

        void writeHeaders(List list0) throws IOException {
        }

        void writeInt(int v, int v1, int v2) {
        }
    }

    static final Map NAME_TO_FIRST_INDEX;
    private static final int PREFIX_4_BITS;
    private static final int PREFIX_5_BITS;
    private static final int PREFIX_6_BITS;
    private static final int PREFIX_7_BITS;
    static final Header[] STATIC_HEADER_TABLE;

    static {
    }

    static ByteString checkLowercase(ByteString byteString0) throws IOException {
        int v = byteString0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = byteString0.getByte(v1);
            if(v2 >= 65 && v2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString0.utf8());
            }
        }
        return byteString0;
    }

    private static Map nameToFirstIndex() {
    }
}

