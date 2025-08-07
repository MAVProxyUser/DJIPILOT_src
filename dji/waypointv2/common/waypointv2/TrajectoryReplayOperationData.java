package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class TrajectoryReplayOperationData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer error_code;
        public WaypointItem new_waypoint;
        public Integer newest_action_count;
        public Integer newest_waypoint_count;
        public List waypoint_list;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointItem waypointItem0) {
        }

        public Builder ap(Integer integer0) {
            this.newest_waypoint_count = integer0;
            return this;
        }

        public Builder aq(Integer integer0) {
        }

        public Builder ar(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public TrajectoryReplayOperationData egU() {
        }

        public Builder gx(List list0) {
        }
    }

    static final class ProtoAdapter_TrajectoryReplayOperationData extends ProtoAdapter {
        public TrajectoryReplayOperationData O0000(ProtoReader protoReader0) throws IOException {
        }

        public TrajectoryReplayOperationData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData trajectoryReplayOperationData0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayOperationData trajectoryReplayOperationData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, TrajectoryReplayOperationData trajectoryReplayOperationData0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((TrajectoryReplayOperationData)object0));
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
    public static final Integer DEFAULT_NEWEST_ACTION_COUNT;
    public static final Integer DEFAULT_NEWEST_WAYPOINT_COUNT;
    public final Integer error_code;
    public final WaypointItem new_waypoint;
    public final Integer newest_action_count;
    public final Integer newest_waypoint_count;
    private static final long serialVersionUID;
    public final List waypoint_list;

    static {
        TrajectoryReplayOperationData.ADAPTER = new ProtoAdapter_TrajectoryReplayOperationData();
        Integer integer0 = (int)0;
        TrajectoryReplayOperationData.DEFAULT_NEWEST_WAYPOINT_COUNT = integer0;
        TrajectoryReplayOperationData.DEFAULT_NEWEST_ACTION_COUNT = integer0;
        TrajectoryReplayOperationData.DEFAULT_ERROR_CODE = integer0;
    }

    public TrajectoryReplayOperationData(Integer integer0, Integer integer1, Integer integer2, WaypointItem waypointItem0, List list0) {
        this(integer0, integer1, integer2, waypointItem0, list0, ByteString.EMPTY);
    }

    public TrajectoryReplayOperationData(Integer integer0, Integer integer1, Integer integer2, WaypointItem waypointItem0, List list0, ByteString byteString0) {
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
        Builder trajectoryReplayOperationData$Builder0 = new Builder();
        trajectoryReplayOperationData$Builder0.newest_waypoint_count = this.newest_waypoint_count;
        trajectoryReplayOperationData$Builder0.newest_action_count = this.newest_action_count;
        trajectoryReplayOperationData$Builder0.error_code = this.error_code;
        trajectoryReplayOperationData$Builder0.new_waypoint = this.new_waypoint;
        trajectoryReplayOperationData$Builder0.waypoint_list = Internal.Wwwwwwwwwwwwwwwwwwwwwwwwww("waypoint_list", this.waypoint_list);
        trajectoryReplayOperationData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return trajectoryReplayOperationData$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

