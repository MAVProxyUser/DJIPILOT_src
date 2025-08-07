package dji.pilot.flyforbid.update.state;

import android.os.Looper;
import dji.tools.sm.IState;
import dji.tools.sm.StateMachine;
import java.util.ArrayList;

public class StateMachineDecorator extends StateMachine {
    public interface Callback {
        void onStateChange(IState arg1);
    }

    protected ArrayList lyC;

    protected StateMachineDecorator(String s) {
    }

    protected StateMachineDecorator(String s, Looper looper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback stateMachineDecorator$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback stateMachineDecorator$Callback0) {
        this.lyC.add(stateMachineDecorator$Callback0);
    }

    public void transitionDecorator(IState iState0) {
    }
}

