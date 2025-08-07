package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActionDownloadData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer downloaded_action_index;
        public Integer error_code;
        public Integer total_action_count;

        public Builder R(Integer integer0) {
        }

        public Builder S(Integer integer0) {
        }

        public Builder T(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.egA();
        }

        public ActionDownloadData egA() {
        }
    }

    static final class ProtoAdapter_ActionDownloadData extends ProtoAdapter {
        public ActionDownloadData Illlll(ProtoReader protoReader0) throws IOException {
        }

        public ActionDownloadData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionDownloadData actionDownloadData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionDownloadData actionDownloadData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActionDownloadData actionDownloadData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActionDownloadData)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_DOWNLOADED_ACTION_INDEX;
    public static final Integer DEFAULT_ERROR_CODE;
    public static final Integer DEFAULT_TOTAL_ACTION_COUNT;
    public final Integer downloaded_action_index;
    public final Integer error_code;
    private static final long serialVersionUID;
    public final Integer total_action_count;

    static {
    }

    public ActionDownloadData(Integer integer0, Integer integer1, Integer integer2) {
        this(integer0, integer1, integer2, ByteString.EMPTY);
    }

    public ActionDownloadData(Integer integer0, Integer integer1, Integer integer2, ByteString byteString0) {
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

