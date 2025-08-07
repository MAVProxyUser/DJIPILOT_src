package dji.pilot.flyforbid.update.state;

import android.os.Message;
import dji.pilot.flyforbid.InnerToolFlyfrbDataManager.FlyfrbMachineStateForInner;
import dji.pilot.flyforbid.InnerToolFlyfrbDataManager;
import dji.tools.sm.State;
import java.util.ArrayList;
import java.util.Map;

public class FlyforbidUpdateBaseState extends State {
    private final String TAG;
    private ArrayList jzD;
    private StateMachineDecorator lxE;
    private Map mStateTransmMap;

    public FlyforbidUpdateBaseState(StateMachineDecorator stateMachineDecorator0, ArrayList arrayList0) {
    }

    public void addStateTransmission(int v, State state0) {
    }

    @Override  // dji.tools.sm.State
    public void enter() {
        super.enter();
        InnerToolFlyfrbDataManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlyfrbMachineStateForInner(this.lxE, this));
        ArrayList arrayList0 = this.jzD;
        if(arrayList0 != null) {
            for(Object object0: arrayList0) {
                ((Callback)object0).onStateChange(this);
            }
        }
    }

    @Override  // dji.tools.sm.State
    public void exit() {
    }

    @Override  // dji.tools.sm.State
    public boolean processMessage(Message message0) {
    }
}

