package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointItem extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Float damping_distance;
        public Float local_cruise_velocity;
        public Float local_max_velocity;
        public LocationCoordinate location;
        public LocationCoordinate poi_location;
        public WaypointType type;
        public Boolean use_local_cruise_velocity;
        public Boolean use_local_max_velocity;
        public WaypointYawMode yaw_mode;
        public Float yaw_turn_angle;
        public Boolean yaw_turn_direction;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate locationCoordinate0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate locationCoordinate0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointType waypointType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointYawMode waypointYawMode0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.ehm();
        }

        public Builder e(Float float0) {
        }

        public Builder eH(Boolean boolean0) {
        }

        public Builder eI(Boolean boolean0) {
        }

        public Builder eJ(Boolean boolean0) {
        }

        public WaypointItem ehm() {
        }

        public Builder f(Float float0) {
        }

        public Builder g(Float float0) {
        }

        public Builder h(Float float0) {
        }
    }

    static final class ProtoAdapter_WaypointItem extends ProtoAdapter {
        public WaypointItem QQOOOO(ProtoReader protoReader0) throws IOException {
            Builder waypointItem$Builder0 = new Builder();
            long v = protoReader0.cFp();
            while(true) {
            label_2:
                int v1 = protoReader0.nextTag();
                if(v1 == -1) {
                    break;
                }
                switch(v1) {
                    case 1: {
                        waypointItem$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationCoordinate)LocationCoordinate.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 2: {
                        goto label_10;
                    }
                    case 3: {
                        goto label_16;
                    }
                    case 4: {
                        waypointItem$Builder0.eH(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 5: {
                        waypointItem$Builder0.eI(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 6: {
                        waypointItem$Builder0.e(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 7: {
                        waypointItem$Builder0.f(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 8: {
                        waypointItem$Builder0.eJ(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 9: {
                        waypointItem$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationCoordinate)LocationCoordinate.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 10: {
                        waypointItem$Builder0.g(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 11: {
                        goto label_36;
                    }
                }
                FieldEncoding fieldEncoding0 = protoReader0.cFq();
                waypointItem$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                goto label_2;
                try {
                label_10:
                    waypointItem$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointType)WaypointType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException0) {
                    waypointItem$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException0.value));
                }
                goto label_2;
                try {
                label_16:
                    waypointItem$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointYawMode)WaypointYawMode.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException1) {
                    waypointItem$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException1.value));
                }
                goto label_2;
            label_36:
                waypointItem$Builder0.h(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
            }
            protoReader0.Mmmmm(v);
            return waypointItem$Builder0.ehm();
        }

        public WaypointItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointItem waypointItem0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointItem waypointItem0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointItem waypointItem0) throws IOException {
            if(waypointItem0.location != null) {
                LocationCoordinate.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 1, waypointItem0.location);
            }
            if(waypointItem0.type != null) {
                WaypointType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, waypointItem0.type);
            }
            if(waypointItem0.yaw_mode != null) {
                WaypointYawMode.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, waypointItem0.yaw_mode);
            }
            if(waypointItem0.use_local_cruise_velocity != null) {
                ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 4, waypointItem0.use_local_cruise_velocity);
            }
            if(waypointItem0.use_local_max_velocity != null) {
                ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 5, waypointItem0.use_local_max_velocity);
            }
            if(waypointItem0.damping_distance != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 6, waypointItem0.damping_distance);
            }
            if(waypointItem0.yaw_turn_angle != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 7, waypointItem0.yaw_turn_angle);
            }
            if(waypointItem0.yaw_turn_direction != null) {
                ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 8, waypointItem0.yaw_turn_direction);
            }
            if(waypointItem0.poi_location != null) {
                LocationCoordinate.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 9, waypointItem0.poi_location);
            }
            if(waypointItem0.local_cruise_velocity != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 10, waypointItem0.local_cruise_velocity);
            }
            if(waypointItem0.local_max_velocity != null) {
                ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 11, waypointItem0.local_max_velocity);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointItem0.unknownFields());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointItem)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Float DEFAULT_DAMPING_DISTANCE;
    public static final Float DEFAULT_LOCAL_CRUISE_VELOCITY;
    public static final Float DEFAULT_LOCAL_MAX_VELOCITY;
    public static final WaypointType DEFAULT_TYPE;
    public static final Boolean DEFAULT_USE_LOCAL_CRUISE_VELOCITY;
    public static final Boolean DEFAULT_USE_LOCAL_MAX_VELOCITY;
    public static final WaypointYawMode DEFAULT_YAW_MODE;
    public static final Float DEFAULT_YAW_TURN_ANGLE;
    public static final Boolean DEFAULT_YAW_TURN_DIRECTION;
    public final Float damping_distance;
    public final Float local_cruise_velocity;
    public final Float local_max_velocity;
    public final LocationCoordinate location;
    public final LocationCoordinate poi_location;
    private static final long serialVersionUID;
    public final WaypointType type;
    public final Boolean use_local_cruise_velocity;
    public final Boolean use_local_max_velocity;
    public final WaypointYawMode yaw_mode;
    public final Float yaw_turn_angle;
    public final Boolean yaw_turn_direction;

    static {
        WaypointItem.ADAPTER = new ProtoAdapter_WaypointItem();
        WaypointItem.DEFAULT_TYPE = WaypointType.CurvatureContinuousPassed;
        WaypointItem.DEFAULT_YAW_MODE = WaypointYawMode.Auto;
        Boolean boolean0 = Boolean.valueOf(false);
        WaypointItem.DEFAULT_USE_LOCAL_CRUISE_VELOCITY = boolean0;
        WaypointItem.DEFAULT_USE_LOCAL_MAX_VELOCITY = boolean0;
        Float float0 = (float)0.0f;
        WaypointItem.DEFAULT_DAMPING_DISTANCE = float0;
        WaypointItem.DEFAULT_YAW_TURN_ANGLE = float0;
        WaypointItem.DEFAULT_YAW_TURN_DIRECTION = boolean0;
        WaypointItem.DEFAULT_LOCAL_CRUISE_VELOCITY = float0;
        WaypointItem.DEFAULT_LOCAL_MAX_VELOCITY = float0;
    }

    public WaypointItem(LocationCoordinate locationCoordinate0, WaypointType waypointType0, WaypointYawMode waypointYawMode0, Boolean boolean0, Boolean boolean1, Float float0, Float float1, Boolean boolean2, LocationCoordinate locationCoordinate1, Float float2, Float float3) {
    }

    public WaypointItem(LocationCoordinate locationCoordinate0, WaypointType waypointType0, WaypointYawMode waypointYawMode0, Boolean boolean0, Boolean boolean1, Float float0, Float float1, Boolean boolean2, LocationCoordinate locationCoordinate1, Float float2, Float float3, ByteString byteString0) {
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

