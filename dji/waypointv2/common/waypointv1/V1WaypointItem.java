package dji.waypointv2.common.waypointv1;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class V1WaypointItem extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public List action_list;
        public Integer action_repeat_times;
        public Integer action_timeout_in_second;
        public Float altitude;
        public LocationCoordinate2D coordinate;
        public Float corner_radius_in_meters;
        public Float gimbal_pitch;
        public Integer heading;
        public Float shoot_photo_distance_interval;
        public Float shoot_photo_time_interval;
        public Float speed;
        public TurnMode turn_mode;

        public Builder() {
            this.action_list = Internal.cFx();
        }

        public Builder Ccccccc(Float float0) {
        }

        public Builder Cccccccc(Float float0) {
        }

        public Builder Ccccccccc(Float float0) {
        }

        public Builder Cccccccccc(Float float0) {
        }

        public Builder Ccccccccccc(Float float0) {
            this.corner_radius_in_meters = float0;
            return this;
        }

        public Builder E(Integer integer0) {
        }

        public Builder F(Integer integer0) {
        }

        public Builder G(Integer integer0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TurnMode turnMode0) {
        }

        public Builder Zz(Float float0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1WaypointItem egr() {
        }

        public Builder gv(List list0) {
            Internal.ef(list0);
            this.action_list = list0;
            return this;
        }
    }

    static final class ProtoAdapter_V1WaypointItem extends ProtoAdapter {
        public V1WaypointItem Illllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public V1WaypointItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WaypointItem v1WaypointItem0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WaypointItem v1WaypointItem0) {
            int v = 0;
            int v1 = v1WaypointItem0.coordinate == null ? 0 : LocationCoordinate2D.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(1, v1WaypointItem0.coordinate);
            int v2 = v1WaypointItem0.altitude == null ? 0 : ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(2, v1WaypointItem0.altitude);
            int v3 = v1WaypointItem0.heading == null ? 0 : ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwww(3, v1WaypointItem0.heading);
            int v4 = v1WaypointItem0.action_repeat_times == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(4, v1WaypointItem0.action_repeat_times);
            int v5 = v1WaypointItem0.action_timeout_in_second == null ? 0 : ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwww(5, v1WaypointItem0.action_timeout_in_second);
            int v6 = v1WaypointItem0.corner_radius_in_meters == null ? 0 : ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(6, v1WaypointItem0.corner_radius_in_meters);
            int v7 = v1WaypointItem0.speed == null ? 0 : ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(7, v1WaypointItem0.speed);
            int v8 = v1WaypointItem0.shoot_photo_time_interval == null ? 0 : ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(8, v1WaypointItem0.shoot_photo_time_interval);
            int v9 = v1WaypointItem0.shoot_photo_distance_interval == null ? 0 : ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(9, v1WaypointItem0.shoot_photo_distance_interval);
            int v10 = v1WaypointItem0.turn_mode == null ? 0 : TurnMode.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(10, v1WaypointItem0.turn_mode);
            if(v1WaypointItem0.gimbal_pitch != null) {
                v = ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwww(11, v1WaypointItem0.gimbal_pitch);
            }
            return v1 + v2 + v3 + v4 + v5 + v6 + v7 + v8 + v9 + v10 + v + WaypointAction.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwww(12, v1WaypointItem0.action_list) + v1WaypointItem0.unknownFields().size();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1WaypointItem v1WaypointItem0) throws IOException {
            if(v1WaypointItem0.coordinate != null) {
                LocationCoordinate2D.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, v1WaypointItem0.coordinate);
            }
            if(v1WaypointItem0.altitude != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, v1WaypointItem0.altitude);
            }
            if(v1WaypointItem0.heading != null) {
                ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, v1WaypointItem0.heading);
            }
            if(v1WaypointItem0.action_repeat_times != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 4, v1WaypointItem0.action_repeat_times);
            }
            if(v1WaypointItem0.action_timeout_in_second != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 5, v1WaypointItem0.action_timeout_in_second);
            }
            if(v1WaypointItem0.corner_radius_in_meters != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 6, v1WaypointItem0.corner_radius_in_meters);
            }
            if(v1WaypointItem0.speed != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 7, v1WaypointItem0.speed);
            }
            if(v1WaypointItem0.shoot_photo_time_interval != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 8, v1WaypointItem0.shoot_photo_time_interval);
            }
            if(v1WaypointItem0.shoot_photo_distance_interval != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 9, v1WaypointItem0.shoot_photo_distance_interval);
            }
            if(v1WaypointItem0.turn_mode != null) {
                TurnMode.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 10, v1WaypointItem0.turn_mode);
            }
            if(v1WaypointItem0.gimbal_pitch != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 11, v1WaypointItem0.gimbal_pitch);
            }
            WaypointAction.ADAPTER.cFm().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 12, v1WaypointItem0.action_list);
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(v1WaypointItem0.unknownFields());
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
    public static final Integer DEFAULT_ACTION_REPEAT_TIMES;
    public static final Integer DEFAULT_ACTION_TIMEOUT_IN_SECOND;
    public static final Float DEFAULT_ALTITUDE;
    public static final Float DEFAULT_CORNER_RADIUS_IN_METERS;
    public static final Float DEFAULT_GIMBAL_PITCH;
    public static final Integer DEFAULT_HEADING;
    public static final Float DEFAULT_SHOOT_PHOTO_DISTANCE_INTERVAL;
    public static final Float DEFAULT_SHOOT_PHOTO_TIME_INTERVAL;
    public static final Float DEFAULT_SPEED;
    public static final TurnMode DEFAULT_TURN_MODE;
    public final List action_list;
    public final Integer action_repeat_times;
    public final Integer action_timeout_in_second;
    public final Float altitude;
    public final LocationCoordinate2D coordinate;
    public final Float corner_radius_in_meters;
    public final Float gimbal_pitch;
    public final Integer heading;
    private static final long serialVersionUID;
    public final Float shoot_photo_distance_interval;
    public final Float shoot_photo_time_interval;
    public final Float speed;
    public final TurnMode turn_mode;

    static {
        V1WaypointItem.ADAPTER = new ProtoAdapter_V1WaypointItem();
        Float float0 = (float)0.0f;
        V1WaypointItem.DEFAULT_ALTITUDE = float0;
        Integer integer0 = (int)0;
        V1WaypointItem.DEFAULT_HEADING = integer0;
        V1WaypointItem.DEFAULT_ACTION_REPEAT_TIMES = integer0;
        V1WaypointItem.DEFAULT_ACTION_TIMEOUT_IN_SECOND = integer0;
        V1WaypointItem.DEFAULT_CORNER_RADIUS_IN_METERS = float0;
        V1WaypointItem.DEFAULT_SPEED = float0;
        V1WaypointItem.DEFAULT_SHOOT_PHOTO_TIME_INTERVAL = float0;
        V1WaypointItem.DEFAULT_SHOOT_PHOTO_DISTANCE_INTERVAL = float0;
        V1WaypointItem.DEFAULT_TURN_MODE = TurnMode.Clockwise;
        V1WaypointItem.DEFAULT_GIMBAL_PITCH = float0;
    }

    public V1WaypointItem(LocationCoordinate2D locationCoordinate2D0, Float float0, Integer integer0, Integer integer1, Integer integer2, Float float1, Float float2, Float float3, Float float4, TurnMode turnMode0, Float float5, List list0) {
    }

    public V1WaypointItem(LocationCoordinate2D locationCoordinate2D0, Float float0, Integer integer0, Integer integer1, Integer integer2, Float float1, Float float2, Float float3, Float float4, TurnMode turnMode0, Float float5, List list0, ByteString byteString0) {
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

