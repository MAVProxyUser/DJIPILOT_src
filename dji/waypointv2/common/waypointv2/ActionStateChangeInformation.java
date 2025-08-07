package dji.waypointv2.common.waypointv2;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.io.IOException;
import okio.ByteString;

public final class ActionStateChangeInformation extends Message {
    public static final class Builder extends com.squareup.wire.Message.Builder {
        public ActionState cur_state;
        public ByteString data;
        public ActionEvent event;
        public ActionState pre_state;

        public Builder Wwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionState actionState0) {
            this.cur_state = actionState0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionEvent actionEvent0) {
            this.event = actionEvent0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionState actionState0) {
            this.pre_state = actionState0;
            return this;
        }

        @Override  // com.squareup.wire.Message$Builder
        public Message bZf() {
        }

        public ActionStateChangeInformation egC() {
            return new ActionStateChangeInformation(this.pre_state, this.cur_state, this.event, this.data, super.cFk());
        }
    }

    static final class ProtoAdapter_ActionStateChangeInformation extends ProtoAdapter {
        public ActionStateChangeInformation Illl(ProtoReader protoReader0) throws IOException {
        }

        public ActionStateChangeInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionStateChangeInformation actionStateChangeInformation0) {
            Builder actionStateChangeInformation$Builder0 = actionStateChangeInformation0.newBuilder();
            actionStateChangeInformation$Builder0.cFj();
            return actionStateChangeInformation$Builder0.egC();
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
            return this.Illl(protoReader0);
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionStateChangeInformation actionStateChangeInformation0) {
            int v = 0;
            int v1 = actionStateChangeInformation0.pre_state == null ? 0 : ActionState.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(1, actionStateChangeInformation0.pre_state);
            int v2 = actionStateChangeInformation0.cur_state == null ? 0 : ActionState.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(2, actionStateChangeInformation0.cur_state);
            int v3 = actionStateChangeInformation0.event == null ? 0 : ActionEvent.ADAPTER.Wwwwwwwwwwwwwwwwwwwwwwwww(3, actionStateChangeInformation0.event);
            if(actionStateChangeInformation0.data != null) {
                v = ProtoAdapter.iAy.Wwwwwwwwwwwwwwwwwwwwwwwww(4, actionStateChangeInformation0.data);
            }
            return v1 + v2 + v3 + v + actionStateChangeInformation0.unknownFields().size();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, ActionStateChangeInformation actionStateChangeInformation0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public int ed(Object object0) {
        }

        @Override  // com.squareup.wire.ProtoAdapter
        public Object ee(Object object0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ActionStateChangeInformation)object0));
        }
    }

    public static final ProtoAdapter ADAPTER;
    public static final ActionState DEFAULT_CUR_STATE;
    public static final ByteString DEFAULT_DATA;
    public static final ActionEvent DEFAULT_EVENT;
    public static final ActionState DEFAULT_PRE_STATE;
    public final ActionState cur_state;
    public final ByteString data;
    public final ActionEvent event;
    public final ActionState pre_state;
    private static final long serialVersionUID;

    static {
        ActionStateChangeInformation.ADAPTER = new ProtoAdapter_ActionStateChangeInformation();
        ActionStateChangeInformation.DEFAULT_PRE_STATE = ActionState.ActionStateUnknown;
        ActionStateChangeInformation.DEFAULT_CUR_STATE = ActionState.ActionStateUnknown;
        ActionStateChangeInformation.DEFAULT_EVENT = ActionEvent.ActionEventInitialized;
        ActionStateChangeInformation.DEFAULT_DATA = ByteString.EMPTY;
    }

    public ActionStateChangeInformation(ActionState actionState0, ActionState actionState1, ActionEvent actionEvent0, ByteString byteString0) {
    }

    public ActionStateChangeInformation(ActionState actionState0, ActionState actionState1, ActionEvent actionEvent0, ByteString byteString0, ByteString byteString1) {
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

