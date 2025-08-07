package dji.flysafe;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class SupervisorRecordContext extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public String app_dynamic_db_uuid;
        public String dji_flight_dynamic_db_uuid;
        public Integer limit_state;
        public Integer tfr_update_state;
        public Integer upload_number;

        public Builder Cc(Integer integer0) {
            this.limit_state = integer0;
            return this;
        }

        public Builder Ccc(Integer integer0) {
        }

        public Builder Cccc(Integer integer0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public SupervisorRecordContext cSz() {
            return new SupervisorRecordContext(this.tfr_update_state, this.upload_number, this.limit_state, this.app_dynamic_db_uuid, this.dji_flight_dynamic_db_uuid, super.cFk());
        }

        public Builder uI(String s) {
        }

        public Builder uJ(String s) {
        }
    }

    static final class ProtoAdapter_SupervisorRecordContext extends ProtoAdapter {
        public SupervisorRecordContext Kkkkkkkkkkkkkkk(ProtoReader protoReader0) throws IOException {
        }

        public SupervisorRecordContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SupervisorRecordContext supervisorRecordContext0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SupervisorRecordContext supervisorRecordContext0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, SupervisorRecordContext supervisorRecordContext0) throws IOException {
            if(supervisorRecordContext0.tfr_update_state != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 2, supervisorRecordContext0.tfr_update_state);
            }
            if(supervisorRecordContext0.upload_number != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 3, supervisorRecordContext0.upload_number);
            }
            if(supervisorRecordContext0.limit_state != null) {
                ProtoAdapter.iAm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 4, supervisorRecordContext0.limit_state);
            }
            if(supervisorRecordContext0.app_dynamic_db_uuid != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 5, supervisorRecordContext0.app_dynamic_db_uuid);
            }
            if(supervisorRecordContext0.dji_flight_dynamic_db_uuid != null) {
                ProtoAdapter.iAx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, 6, supervisorRecordContext0.dji_flight_dynamic_db_uuid);
            }
            protoWriter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(supervisorRecordContext0.unknownFields());
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((SupervisorRecordContext)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final String DEFAULT_APP_DYNAMIC_DB_UUID;
    public static final String DEFAULT_DJI_FLIGHT_DYNAMIC_DB_UUID;
    public static final Integer DEFAULT_LIMIT_STATE;
    public static final Integer DEFAULT_TFR_UPDATE_STATE;
    public static final Integer DEFAULT_UPLOAD_NUMBER;
    public final String app_dynamic_db_uuid;
    public final String dji_flight_dynamic_db_uuid;
    public final Integer limit_state;
    private static final long serialVersionUID;
    public final Integer tfr_update_state;
    public final Integer upload_number;

    static {
    }

    public SupervisorRecordContext(Integer integer0, Integer integer1, Integer integer2, String s, String s1) {
    }

    public SupervisorRecordContext(Integer integer0, Integer integer1, Integer integer2, String s, String s1, ByteString byteString0) {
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
    }

    @Override  // com.squareup.wire.Message
    public String toString() {
    }
}

