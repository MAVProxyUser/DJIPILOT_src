package dji.internal.fsm;

import android.os.Message;
import dji.tools.sm.State;
import java.util.List;
import java.util.Map;

public class MediaManagerBaseState extends State {
    private final String TAG;
    private List callback;
    private MediaManagerSMDecorator mStateMachine;
    private Map mStateTransmMap;

    public MediaManagerBaseState(MediaManagerSMDecorator mediaManagerSMDecorator0, List list0) {
    }

    public void addStateTransmission(int v, State state0) {
    }

    @Override  // dji.tools.sm.State
    public void enter() {
    }

    @Override  // dji.tools.sm.State
    public boolean processMessage(Message message0) {
    }
}

