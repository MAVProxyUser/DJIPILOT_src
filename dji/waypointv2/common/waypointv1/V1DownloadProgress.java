package dji.waypointv2.common.waypointv1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class V1DownloadProgress extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer donwloaded_waypoint_index;
        public Boolean is_waypoint_summary_downloaded;
        public Integer total_waypoint_count;

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1DownloadProgress egn() {
        }

        public Builder er(Boolean boolean0) {
        }

        public Builder x(Integer integer0) {
        }

        public Builder y(Integer integer0) {
            this.total_waypoint_count = integer0;
            return this;
        }
    }

    static final class ProtoAdapter_V1DownloadProgress extends ProtoAdapter {
        ProtoAdapter_V1DownloadProgress() {
            super(FieldEncoding.LENGTH_DELIMITED, V1DownloadProgress.class);
        }

        public V1DownloadProgress Illllllllllllllllll(ProtoReader protoReader0) throws IOException {
        }

        public V1DownloadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1DownloadProgress v1DownloadProgress0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1DownloadProgress v1DownloadProgress0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illllllllllllllllll(protoReader0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1DownloadProgress v1DownloadProgress0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((V1DownloadProgress)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final Integer DEFAULT_DONWLOADED_WAYPOINT_INDEX;
    public static final Boolean DEFAULT_IS_WAYPOINT_SUMMARY_DOWNLOADED;
    public static final Integer DEFAULT_TOTAL_WAYPOINT_COUNT;
    public final Integer donwloaded_waypoint_index;
    public final Boolean is_waypoint_summary_downloaded;
    private static final long serialVersionUID;
    public final Integer total_waypoint_count;

    static {
    }

    public V1DownloadProgress(Integer integer0, Integer integer1, Boolean boolean0) {
    }

    public V1DownloadProgress(Integer integer0, Integer integer1, Boolean boolean0, ByteString byteString0) {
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
        Builder v1DownloadProgress$Builder0 = new Builder();
        v1DownloadProgress$Builder0.donwloaded_waypoint_index = this.donwloaded_waypoint_index;
        v1DownloadProgress$Builder0.total_waypoint_count = this.total_waypoint_count;
        v1DownloadProgress$Builder0.is_waypoint_summary_downloaded = this.is_waypoint_summary_downloaded;
        v1DownloadProgress$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return v1DownloadProgress$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

