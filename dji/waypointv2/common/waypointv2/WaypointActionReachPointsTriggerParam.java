package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionReachPointsTriggerParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer auto_exit_count;
        public Integer end_index;
        public Integer interval_count;
        public Integer start_index;

        public Builder aA(Integer integer0) {
        }

        public Builder aB(Integer integer0) {
        }

        public Builder ay(Integer integer0) {
            this.start_index = integer0;
            return this;
        }

        public Builder az(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionReachPointsTriggerParam ehf() {
        }
    }

    static final class ProtoAdapter_WaypointActionReachPointsTriggerParam extends ProtoAdapter {
        ProtoAdapter_WaypointActionReachPointsTriggerParam() {
            super(FieldEncoding.LENGTH_DELIMITED, WaypointActionReachPointsTriggerParam.class);
        }

        public WaypointActionReachPointsTriggerParam OO00(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionReachPointsTriggerParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionReachPointsTriggerParam waypointActionReachPointsTriggerParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionReachPointsTriggerParam waypointActionReachPointsTriggerParam0) {
            int v = 0;
            int v1 = waypointActionReachPointsTriggerParam0.start_index == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(1, waypointActionReachPointsTriggerParam0.start_index);
            int v2 = waypointActionReachPointsTriggerParam0.end_index == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(2, waypointActionReachPointsTriggerParam0.end_index);
            int v3 = waypointActionReachPointsTriggerParam0.interval_count == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(3, waypointActionReachPointsTriggerParam0.interval_count);
            if(waypointActionReachPointsTriggerParam0.auto_exit_count != null) {
                v = ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(4, waypointActionReachPointsTriggerParam0.auto_exit_count);
            }
            return v1 + v2 + v3 + v + waypointActionReachPointsTriggerParam0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionReachPointsTriggerParam waypointActionReachPointsTriggerParam0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointActionReachPointsTriggerParam)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_AUTO_EXIT_COUNT;
    public static final Integer DEFAULT_END_INDEX;
    public static final Integer DEFAULT_INTERVAL_COUNT;
    public static final Integer DEFAULT_START_INDEX;
    public final Integer auto_exit_count;
    public final Integer end_index;
    public final Integer interval_count;
    private static final long serialVersionUID;
    public final Integer start_index;

    static {
        WaypointActionReachPointsTriggerParam.ADAPTER = new ProtoAdapter_WaypointActionReachPointsTriggerParam();
        Integer integer0 = (int)0;
        WaypointActionReachPointsTriggerParam.DEFAULT_START_INDEX = integer0;
        WaypointActionReachPointsTriggerParam.DEFAULT_END_INDEX = integer0;
        WaypointActionReachPointsTriggerParam.DEFAULT_INTERVAL_COUNT = integer0;
        WaypointActionReachPointsTriggerParam.DEFAULT_AUTO_EXIT_COUNT = integer0;
    }

    public WaypointActionReachPointsTriggerParam(Integer integer0, Integer integer1, Integer integer2, Integer integer3) {
    }

    public WaypointActionReachPointsTriggerParam(Integer integer0, Integer integer1, Integer integer2, Integer integer3, ByteString byteString0) {
        super(WaypointActionReachPointsTriggerParam.ADAPTER, byteString0);
        this.start_index = integer0;
        this.end_index = integer1;
        this.interval_count = integer2;
        this.auto_exit_count = integer3;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof WaypointActionReachPointsTriggerParam) ? false : (this.unknownFields().equals(((WaypointActionReachPointsTriggerParam)object0).unknownFields())) && (Internal.equals(this.start_index, ((WaypointActionReachPointsTriggerParam)object0).start_index)) && (Internal.equals(this.end_index, ((WaypointActionReachPointsTriggerParam)object0).end_index)) && (Internal.equals(this.interval_count, ((WaypointActionReachPointsTriggerParam)object0).interval_count)) && (Internal.equals(this.auto_exit_count, ((WaypointActionReachPointsTriggerParam)object0).auto_exit_count));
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

