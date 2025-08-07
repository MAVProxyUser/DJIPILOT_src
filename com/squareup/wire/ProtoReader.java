package com.squareup.wire;

import java.io.IOException;
import java.net.ProtocolException;
import okio.BufferedSource;
import okio.ByteString;

public final class ProtoReader {
    private static final int iAC;
    private static final int iAD;
    static final int iAE;
    private static final int iAF;
    private static final int iAG;
    private static final int iAH;
    private static final int iAI;
    private static final int iAJ;
    private static final int iAK;
    private static final int iAL;
    private static final int iAM;
    private long iAN;
    private FieldEncoding iAO;
    private long limit;
    private long pos;
    private int recursionDepth;
    private final BufferedSource source;
    private int state;
    private int tag;

    public ProtoReader(BufferedSource bufferedSource0) {
    }

    private void CY(int v) throws IOException {
    }

    private void CZ(int v) throws IOException {
    }

    public void Mmmmm(long v) throws IOException {
    }

    public long cFp() throws IOException {
    }

    public FieldEncoding cFq() {
    }

    public ByteString cFr() throws IOException {
    }

    private int cFs() throws IOException {
        ++this.pos;
        int v = this.source.readByte();
        if(v >= 0) {
            return v;
        }
        ++this.pos;
        int v1 = this.source.readByte();
        if(v1 >= 0) {
            return v & 0x7F | v1 << 7;
        }
        int v2 = v & 0x7F | (v1 & 0x7F) << 7;
        ++this.pos;
        int v3 = this.source.readByte();
        if(v3 >= 0) {
            return v2 | v3 << 14;
        }
        v2 |= (v3 & 0x7F) << 14;
        ++this.pos;
        int v4 = this.source.readByte();
        if(v4 >= 0) {
            return v2 | v4 << 21;
        }
        ++this.pos;
        int v5 = this.source.readByte();
        int v6 = v2 | (v4 & 0x7F) << 21 | v5 << 28;
        if(v5 < 0) {
            for(int v7 = 0; v7 < 5; ++v7) {
                ++this.pos;
                if(this.source.readByte() >= 0) {
                    return v6;
                }
            }
            throw new ProtocolException("Malformed VARINT");
        }
        return v6;
    }

    private long cFt() throws IOException {
    }

    public int nextTag() throws IOException {
    }

    public int readFixed32() throws IOException {
    }

    public long readFixed64() throws IOException {
    }

    public String readString() throws IOException {
    }

    public int readVarint32() throws IOException {
    }

    public long readVarint64() throws IOException {
        switch(this.state) {
            case 0: 
            case 2: {
                break;
            }
            default: {
                throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.state);
            }
        }
        long v = 0L;
        for(int v1 = 0; v1 < 0x40; v1 += 7) {
            ++this.pos;
            int v2 = this.source.readByte();
            v |= ((long)(v2 & 0x7F)) << v1;
            if((v2 & 0x80) == 0) {
                this.CZ(0);
                return v;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public void sc() throws IOException {
    }
}

