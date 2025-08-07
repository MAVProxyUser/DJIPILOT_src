package dji.pilot.flyforbid.update.state;

import android.os.Looper;
import android.os.Message;
import dji.pilot.flyforbid.FlyfrbDataSender.FrbDataSentListener;
import dji.pilot.flyforbid.FlyfrbDataSender;
import java.lang.ref.WeakReference;

public class FlyfrbDataSendStateMachine extends StateMachineDecorator {
    class StateCanRecovery extends FlyforbidUpdateBaseState {
        final FlyfrbDataSendStateMachine lxX;

        public StateCanRecovery(FlyfrbDataSendStateMachine flyfrbDataSendStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public boolean processMessage(Message message0) {
            if(message0.what == 4) {
                this.lxX.transitionTo(this.lxX.lxG);
            }
            return super.processMessage(message0);
        }
    }

    class StateReady extends FlyforbidUpdateBaseState {
        final FlyfrbDataSendStateMachine lxX;

        public StateReady(StateMachineDecorator stateMachineDecorator0) {
            super(stateMachineDecorator0, flyfrbDataSendStateMachine0.lyC);
        }
    }

    class StateSendData extends StateCanRecovery {
        final FlyfrbDataSendStateMachine lxX;

        public StateSendData(FlyfrbDataSendStateMachine flyfrbDataSendStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {

            class dji.pilot.flyforbid.update.state.FlyfrbDataSendStateMachine.StateSendData.1 implements FrbDataSentListener {
                final FlyfrbDataSender lxY;
                final StateSendData lxZ;

                dji.pilot.flyforbid.update.state.FlyfrbDataSendStateMachine.StateSendData.1(StateSendData flyfrbDataSendStateMachine$StateSendData0, FlyfrbDataSender flyfrbDataSender0) {
                }

                @Override  // dji.pilot.flyforbid.FlyfrbDataSender$FrbDataSentListener
                public void onFailure() {
                }

                @Override  // dji.pilot.flyforbid.FlyfrbDataSender$FrbDataSentListener
                public void onSuccess() {
                }
            }

        }
    }

    class StateSendDataFail extends StateCanRecovery {
        final FlyfrbDataSendStateMachine lxX;

        public StateSendDataFail(FlyfrbDataSendStateMachine flyfrbDataSendStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {
        }
    }

    FlyforbidUpdateBaseState lxG;
    public static final int lxR;
    public static final int lxS;
    public static final int lxT;
    public static final int lxU;
    public static final int lxV;
    private WeakReference lxW;

    public FlyfrbDataSendStateMachine(String s, Looper looper0, FlyfrbDataSender flyfrbDataSender0) {
        super(s, looper0);
        this.lxG = new StateReady(this, this);
        this.lxW = new WeakReference(flyfrbDataSender0);
        StateSendData flyfrbDataSendStateMachine$StateSendData0 = new StateSendData(this, this);
        StateSendDataFail flyfrbDataSendStateMachine$StateSendDataFail0 = new StateSendDataFail(this, this);
        this.lxG.addStateTransmission(0, flyfrbDataSendStateMachine$StateSendData0);
        flyfrbDataSendStateMachine$StateSendData0.addStateTransmission(1, this.lxG);
        flyfrbDataSendStateMachine$StateSendData0.addStateTransmission(2, flyfrbDataSendStateMachine$StateSendDataFail0);
        flyfrbDataSendStateMachine$StateSendDataFail0.addStateTransmission(3, flyfrbDataSendStateMachine$StateSendData0);
        this.addState(this.lxG);
        this.setInitialState(this.lxG);
        this.addState(flyfrbDataSendStateMachine$StateSendData0);
        this.addState(flyfrbDataSendStateMachine$StateSendDataFail0);
    }

    static WeakReference Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbDataSendStateMachine flyfrbDataSendStateMachine0) {
    }
}

