package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AccurateShootPhotoGimbalStateInformation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public Float pitch;
        public Float roll;
        public Float yaw;

        public Builder Cc(Float float0) {
            this.yaw = float0;
            return this;
        }

        public Builder Ccc(Float float0) {
        }

        public Builder Cccc(Float float0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AccurateShootPhotoGimbalStateInformation egy() {
        }
    }

    static final class ProtoAdapter_AccurateShootPhotoGimbalStateInformation extends ProtoAdapter {
        ProtoAdapter_AccurateShootPhotoGimbalStateInformation() {
            super(FieldEncoding.LENGTH_DELIMITED, AccurateShootPhotoGimbalStateInformation.class);
        }

        public AccurateShootPhotoGimbalStateInformation Illlllll(ProtoReader protoReader0) throws IOException {
        }

        public AccurateShootPhotoGimbalStateInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoGimbalStateInformation accurateShootPhotoGimbalStateInformation0) {
            Builder accurateShootPhotoGimbalStateInformation$Builder0 = accurateShootPhotoGimbalStateInformation0.newBuilder();
            accurateShootPhotoGimbalStateInformation$Builder0.cFj();
            return accurateShootPhotoGimbalStateInformation$Builder0.egy();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoGimbalStateInformation accurateShootPhotoGimbalStateInformation0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AccurateShootPhotoGimbalStateInformation accurateShootPhotoGimbalStateInformation0) throws IOException {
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
    public static final Float DEFAULT_PITCH;
    public static final Float DEFAULT_ROLL;
    public static final Float DEFAULT_YAW;
    public final Float pitch;
    public final Float roll;
    private static final long serialVersionUID;
    public final Float yaw;

    static {
    }

    public AccurateShootPhotoGimbalStateInformation(Float float0, Float float1, Float float2) {
    }

    public AccurateShootPhotoGimbalStateInformation(Float float0, Float float1, Float float2, ByteString byteString0) {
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

