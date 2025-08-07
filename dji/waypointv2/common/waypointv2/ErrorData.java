package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class ErrorData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer error_code;

        public Builder ao(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ErrorData egQ() {
            return new ErrorData(this.error_code, super.cFk());
        }
    }

    static final class ProtoAdapter_ErrorData extends ProtoAdapter {
        ProtoAdapter_ErrorData() {
            super(FieldEncoding.LENGTH_DELIMITED, ErrorData.class);
        }

        public ErrorData O00000000(ProtoReader protoReader0) throws IOException {
        }

        public ErrorData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ErrorData errorData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ErrorData errorData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ErrorData errorData0) throws IOException {
            if(errorData0.error_code != null) {
                ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, errorData0.error_code);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(errorData0.unknownFields());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ErrorData)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_ERROR_CODE;
    public final Integer error_code;
    private static final long serialVersionUID;

    static {
        ErrorData.ADAPTER = new ProtoAdapter_ErrorData();
        ErrorData.DEFAULT_ERROR_CODE = (int)0;
    }

    public ErrorData(Integer integer0) {
        this(integer0, ByteString.EMPTY);
    }

    public ErrorData(Integer integer0, ByteString byteString0) {
        super(ErrorData.ADAPTER, byteString0);
        this.error_code = integer0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof ErrorData) ? false : (this.unknownFields().equals(((ErrorData)object0).unknownFields())) && (Internal.equals(this.error_code, ((ErrorData)object0).error_code));
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
        Builder errorData$Builder0 = new Builder();
        errorData$Builder0.error_code = this.error_code;
        errorData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return errorData$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

