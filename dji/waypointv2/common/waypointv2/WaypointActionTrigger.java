package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionTrigger extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public WaypointActionAssociateTriggerParam associate_param;
        public WaypointActionReachPointsTriggerParam reach_point_param;
        public WaypointActionSimpleIntervalParam simple_interval_param;
        public WaypointActionSimpleReachPointParam simple_reach_point_param;
        public WaypointActionTrajectoryTriggerParam trajectory_param;
        public WaypointActionTriggerType trigger_type;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionAssociateTriggerParam waypointActionAssociateTriggerParam0) {
            this.associate_param = waypointActionAssociateTriggerParam0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionReachPointsTriggerParam waypointActionReachPointsTriggerParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionSimpleIntervalParam waypointActionSimpleIntervalParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionSimpleReachPointParam waypointActionSimpleReachPointParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionTrajectoryTriggerParam waypointActionTrajectoryTriggerParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionTriggerType waypointActionTriggerType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionTrigger ehj() {
        }
    }

    static final class ProtoAdapter_WaypointActionTrigger extends ProtoAdapter {
        public WaypointActionTrigger QQOOOOOOO(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionTrigger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionTrigger waypointActionTrigger0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionTrigger waypointActionTrigger0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionTrigger waypointActionTrigger0) throws IOException {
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
    public static final WaypointActionTriggerType DEFAULT_TRIGGER_TYPE;
    public final WaypointActionAssociateTriggerParam associate_param;
    public final WaypointActionReachPointsTriggerParam reach_point_param;
    private static final long serialVersionUID;
    public final WaypointActionSimpleIntervalParam simple_interval_param;
    public final WaypointActionSimpleReachPointParam simple_reach_point_param;
    public final WaypointActionTrajectoryTriggerParam trajectory_param;
    public final WaypointActionTriggerType trigger_type;

    static {
    }

    public WaypointActionTrigger(WaypointActionTriggerType waypointActionTriggerType0, WaypointActionReachPointsTriggerParam waypointActionReachPointsTriggerParam0, WaypointActionAssociateTriggerParam waypointActionAssociateTriggerParam0, WaypointActionTrajectoryTriggerParam waypointActionTrajectoryTriggerParam0, WaypointActionSimpleIntervalParam waypointActionSimpleIntervalParam0, WaypointActionSimpleReachPointParam waypointActionSimpleReachPointParam0) {
    }

    public WaypointActionTrigger(WaypointActionTriggerType waypointActionTriggerType0, WaypointActionReachPointsTriggerParam waypointActionReachPointsTriggerParam0, WaypointActionAssociateTriggerParam waypointActionAssociateTriggerParam0, WaypointActionTrajectoryTriggerParam waypointActionTrajectoryTriggerParam0, WaypointActionSimpleIntervalParam waypointActionSimpleIntervalParam0, WaypointActionSimpleReachPointParam waypointActionSimpleReachPointParam0, ByteString byteString0) {
        super(WaypointActionTrigger.ADAPTER, byteString0);
        this.trigger_type = waypointActionTriggerType0;
        this.reach_point_param = waypointActionReachPointsTriggerParam0;
        this.associate_param = waypointActionAssociateTriggerParam0;
        this.trajectory_param = waypointActionTrajectoryTriggerParam0;
        this.simple_interval_param = waypointActionSimpleIntervalParam0;
        this.simple_reach_point_param = waypointActionSimpleReachPointParam0;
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.trigger_type != null) {
            stringBuilder0.append(", trigger_type=");
            stringBuilder0.append(this.trigger_type);
        }
        if(this.reach_point_param != null) {
            stringBuilder0.append(", reach_point_param=");
            stringBuilder0.append(this.reach_point_param);
        }
        if(this.associate_param != null) {
            stringBuilder0.append(", associate_param=");
            stringBuilder0.append(this.associate_param);
        }
        if(this.trajectory_param != null) {
            stringBuilder0.append(", trajectory_param=");
            stringBuilder0.append(this.trajectory_param);
        }
        if(this.simple_interval_param != null) {
            stringBuilder0.append(", simple_interval_param=");
            stringBuilder0.append(this.simple_interval_param);
        }
        if(this.simple_reach_point_param != null) {
            stringBuilder0.append(", simple_reach_point_param=");
            stringBuilder0.append(this.simple_reach_point_param);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "WaypointActionTrigger{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

