package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointUploadData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer error_code;
        public Boolean is_waypoint_summary_uploaded;
        public Integer total_waypoint_count;
        public Integer uploaded_waypoint_index;

        public Builder aS(Integer integer0) {
        }

        public Builder aT(Integer integer0) {
        }

        public Builder aU(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Builder eL(Boolean boolean0) {
        }

        public WaypointUploadData ehp() {
        }
    }

    static final class ProtoAdapter_WaypointUploadData extends ProtoAdapter {
        public WaypointUploadData QQO(ProtoReader protoReader0) throws IOException {
        }

        public WaypointUploadData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointUploadData waypointUploadData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointUploadData waypointUploadData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointUploadData waypointUploadData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((WaypointUploadData)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_ERROR_CODE;
    public static final Boolean DEFAULT_IS_WAYPOINT_SUMMARY_UPLOADED;
    public static final Integer DEFAULT_TOTAL_WAYPOINT_COUNT;
    public static final Integer DEFAULT_UPLOADED_WAYPOINT_INDEX;
    public final Integer error_code;
    public final Boolean is_waypoint_summary_uploaded;
    private static final long serialVersionUID;
    public final Integer total_waypoint_count;
    public final Integer uploaded_waypoint_index;

    static {
    }

    public WaypointUploadData(Boolean boolean0, Integer integer0, Integer integer1, Integer integer2) {
    }

    public WaypointUploadData(Boolean boolean0, Integer integer0, Integer integer1, Integer integer2, ByteString byteString0) {
        super(WaypointUploadData.ADAPTER, byteString0);
        this.is_waypoint_summary_uploaded = boolean0;
        this.uploaded_waypoint_index = integer0;
        this.total_waypoint_count = integer1;
        this.error_code = integer2;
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

