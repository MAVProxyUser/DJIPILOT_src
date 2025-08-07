package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionConfig extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer action_id;
        public WaypointActionActuator actuator;
        public WaypointActionTrigger trigger;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionActuator waypointActionActuator0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionTrigger waypointActionTrigger0) {
        }

        public Builder av(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public WaypointActionConfig egY() {
        }
    }

    static final class ProtoAdapter_WaypointActionConfig extends ProtoAdapter {
        public WaypointActionConfig OO000000000(ProtoReader protoReader0) throws IOException {
        }

        public WaypointActionConfig Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionConfig waypointActionConfig0) {
            Builder waypointActionConfig$Builder0 = waypointActionConfig0.newBuilder();
            if(waypointActionConfig$Builder0.trigger != null) {
                waypointActionConfig$Builder0.trigger = (WaypointActionTrigger)WaypointActionTrigger.ADAPTER.ee(waypointActionConfig$Builder0.trigger);
            }
            if(waypointActionConfig$Builder0.actuator != null) {
                waypointActionConfig$Builder0.actuator = (WaypointActionActuator)WaypointActionActuator.ADAPTER.ee(waypointActionConfig$Builder0.actuator);
            }
            waypointActionConfig$Builder0.cFj();
            return waypointActionConfig$Builder0.egY();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionConfig waypointActionConfig0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionConfig waypointActionConfig0) throws IOException {
            if(waypointActionConfig0.action_id != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, waypointActionConfig0.action_id);
            }
            if(waypointActionConfig0.trigger != null) {
                WaypointActionTrigger.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, waypointActionConfig0.trigger);
            }
            if(waypointActionConfig0.actuator != null) {
                WaypointActionActuator.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, waypointActionConfig0.actuator);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointActionConfig0.unknownFields());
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
    public static final Integer DEFAULT_ACTION_ID;
    public final Integer action_id;
    public final WaypointActionActuator actuator;
    private static final long serialVersionUID;
    public final WaypointActionTrigger trigger;

    static {
    }

    public WaypointActionConfig(Integer integer0, WaypointActionTrigger waypointActionTrigger0, WaypointActionActuator waypointActionActuator0) {
        this(integer0, waypointActionTrigger0, waypointActionActuator0, ByteString.EMPTY);
    }

    public WaypointActionConfig(Integer integer0, WaypointActionTrigger waypointActionTrigger0, WaypointActionActuator waypointActionActuator0, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
        return this.newBuilder();
    }

    public Builder newBuilder() {
        Builder waypointActionConfig$Builder0 = new Builder();
        waypointActionConfig$Builder0.action_id = this.action_id;
        waypointActionConfig$Builder0.trigger = this.trigger;
        waypointActionConfig$Builder0.actuator = this.actuator;
        waypointActionConfig$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return waypointActionConfig$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.action_id != null) {
            stringBuilder0.append(", action_id=");
            stringBuilder0.append(this.action_id);
        }
        if(this.trigger != null) {
            stringBuilder0.append(", trigger=");
            stringBuilder0.append(this.trigger);
        }
        if(this.actuator != null) {
            stringBuilder0.append(", actuator=");
            stringBuilder0.append(this.actuator);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "WaypointActionConfig{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

