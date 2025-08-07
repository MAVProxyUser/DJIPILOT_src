package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointDownloadData extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer downloaded_waypoint_index;
        public Integer error_code;
        public Boolean is_summary_downloaded;
        public Integer total_waypoint_count;

        public Builder aH(Integer integer0) {
        }

        public Builder aI(Integer integer0) {
            this.total_waypoint_count = integer0;
            return this;
        }

        public Builder aJ(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public Builder eF(Boolean boolean0) {
            this.is_summary_downloaded = boolean0;
            return this;
        }

        public WaypointDownloadData ehk() {
        }
    }

    static final class ProtoAdapter_WaypointDownloadData extends ProtoAdapter {
        public WaypointDownloadData QQOOOOOO(ProtoReader protoReader0) throws IOException {
            Builder waypointDownloadData$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return waypointDownloadData$Builder0.ehk();
                }
                case 1: {
                    waypointDownloadData$Builder0.eF(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    waypointDownloadData$Builder0.aH(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 3: {
                    waypointDownloadData$Builder0.aI(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 4: {
                    waypointDownloadData$Builder0.aJ(((Integer)ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    waypointDownloadData$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public WaypointDownloadData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointDownloadData waypointDownloadData0) {
            Builder waypointDownloadData$Builder0 = waypointDownloadData0.newBuilder();
            waypointDownloadData$Builder0.cFj();
            return waypointDownloadData$Builder0.ehk();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointDownloadData waypointDownloadData0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointDownloadData waypointDownloadData0) throws IOException {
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
    public static final Integer DEFAULT_DOWNLOADED_WAYPOINT_INDEX;
    public static final Integer DEFAULT_ERROR_CODE;
    public static final Boolean DEFAULT_IS_SUMMARY_DOWNLOADED;
    public static final Integer DEFAULT_TOTAL_WAYPOINT_COUNT;
    public final Integer downloaded_waypoint_index;
    public final Integer error_code;
    public final Boolean is_summary_downloaded;
    private static final long serialVersionUID;
    public final Integer total_waypoint_count;

    static {
    }

    public WaypointDownloadData(Boolean boolean0, Integer integer0, Integer integer1, Integer integer2) {
    }

    public WaypointDownloadData(Boolean boolean0, Integer integer0, Integer integer1, Integer integer2, ByteString byteString0) {
        super(WaypointDownloadData.ADAPTER, byteString0);
        this.is_summary_downloaded = boolean0;
        this.downloaded_waypoint_index = integer0;
        this.total_waypoint_count = integer1;
        this.error_code = integer2;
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
            int v3 = this.is_summary_downloaded == null ? 0 : this.is_summary_downloaded.hashCode();
            int v4 = this.downloaded_waypoint_index == null ? 0 : this.downloaded_waypoint_index.hashCode();
            int v5 = this.total_waypoint_count == null ? 0 : this.total_waypoint_count.hashCode();
            Integer integer0 = this.error_code;
            if(integer0 != null) {
                v2 = integer0.hashCode();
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
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.is_summary_downloaded != null) {
            stringBuilder0.append(", is_summary_downloaded=");
            stringBuilder0.append(this.is_summary_downloaded);
        }
        if(this.downloaded_waypoint_index != null) {
            stringBuilder0.append(", downloaded_waypoint_index=");
            stringBuilder0.append(this.downloaded_waypoint_index);
        }
        if(this.total_waypoint_count != null) {
            stringBuilder0.append(", total_waypoint_count=");
            stringBuilder0.append(this.total_waypoint_count);
        }
        if(this.error_code != null) {
            stringBuilder0.append(", error_code=");
            stringBuilder0.append(this.error_code);
        }
        StringBuilder stringBuilder1 = stringBuilder0.replace(0, 2, "WaypointDownloadData{");
        stringBuilder1.append('}');
        return stringBuilder1.toString();
    }
}

