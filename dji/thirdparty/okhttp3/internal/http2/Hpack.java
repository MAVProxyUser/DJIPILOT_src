package dji.thirdparty.okhttp3.internal.http2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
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
            this.headerList = new ArrayList();
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
            this.headerTableSizeSetting = v;
            this.maxDynamicTableByteCount = v1;
            this.source = Okio.buffer(source0);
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
            int v1 = 0;
            if(v > 0) {
                for(int v2 = this.dynamicTable.length - 1; v2 >= this.nextHeaderIndex && v > 0; --v2) {
                    v -= this.dynamicTable[v2].hpackSize;
                    this.dynamicTableByteCount -= this.dynamicTable[v2].hpackSize;
                    --this.headerCount;
                    ++v1;
                }
                System.arraycopy(this.dynamicTable, this.nextHeaderIndex + 1, this.dynamicTable, this.nextHeaderIndex + 1 + v1, this.headerCount);
                this.nextHeaderIndex += v1;
            }
            return v1;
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
            int v = this.maxDynamicTableByteCount;
            int v1 = this.dynamicTableByteCount;
            if(v < v1) {
                if(v == 0) {
                    this.clearDynamicTable();
                    return;
                }
                this.evictToRecoverBytes(v1 - v);
            }
        }

        private void clearDynamicTable() {
            Arrays.fill(this.dynamicTable, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private int evictToRecoverBytes(int v) {
            int v1 = 0;
            if(v > 0) {
                for(int v2 = this.dynamicTable.length - 1; v2 >= this.nextHeaderIndex && v > 0; --v2) {
                    v -= this.dynamicTable[v2].hpackSize;
                    this.dynamicTableByteCount -= this.dynamicTable[v2].hpackSize;
                    --this.headerCount;
                    ++v1;
                }
                System.arraycopy(this.dynamicTable, this.nextHeaderIndex + 1, this.dynamicTable, this.nextHeaderIndex + 1 + v1, this.headerCount);
                Arrays.fill(this.dynamicTable, this.nextHeaderIndex + 1, this.nextHeaderIndex + 1 + v1, null);
                this.nextHeaderIndex += v1;
            }
            return v1;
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
        Hpack.STATIC_HEADER_TABLE = new Header[]{new Header(Header.TARGET_AUTHORITY, ""), new Header(Header.TARGET_METHOD, "GET"), new Header(Header.TARGET_METHOD, "POST"), new Header(Header.TARGET_PATH, "/"), new Header(Header.TARGET_PATH, "/index.html"), new Header(Header.TARGET_SCHEME, "http"), new Header(Header.TARGET_SCHEME, "https"), new Header(Header.RESPONSE_STATUS, "200"), new Header(Header.RESPONSE_STATUS, "204"), new Header(Header.RESPONSE_STATUS, "206"), new Header(Header.RESPONSE_STATUS, "304"), new Header(Header.RESPONSE_STATUS, "400"), new Header(Header.RESPONSE_STATUS, "404"), new Header(Header.RESPONSE_STATUS, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        Hpack.NAME_TO_FIRST_INDEX = Hpack.nameToFirstIndex();
    }

    static ByteString checkLowercase(ByteString byteString0) throws IOException {
    }

    private static Map nameToFirstIndex() {
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(Hpack.STATIC_HEADER_TABLE.length);
        for(int v = 0; true; ++v) {
            Header[] arr_header = Hpack.STATIC_HEADER_TABLE;
            if(v >= arr_header.length) {
                break;
            }
            if(!linkedHashMap0.containsKey(arr_header[v].name)) {
                linkedHashMap0.put(Hpack.STATIC_HEADER_TABLE[v].name, Integer.valueOf(v));
            }
        }
        return Collections.unmodifiableMap(linkedHashMap0);
    }
}

