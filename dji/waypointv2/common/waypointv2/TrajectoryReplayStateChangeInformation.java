package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class TrajectoryReplayStateChangeInformation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public TrajectoryReplayState cur_state;
        public ByteString data;
        public TrajectoryReplayEvent event;
        public TrajectoryReplayState pre_state;

        public Builder Wwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayState trajectoryReplayState0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayEvent trajectoryReplayEvent0) {
            this.event = trajectoryReplayEvent0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayState trajectoryReplayState0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public TrajectoryReplayStateChangeInformation egV() {
        }
    }

    static final class ProtoAdapter_TrajectoryReplayStateChangeInformation extends ProtoAdapter {
        public TrajectoryReplayStateChangeInformation O000(ProtoReader protoReader0) throws IOException {
        }

        public TrajectoryReplayStateChangeInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayStateChangeInformation trajectoryReplayStateChangeInformation0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryReplayStateChangeInformation trajectoryReplayStateChangeInformation0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, TrajectoryReplayStateChangeInformation trajectoryReplayStateChangeInformation0) throws IOException {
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
    public static final TrajectoryReplayState DEFAULT_CUR_STATE;
    public static final ByteString DEFAULT_DATA;
    public static final TrajectoryReplayEvent DEFAULT_EVENT;
    public static final TrajectoryReplayState DEFAULT_PRE_STATE;
    public final TrajectoryReplayState cur_state;
    public final ByteString data;
    public final TrajectoryReplayEvent event;
    public final TrajectoryReplayState pre_state;
    private static final long serialVersionUID;

    static {
    }

    public TrajectoryReplayStateChangeInformation(TrajectoryReplayState trajectoryReplayState0, TrajectoryReplayState trajectoryReplayState1, TrajectoryReplayEvent trajectoryReplayEvent0, ByteString byteString0) {
    }

    public TrajectoryReplayStateChangeInformation(TrajectoryReplayState trajectoryReplayState0, TrajectoryReplayState trajectoryReplayState1, TrajectoryReplayEvent trajectoryReplayEvent0, ByteString byteString0, ByteString byteString1) {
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
            int v3 = this.pre_state == null ? 0 : this.pre_state.hashCode();
            int v4 = this.cur_state == null ? 0 : this.cur_state.hashCode();
            int v5 = this.event == null ? 0 : this.event.hashCode();
            ByteString byteString0 = this.data;
            if(byteString0 != null) {
                v2 = byteString0.hashCode();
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

