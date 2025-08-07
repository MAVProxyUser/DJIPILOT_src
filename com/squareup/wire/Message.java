package com.squareup.wire;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.OutputStream;
import java.io.Serializable;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

public abstract class Message implements Serializable {
    public static abstract class Builder {
        Buffer iAb;
        ProtoWriter iAc;

        public final Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        public final Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, FieldEncoding fieldEncoding0, Object object0) {
        }

        public abstract Message bZf();

        public final Builder cFj() {
        }

        public final ByteString cFk() {
        }
    }

    transient int cachedSerializedSize;
    protected transient int hashCode;
    private final transient ByteString iAa;
    private final transient ProtoAdapter izO;
    private static final long serialVersionUID;

    protected Message(ProtoAdapter protoAdapter0, ByteString byteString0) {
    }

    public final ProtoAdapter adapter() {
    }

    public final void encode(OutputStream outputStream0) throws IOException {
    }

    public final void encode(BufferedSink bufferedSink0) throws IOException {
    }

    public final byte[] encode() {
    }

    public abstract Builder newBuilder();

    @Override
    public String toString() {
        return this.izO.toString(this);
    }

    public final ByteString unknownFields() {
    }

    public final Message withoutUnknownFields() {
    }

    protected final Object writeReplace() throws ObjectStreamException {
    }
}

