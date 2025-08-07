package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AccurateShootPhotoDeviceInformation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Integer camera_type;
        public Integer gimbal_port;

        public Builder N(Integer integer0) {
        }

        public Builder O(Integer integer0) {
            this.gimbal_port = integer0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AccurateShootPhotoDeviceInformation egw() {
            return new AccurateShootPhotoDeviceInformation(this.camera_type, this.gimbal_port, super.cFk());
        }
    }

    static final class ProtoAdapter_AccurateShootPhotoDeviceInformation extends ProtoAdapter {
        public AccurateShootPhotoDeviceInformation Illlllllll(ProtoReader protoReader0) throws IOException {
            Builder accurateShootPhotoDeviceInformation$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return accurateShootPhotoDeviceInformation$Builder0.egw();
                }
                case 1: {
                    accurateShootPhotoDeviceInformation$Builder0.N(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    accurateShootPhotoDeviceInformation$Builder0.O(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    accurateShootPhotoDeviceInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public AccurateShootPhotoDeviceInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoDeviceInformation accurateShootPhotoDeviceInformation0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illlllllll(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoDeviceInformation accurateShootPhotoDeviceInformation0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AccurateShootPhotoDeviceInformation accurateShootPhotoDeviceInformation0) throws IOException {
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
    public static final Integer DEFAULT_CAMERA_TYPE;
    public static final Integer DEFAULT_GIMBAL_PORT;
    public final Integer camera_type;
    public final Integer gimbal_port;
    private static final long serialVersionUID;

    static {
    }

    public AccurateShootPhotoDeviceInformation(Integer integer0, Integer integer1) {
    }

    public AccurateShootPhotoDeviceInformation(Integer integer0, Integer integer1, ByteString byteString0) {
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
        Builder accurateShootPhotoDeviceInformation$Builder0 = new Builder();
        accurateShootPhotoDeviceInformation$Builder0.camera_type = this.camera_type;
        accurateShootPhotoDeviceInformation$Builder0.gimbal_port = this.gimbal_port;
        accurateShootPhotoDeviceInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.unknownFields());
        return accurateShootPhotoDeviceInformation$Builder0;
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

