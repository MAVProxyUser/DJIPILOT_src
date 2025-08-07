package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionTrajectoryTriggerParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer end_index;
        public Integer start_index;

        public Builder aF(Integer integer0) {
        }

        public Builder aG(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.ehi();
        }

        public WaypointActionTrajectoryTriggerParam ehi() {
        }
    }

    static final class ProtoAdapter_WaypointActionTrajectoryTriggerParam extends ProtoAdapter {
        public WaypointActionTrajectoryTriggerParam QQOOOOOOOO(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionTrajectoryTriggerParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionTrajectoryTriggerParam waypointActionTrajectoryTriggerParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionTrajectoryTriggerParam waypointActionTrajectoryTriggerParam0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionTrajectoryTriggerParam waypointActionTrajectoryTriggerParam0) throws IOException {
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
    public static final Integer DEFAULT_END_INDEX;
    public static final Integer DEFAULT_START_INDEX;
    public final Integer end_index;
    private static final long serialVersionUID;
    public final Integer start_index;

    static {
    }

    public WaypointActionTrajectoryTriggerParam(Integer integer0, Integer integer1) {
    }

    public WaypointActionTrajectoryTriggerParam(Integer integer0, Integer integer1, ByteString byteString0) {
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

