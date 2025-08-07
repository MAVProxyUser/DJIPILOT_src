package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActionExecuteData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer action_id;
        public Integer error_code;
        public Boolean result;

        public Builder U(Integer integer0) {
        }

        public Builder V(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.egB();
        }

        public ActionExecuteData egB() {
        }

        public Builder ew(Boolean boolean0) {
        }
    }

    static final class ProtoAdapter_ActionExecuteData extends ProtoAdapter {
        public ActionExecuteData Illll(ProtoReader protoReader0) throws IOException {
        }

        public ActionExecuteData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionExecuteData actionExecuteData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionExecuteData actionExecuteData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActionExecuteData actionExecuteData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_ACTION_ID;
    public static final Integer DEFAULT_ERROR_CODE;
    public static final Boolean DEFAULT_RESULT;
    public final Integer action_id;
    public final Integer error_code;
    public final Boolean result;
    private static final long serialVersionUID;

    static {
    }

    public ActionExecuteData(Integer integer0, Boolean boolean0, Integer integer1) {
        this(integer0, boolean0, integer1, ByteString.EMPTY);
    }

    public ActionExecuteData(Integer integer0, Boolean boolean0, Integer integer1, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
        return this.newBuilder();
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

