package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class AccurateShootPhotoFileInformation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String file_md5;
        public String file_name;
        public Integer file_name_length;
        public Integer file_size;

        public Builder Cy(String s) {
        }

        public Builder Cz(String s) {
        }

        public Builder P(Integer integer0) {
        }

        public Builder Q(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public AccurateShootPhotoFileInformation egx() {
        }
    }

    static final class ProtoAdapter_AccurateShootPhotoFileInformation extends ProtoAdapter {
        ProtoAdapter_AccurateShootPhotoFileInformation() {
            super(FieldEncoding.LENGTH_DELIMITED, AccurateShootPhotoFileInformation.class);
        }

        public AccurateShootPhotoFileInformation Illllllll(ProtoReader protoReader0) throws IOException {
            Builder accurateShootPhotoFileInformation$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return accurateShootPhotoFileInformation$Builder0.egx();
                }
                case 1: {
                    accurateShootPhotoFileInformation$Builder0.P(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 2: {
                    accurateShootPhotoFileInformation$Builder0.Q(((Integer)ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 3: {
                    accurateShootPhotoFileInformation$Builder0.Cy(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                case 4: {
                    accurateShootPhotoFileInformation$Builder0.Cz(((String)ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    accurateShootPhotoFileInformation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public AccurateShootPhotoFileInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoFileInformation accurateShootPhotoFileInformation0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccurateShootPhotoFileInformation accurateShootPhotoFileInformation0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, AccurateShootPhotoFileInformation accurateShootPhotoFileInformation0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((AccurateShootPhotoFileInformation)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_FILE_MD5;
    public static final String DEFAULT_FILE_NAME;
    public static final Integer DEFAULT_FILE_NAME_LENGTH;
    public static final Integer DEFAULT_FILE_SIZE;
    public final String file_md5;
    public final String file_name;
    public final Integer file_name_length;
    public final Integer file_size;
    private static final long serialVersionUID;

    static {
    }

    public AccurateShootPhotoFileInformation(Integer integer0, Integer integer1, String s, String s1) {
    }

    public AccurateShootPhotoFileInformation(Integer integer0, Integer integer1, String s, String s1, ByteString byteString0) {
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

