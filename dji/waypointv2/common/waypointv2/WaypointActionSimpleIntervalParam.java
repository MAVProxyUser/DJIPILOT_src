package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionSimpleIntervalParam extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public IntervalType interval_type;
        public Float interval_value;
        public Integer start_index;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntervalType intervalType0) {
            this.interval_type = intervalType0;
            return this;
        }

        public Builder aC(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Builder d(Float float0) {
        }

        public WaypointActionSimpleIntervalParam ehg() {
        }
    }

    static final class ProtoAdapter_WaypointActionSimpleIntervalParam extends ProtoAdapter {
        public WaypointActionSimpleIntervalParam OO0(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionSimpleIntervalParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionSimpleIntervalParam waypointActionSimpleIntervalParam0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.OO0(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionSimpleIntervalParam waypointActionSimpleIntervalParam0) {
            int v = 0;
            int v1 = waypointActionSimpleIntervalParam0.start_index == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(1, waypointActionSimpleIntervalParam0.start_index);
            int v2 = waypointActionSimpleIntervalParam0.interval_value == null ? 0 : ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(2, waypointActionSimpleIntervalParam0.interval_value);
            if(waypointActionSimpleIntervalParam0.interval_type != null) {
                v = IntervalType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(3, waypointActionSimpleIntervalParam0.interval_type);
            }
            return v1 + v2 + v + waypointActionSimpleIntervalParam0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionSimpleIntervalParam waypointActionSimpleIntervalParam0) throws IOException {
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
    public static final IntervalType DEFAULT_INTERVAL_TYPE;
    public static final Float DEFAULT_INTERVAL_VALUE;
    public static final Integer DEFAULT_START_INDEX;
    public final IntervalType interval_type;
    public final Float interval_value;
    private static final long serialVersionUID;
    public final Integer start_index;

    static {
    }

    public WaypointActionSimpleIntervalParam(Integer integer0, Float float0, IntervalType intervalType0) {
    }

    public WaypointActionSimpleIntervalParam(Integer integer0, Float float0, IntervalType intervalType0, ByteString byteString0) {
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
            int v3 = this.start_index == null ? 0 : this.start_index.hashCode();
            int v4 = this.interval_value == null ? 0 : this.interval_value.hashCode();
            IntervalType intervalType0 = this.interval_type;
            if(intervalType0 != null) {
                v2 = intervalType0.hashCode();
            }
            v = ((v1 + v3) * 37 + v4) * 37 + v2;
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

