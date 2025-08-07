package dji.waypointv2.common.waypointv1;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class V1ExecutionProgress extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public V1ExecuteState exec_state;
        public Boolean is_reach_point;
        public Integer target_waypoint_index;
        public Integer total_waypoint_count;

        public Builder A(Integer integer0) {
        }

        public Builder B(Integer integer0) {
            this.total_waypoint_count = integer0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1ExecuteState v1ExecuteState0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1ExecutionProgress egp() {
        }

        public Builder es(Boolean boolean0) {
        }
    }

    static final class ProtoAdapter_V1ExecutionProgress extends ProtoAdapter {
        public V1ExecutionProgress Illllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public V1ExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1ExecutionProgress v1ExecutionProgress0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1ExecutionProgress v1ExecutionProgress0) {
            int v = 0;
            int v1 = v1ExecutionProgress0.target_waypoint_index == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(1, v1ExecutionProgress0.target_waypoint_index);
            int v2 = v1ExecutionProgress0.total_waypoint_count == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(2, v1ExecutionProgress0.total_waypoint_count);
            int v3 = v1ExecutionProgress0.is_reach_point == null ? 0 : ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwww(3, v1ExecutionProgress0.is_reach_point);
            if(v1ExecutionProgress0.exec_state != null) {
                v = V1ExecuteState.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(4, v1ExecutionProgress0.exec_state);
            }
            return v1 + v2 + v3 + v + v1ExecutionProgress0.unknownFields().size();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1ExecutionProgress v1ExecutionProgress0) throws IOException {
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
    public static final V1ExecuteState DEFAULT_EXEC_STATE;
    public static final Boolean DEFAULT_IS_REACH_POINT;
    public static final Integer DEFAULT_TARGET_WAYPOINT_INDEX;
    public static final Integer DEFAULT_TOTAL_WAYPOINT_COUNT;
    public final V1ExecuteState exec_state;
    public final Boolean is_reach_point;
    private static final long serialVersionUID;
    public final Integer target_waypoint_index;
    public final Integer total_waypoint_count;

    static {
    }

    public V1ExecutionProgress(Integer integer0, Integer integer1, Boolean boolean0, V1ExecuteState v1ExecuteState0) {
    }

    public V1ExecutionProgress(Integer integer0, Integer integer1, Boolean boolean0, V1ExecuteState v1ExecuteState0, ByteString byteString0) {
        super(V1ExecutionProgress.ADAPTER, byteString0);
        this.target_waypoint_index = integer0;
        this.total_waypoint_count = integer1;
        this.is_reach_point = boolean0;
        this.exec_state = v1ExecuteState0;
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
            int v4 = this.total_waypoint_count == null ? 0 : this.total_waypoint_count.hashCode();
            int v5 = this.is_reach_point == null ? 0 : this.is_reach_point.hashCode();
            V1ExecuteState v1ExecuteState0 = this.exec_state;
            if(v1ExecuteState0 != null) {
                v2 = v1ExecuteState0.hashCode();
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

