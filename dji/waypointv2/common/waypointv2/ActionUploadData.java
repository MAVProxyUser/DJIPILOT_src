package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActionUploadData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer error_code;
        public Integer total_action_count;
        public Integer uploaded_action_index;

        public Builder W(Integer integer0) {
        }

        public Builder X(Integer integer0) {
            this.total_action_count = integer0;
            return this;
        }

        public Builder Y(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActionUploadData egD() {
        }
    }

    static final class ProtoAdapter_ActionUploadData extends ProtoAdapter {
        public ActionUploadData Ill(ProtoReader protoReader0) throws IOException {
        }

        public ActionUploadData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionUploadData actionUploadData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionUploadData actionUploadData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActionUploadData actionUploadData0) throws IOException {
            if(actionUploadData0.uploaded_action_index != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, actionUploadData0.uploaded_action_index);
            }
            if(actionUploadData0.total_action_count != null) {
                ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, actionUploadData0.total_action_count);
            }
            if(actionUploadData0.error_code != null) {
                ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, actionUploadData0.error_code);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(actionUploadData0.unknownFields());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActionUploadData)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_ERROR_CODE;
    public static final Integer DEFAULT_TOTAL_ACTION_COUNT;
    public static final Integer DEFAULT_UPLOADED_ACTION_INDEX;
    public final Integer error_code;
    private static final long serialVersionUID;
    public final Integer total_action_count;
    public final Integer uploaded_action_index;

    static {
    }

    public ActionUploadData(Integer integer0, Integer integer1, Integer integer2) {
    }

    public ActionUploadData(Integer integer0, Integer integer1, Integer integer2, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

