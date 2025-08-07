package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointExecuteData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer error_code;
        public ExecuteState exec_state;
        public Boolean is_waypoint_reached;
        public Integer target_waypoint_index;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecuteState executeState0) {
        }

        public Builder aK(Integer integer0) {
        }

        public Builder aL(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Builder eG(Boolean boolean0) {
        }

        public WaypointExecuteData ehl() {
        }
    }

    static final class ProtoAdapter_WaypointExecuteData extends ProtoAdapter {
        ProtoAdapter_WaypointExecuteData() {
            super(FieldEncoding.LENGTH_DELIMITED, WaypointExecuteData.class);
        }

        public WaypointExecuteData QQOOOOO(ProtoReader protoReader0) throws IOException {
        }

        public WaypointExecuteData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointExecuteData waypointExecuteData0) {
            Builder waypointExecuteData$Builder0 = waypointExecuteData0.newBuilder();
            waypointExecuteData$Builder0.cFj();
            return waypointExecuteData$Builder0.ehl();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointExecuteData waypointExecuteData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointExecuteData waypointExecuteData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointExecuteData)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_ERROR_CODE;
    public static final ExecuteState DEFAULT_EXEC_STATE;
    public static final Boolean DEFAULT_IS_WAYPOINT_REACHED;
    public static final Integer DEFAULT_TARGET_WAYPOINT_INDEX;
    public final Integer error_code;
    public final ExecuteState exec_state;
    public final Boolean is_waypoint_reached;
    private static final long serialVersionUID;
    public final Integer target_waypoint_index;

    static {
    }

    public WaypointExecuteData(Integer integer0, Boolean boolean0, ExecuteState executeState0, Integer integer1) {
    }

    public WaypointExecuteData(Integer integer0, Boolean boolean0, ExecuteState executeState0, Integer integer1, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            int v1 = this.unknownFields().hashCode() * 37;
            int v2 = 0;
            int v3 = this.target_waypoint_index == null ? 0 : this.target_waypoint_index.hashCode();
            int v4 = this.is_waypoint_reached == null ? 0 : this.is_waypoint_reached.hashCode();
            int v5 = this.exec_state == null ? 0 : this.exec_state.hashCode();
            Integer integer0 = this.error_code;
            if(integer0 != null) {
                v2 = integer0.hashCode();
            }
            v = (((v1 + v3) * 37 + v4) * 37 + v5) * 37 + v2;
            this.hashCode = v;
        }
        return v;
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

