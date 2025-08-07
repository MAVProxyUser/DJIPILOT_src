package dji.waypointv2.common.waypointv1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

public final class V1UploadProgress extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Boolean is_waypoint_summary_uploaded;
        public Integer total_waypoint_count;
        public Integer uploaded_waypoint_index;

        public Builder C(Integer integer0) {
        }

        public Builder D(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public V1UploadProgress egq() {
        }

        public Builder et(Boolean boolean0) {
        }
    }

    static final class ProtoAdapter_V1UploadProgress extends ProtoAdapter {
        public V1UploadProgress Illlllllllllllll(ProtoReader protoReader0) throws IOException {
            Builder v1UploadProgress$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return v1UploadProgress$Builder0.egq();
                }
                case 1: {
                    v1UploadProgress$Builder0.et(((Boolean)ProtoAdapter.iAk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    v1UploadProgress$Builder0.C(((Integer)ProtoAdapter.iAl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 3: {
                    v1UploadProgress$Builder0.D(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    v1UploadProgress$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public V1UploadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1UploadProgress v1UploadProgress0) {
            Builder v1UploadProgress$Builder0 = v1UploadProgress0.newBuilder();
            v1UploadProgress$Builder0.cFj();
            return v1UploadProgress$Builder0.egq();
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1UploadProgress v1UploadProgress0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, V1UploadProgress v1UploadProgress0) throws IOException {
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
    public static final Boolean DEFAULT_IS_WAYPOINT_SUMMARY_UPLOADED;
    public static final Integer DEFAULT_TOTAL_WAYPOINT_COUNT;
    public static final Integer DEFAULT_UPLOADED_WAYPOINT_INDEX;
    public final Boolean is_waypoint_summary_uploaded;
    private static final long serialVersionUID;
    public final Integer total_waypoint_count;
    public final Integer uploaded_waypoint_index;

    static {
    }

    public V1UploadProgress(Boolean boolean0, Integer integer0, Integer integer1) {
    }

    public V1UploadProgress(Boolean boolean0, Integer integer0, Integer integer1, ByteString byteString0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof V1UploadProgress) ? false : (this.unknownFields().equals(((V1UploadProgress)object0).unknownFields())) && (Internal.equals(this.is_waypoint_summary_uploaded, ((V1UploadProgress)object0).is_waypoint_summary_uploaded)) && (Internal.equals(this.uploaded_waypoint_index, ((V1UploadProgress)object0).uploaded_waypoint_index)) && (Internal.equals(this.total_waypoint_count, ((V1UploadProgress)object0).total_waypoint_count));
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.squareup.wire.Message
    public com.squareup.wire.Message.Builder newBuilder() {
        return this.newBuilder();
    }

    public Builder newBuilder() {
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

