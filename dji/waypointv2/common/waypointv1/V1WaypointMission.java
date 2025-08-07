package dji.waypointv2.common.waypointv1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class V1WaypointMission extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Float auto_flight_speed;
        public Boolean exit_mission_or_rc_lost;
        public FinishedAction finished_action;
        public FlightPathMode flight_path_mode;
        public GotoWaypointMode goto_first_waypoint_mode;
        public HeadingMode heading_mode;
        public Float max_flight_speed;
        public Integer mission_id;
        public LocationCoordinate2D point_of_interest;
        public Integer repeat_times;
        public Boolean rotate_gimbal_pitch;
        public Integer waypoint_count;
        public List waypoint_list;

        public Builder Ccccc(Float float0) {
        }

        public Builder Cccccc(Float float0) {
        }

        public Builder H(Integer integer0) {
        }

        public Builder I(Integer integer0) {
            this.repeat_times = integer0;
            return this;
        }

        public Builder J(Integer integer0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinishedAction finishedAction0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightPathMode flightPathMode0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GotoWaypointMode gotoWaypointMode0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadingMode headingMode0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1WaypointMission egs() {
        }

        public Builder eu(Boolean boolean0) {
        }

        public Builder ev(Boolean boolean0) {
        }

        public Builder gw(List list0) {
        }
    }

    static final class ProtoAdapter_V1WaypointMission extends ProtoAdapter {
        public V1WaypointMission Illlllllllllll(ProtoReader protoReader0) throws IOException {
            Builder v1WaypointMission$Builder0 = new Builder();
            long v = protoReader0.cFp();
            while(true) {
            label_2:
                int v1 = protoReader0.nextTag();
                if(v1 == -1) {
                    break;
                }
                switch(v1) {
                    case 1: {
                        v1WaypointMission$Builder0.H(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 2: {
                        v1WaypointMission$Builder0.Cccccc(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 3: {
                        v1WaypointMission$Builder0.Ccccc(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 4: {
                        goto label_14;
                    }
                    case 5: {
                        goto label_20;
                    }
                    case 6: {
                        goto label_26;
                    }
                    case 7: {
                        goto label_32;
                    }
                    case 8: {
                        v1WaypointMission$Builder0.eu(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 9: {
                        v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationCoordinate2D)LocationCoordinate2D.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 10: {
                        v1WaypointMission$Builder0.ev(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 11: {
                        v1WaypointMission$Builder0.I(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 12: {
                        v1WaypointMission$Builder0.J(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 13: {
                        goto label_48;
                    }
                }
                FieldEncoding fieldEncoding0 = protoReader0.cFq();
                v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                goto label_2;
                try {
                label_14:
                    v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FinishedAction)FinishedAction.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException0) {
                    v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(4, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException0.value));
                }
                goto label_2;
                try {
                label_20:
                    v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((HeadingMode)HeadingMode.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException1) {
                    v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(5, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException1.value));
                }
                goto label_2;
                try {
                label_26:
                    v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FlightPathMode)FlightPathMode.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException2) {
                    v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(6, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException2.value));
                }
                goto label_2;
                try {
                label_32:
                    v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((GotoWaypointMode)GotoWaypointMode.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException3) {
                    v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(7, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException3.value));
                }
                goto label_2;
            label_48:
                v1WaypointMission$Builder0.waypoint_list.add(V1WaypointItem.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
            }
            protoReader0.Mmmmm(v);
            return v1WaypointMission$Builder0.egs();
        }

        public V1WaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WaypointMission v1WaypointMission0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WaypointMission v1WaypointMission0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illlllllllllll(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1WaypointMission v1WaypointMission0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((V1WaypointMission)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((V1WaypointMission)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Float DEFAULT_AUTO_FLIGHT_SPEED;
    public static final Boolean DEFAULT_EXIT_MISSION_OR_RC_LOST;
    public static final FinishedAction DEFAULT_FINISHED_ACTION;
    public static final FlightPathMode DEFAULT_FLIGHT_PATH_MODE;
    public static final GotoWaypointMode DEFAULT_GOTO_FIRST_WAYPOINT_MODE;
    public static final HeadingMode DEFAULT_HEADING_MODE;
    public static final Float DEFAULT_MAX_FLIGHT_SPEED;
    public static final Integer DEFAULT_MISSION_ID;
    public static final Integer DEFAULT_REPEAT_TIMES;
    public static final Boolean DEFAULT_ROTATE_GIMBAL_PITCH;
    public static final Integer DEFAULT_WAYPOINT_COUNT;
    public final Float auto_flight_speed;
    public final Boolean exit_mission_or_rc_lost;
    public final FinishedAction finished_action;
    public final FlightPathMode flight_path_mode;
    public final GotoWaypointMode goto_first_waypoint_mode;
    public final HeadingMode heading_mode;
    public final Float max_flight_speed;
    public final Integer mission_id;
    public final LocationCoordinate2D point_of_interest;
    public final Integer repeat_times;
    public final Boolean rotate_gimbal_pitch;
    private static final long serialVersionUID;
    public final Integer waypoint_count;
    public final List waypoint_list;

    static {
    }

    public V1WaypointMission(Integer integer0, Float float0, Float float1, FinishedAction finishedAction0, HeadingMode headingMode0, FlightPathMode flightPathMode0, GotoWaypointMode gotoWaypointMode0, Boolean boolean0, LocationCoordinate2D locationCoordinate2D0, Boolean boolean1, Integer integer1, Integer integer2, List list0) {
    }

    public V1WaypointMission(Integer integer0, Float float0, Float float1, FinishedAction finishedAction0, HeadingMode headingMode0, FlightPathMode flightPathMode0, GotoWaypointMode gotoWaypointMode0, Boolean boolean0, LocationCoordinate2D locationCoordinate2D0, Boolean boolean1, Integer integer1, Integer integer2, List list0, ByteString byteString0) {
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
            int v3 = this.waypoint_count == null ? 0 : this.waypoint_count.hashCode();
            int v4 = this.max_flight_speed == null ? 0 : this.max_flight_speed.hashCode();
            int v5 = this.auto_flight_speed == null ? 0 : this.auto_flight_speed.hashCode();
            int v6 = this.finished_action == null ? 0 : this.finished_action.hashCode();
            int v7 = this.heading_mode == null ? 0 : this.heading_mode.hashCode();
            int v8 = this.flight_path_mode == null ? 0 : this.flight_path_mode.hashCode();
            int v9 = this.goto_first_waypoint_mode == null ? 0 : this.goto_first_waypoint_mode.hashCode();
            int v10 = this.exit_mission_or_rc_lost == null ? 0 : this.exit_mission_or_rc_lost.hashCode();
            int v11 = this.point_of_interest == null ? 0 : this.point_of_interest.hashCode();
            int v12 = this.rotate_gimbal_pitch == null ? 0 : this.rotate_gimbal_pitch.hashCode();
            int v13 = this.repeat_times == null ? 0 : this.repeat_times.hashCode();
            Integer integer0 = this.mission_id;
            if(integer0 != null) {
                v2 = integer0.hashCode();
            }
            v = ((((((((((((v1 + v3) * 37 + v4) * 37 + v5) * 37 + v6) * 37 + v7) * 37 + v8) * 37 + v9) * 37 + v10) * 37 + v11) * 37 + v12) * 37 + v13) * 37 + v2) * 37 + this.waypoint_list.hashCode();
            this.hashCode = v;
        }
        return v;
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
    }

    public Builder newBuilder() {
        Builder v1WaypointMission$Builder0 = new Builder();
        v1WaypointMission$Builder0.waypoint_count = this.waypoint_count;
        v1WaypointMission$Builder0.max_flight_speed = this.max_flight_speed;
        v1WaypointMission$Builder0.auto_flight_speed = this.auto_flight_speed;
        v1WaypointMission$Builder0.finished_action = this.finished_action;
        v1WaypointMission$Builder0.heading_mode = this.heading_mode;
        v1WaypointMission$Builder0.flight_path_mode = this.flight_path_mode;
        v1WaypointMission$Builder0.goto_first_waypoint_mode = this.goto_first_waypoint_mode;
        v1WaypointMission$Builder0.exit_mission_or_rc_lost = this.exit_mission_or_rc_lost;
        v1WaypointMission$Builder0.point_of_interest = this.point_of_interest;
        v1WaypointMission$Builder0.rotate_gimbal_pitch = this.rotate_gimbal_pitch;
        v1WaypointMission$Builder0.repeat_times = this.repeat_times;
        v1WaypointMission$Builder0.mission_id = this.mission_id;
        v1WaypointMission$Builder0.waypoint_list = Internal.Wwwwwwwwwwwwwwwwwwwwwwwwww("waypoint_list", this.waypoint_list);
        v1WaypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return v1WaypointMission$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

