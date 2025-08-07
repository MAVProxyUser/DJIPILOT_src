package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

public final class WaypointMission extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer current_total_len;
        public WaypointMissionFinishedAction finished_action;
        public Float global_cruise_velocity;
        public Float global_max_velocity;
        public WaypointMissionGotoWaypointMode goto_first_action;
        public Integer misssion_id;
        public WaypointMissionRCLostConnection rc_lost_action;
        public LocationCoordinate reference_location;
        public Integer repeat_times;
        public Integer start_index;
        public Integer total_len;
        public Boolean use_absolute_altitude;
        public Integer version;
        public List waypoint_list;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate locationCoordinate0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionRCLostConnection waypointMissionRCLostConnection0) {
        }

        public Builder aM(Integer integer0) {
        }

        public Builder aN(Integer integer0) {
        }

        public Builder aO(Integer integer0) {
            this.total_len = integer0;
            return this;
        }

        public Builder aP(Integer integer0) {
        }

        public Builder aQ(Integer integer0) {
        }

        public Builder aR(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.ehn();
        }

        public Builder eK(Boolean boolean0) {
        }

        public WaypointMission ehn() {
            return new WaypointMission(this.version, this.misssion_id, this.total_len, this.current_total_len, this.repeat_times, this.finished_action, this.global_max_velocity, this.global_cruise_velocity, this.start_index, this.rc_lost_action, this.goto_first_action, this.reference_location, this.use_absolute_altitude, this.waypoint_list, super.cFk());
        }

        public Builder gy(List list0) {
        }

        public Builder i(Float float0) {
            this.global_max_velocity = float0;
            return this;
        }

        public Builder j(Float float0) {
        }
    }

    static final class ProtoAdapter_WaypointMission extends ProtoAdapter {
        public WaypointMission QQOOO(ProtoReader protoReader0) throws IOException {
            Builder waypointMission$Builder0 = new Builder();
            long v = protoReader0.cFp();
            while(true) {
            label_2:
                int v1 = protoReader0.nextTag();
                if(v1 == -1) {
                    break;
                }
                switch(v1) {
                    case 1: {
                        waypointMission$Builder0.aM(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 2: {
                        waypointMission$Builder0.aN(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 3: {
                        waypointMission$Builder0.aO(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 4: {
                        waypointMission$Builder0.aP(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 5: {
                        waypointMission$Builder0.aQ(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 6: {
                        goto label_18;
                    }
                    case 7: {
                        waypointMission$Builder0.i(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 8: {
                        waypointMission$Builder0.j(((Float)ProtoAdapter.iAv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 9: {
                        waypointMission$Builder0.aR(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 10: {
                        goto label_30;
                    }
                    case 11: {
                        waypointMission$Builder0.waypoint_list.add(WaypointItem.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                        goto label_2;
                    }
                    case 12: {
                        goto label_38;
                    }
                    case 13: {
                        waypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LocationCoordinate)LocationCoordinate.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                        goto label_2;
                    }
                    case 14: {
                        goto label_46;
                    }
                }
                FieldEncoding fieldEncoding0 = protoReader0.cFq();
                waypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                goto label_2;
                try {
                label_18:
                    waypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointMissionFinishedAction)WaypointMissionFinishedAction.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException0) {
                    waypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(6, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException0.value));
                }
                goto label_2;
                try {
                label_30:
                    waypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointMissionRCLostConnection)WaypointMissionRCLostConnection.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException1) {
                    waypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(10, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException1.value));
                }
                goto label_2;
                try {
                label_38:
                    waypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointMissionGotoWaypointMode)WaypointMissionGotoWaypointMode.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                }
                catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException2) {
                    waypointMission$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(12, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException2.value));
                }
                goto label_2;
            label_46:
                waypointMission$Builder0.eK(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
            }
            protoReader0.Mmmmm(v);
            return waypointMission$Builder0.ehn();
        }

        public WaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMission waypointMission0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMission waypointMission0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointMission waypointMission0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointMission)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointMission)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_CURRENT_TOTAL_LEN;
    public static final WaypointMissionFinishedAction DEFAULT_FINISHED_ACTION;
    public static final Float DEFAULT_GLOBAL_CRUISE_VELOCITY;
    public static final Float DEFAULT_GLOBAL_MAX_VELOCITY;
    public static final WaypointMissionGotoWaypointMode DEFAULT_GOTO_FIRST_ACTION;
    public static final Integer DEFAULT_MISSSION_ID;
    public static final WaypointMissionRCLostConnection DEFAULT_RC_LOST_ACTION;
    public static final Integer DEFAULT_REPEAT_TIMES;
    public static final Integer DEFAULT_START_INDEX;
    public static final Integer DEFAULT_TOTAL_LEN;
    public static final Boolean DEFAULT_USE_ABSOLUTE_ALTITUDE;
    public static final Integer DEFAULT_VERSION;
    public final Integer current_total_len;
    public final WaypointMissionFinishedAction finished_action;
    public final Float global_cruise_velocity;
    public final Float global_max_velocity;
    public final WaypointMissionGotoWaypointMode goto_first_action;
    public final Integer misssion_id;
    public final WaypointMissionRCLostConnection rc_lost_action;
    public final LocationCoordinate reference_location;
    public final Integer repeat_times;
    private static final long serialVersionUID;
    public final Integer start_index;
    public final Integer total_len;
    public final Boolean use_absolute_altitude;
    public final Integer version;
    public final List waypoint_list;

    static {
    }

    public WaypointMission(Integer integer0, Integer integer1, Integer integer2, Integer integer3, Integer integer4, WaypointMissionFinishedAction waypointMissionFinishedAction0, Float float0, Float float1, Integer integer5, WaypointMissionRCLostConnection waypointMissionRCLostConnection0, WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0, LocationCoordinate locationCoordinate0, Boolean boolean0, List list0) {
    }

    public WaypointMission(Integer integer0, Integer integer1, Integer integer2, Integer integer3, Integer integer4, WaypointMissionFinishedAction waypointMissionFinishedAction0, Float float0, Float float1, Integer integer5, WaypointMissionRCLostConnection waypointMissionRCLostConnection0, WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0, LocationCoordinate locationCoordinate0, Boolean boolean0, List list0, ByteString byteString0) {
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

