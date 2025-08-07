package dji.waypointv2.common.waypointv2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class WaypointActionOperatorNavigation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public ActuatorNavigationAccurateShootPhotoOperatingParam accurate_shootphoto_param;
        public NavigationActionType action_type;

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActuatorNavigationAccurateShootPhotoOperatingParam actuatorNavigationAccurateShootPhotoOperatingParam0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationActionType navigationActionType0) {
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
            return this.ehc();
        }

        public WaypointActionOperatorNavigation ehc() {
        }
    }

    static final class ProtoAdapter_WaypointActionOperatorNavigation extends ProtoAdapter {
        public WaypointActionOperatorNavigation OO00000(ProtoReader protoReader0) throws IOException {
            Builder waypointActionOperatorNavigation$Builder0 = new Builder();
            long v = protoReader0.cFp();
        label_2:
            int v1 = protoReader0.nextTag();
            switch(v1) {
                case -1: {
                    protoReader0.Mmmmm(v);
                    return waypointActionOperatorNavigation$Builder0.ehc();
                }
                case 1: {
                    try {
                        waypointActionOperatorNavigation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((NavigationActionType)NavigationActionType.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    }
                    catch(EnumConstantNotFoundException protoAdapter$EnumConstantNotFoundException0) {
                        waypointActionOperatorNavigation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, FieldEncoding.VARINT, Long.valueOf(protoAdapter$EnumConstantNotFoundException0.value));
                    }
                    goto label_2;
                }
                case 2: {
                    waypointActionOperatorNavigation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActuatorNavigationAccurateShootPhotoOperatingParam)ActuatorNavigationAccurateShootPhotoOperatingParam.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0)));
                    goto label_2;
                }
                default: {
                    FieldEncoding fieldEncoding0 = protoReader0.cFq();
                    waypointActionOperatorNavigation$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, fieldEncoding0, fieldEncoding0.rawProtoAdapter().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoReader0));
                    goto label_2;
                }
            }
        }

        public WaypointActionOperatorNavigation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorNavigation waypointActionOperatorNavigation0) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionOperatorNavigation waypointActionOperatorNavigation0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WaypointActionOperatorNavigation waypointActionOperatorNavigation0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(protoWriter0, ((WaypointActionOperatorNavigation)object0));
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final NavigationActionType DEFAULT_ACTION_TYPE;
    public final ActuatorNavigationAccurateShootPhotoOperatingParam accurate_shootphoto_param;
    public final NavigationActionType action_type;
    private static final long serialVersionUID;

    static {
    }

    public WaypointActionOperatorNavigation(NavigationActionType navigationActionType0, ActuatorNavigationAccurateShootPhotoOperatingParam actuatorNavigationAccurateShootPhotoOperatingParam0) {
    }

    public WaypointActionOperatorNavigation(NavigationActionType navigationActionType0, ActuatorNavigationAccurateShootPhotoOperatingParam actuatorNavigationAccurateShootPhotoOperatingParam0, ByteString byteString0) {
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

