package dji.pilot.flyforbid.update.state;

import android.os.Looper;
import android.os.Message;
import com.dji.mapkit.core.models.DJILatLng;
import dji.pilot.flyforbid.FlyforbidDataUpdateManager;
import dji.pilot.flyforbid.FlyfrbDataSender.FrbDataSentListener;
import dji.pilot.flyunlimit.interfaces.FlyforbidDataUpdateBaseCallback;
import java.lang.ref.WeakReference;

public class FlyforbidUpdateStateMachine extends StateMachineDecorator {
    class StateComplete extends FlyforbidUpdateBaseState {
        final FlyforbidUpdateStateMachine lxO;

        public StateComplete(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {
        }
    }

    class StateDownload extends FlyforbidUpdateBaseState {
        final FlyforbidUpdateStateMachine lxO;

        public StateDownload(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {

            class dji.pilot.flyforbid.update.state.FlyforbidUpdateStateMachine.StateDownload.1 implements FlyforbidDataUpdateBaseCallback {
                final StateDownload lxP;

                dji.pilot.flyforbid.update.state.FlyforbidUpdateStateMachine.StateDownload.1(StateDownload flyforbidUpdateStateMachine$StateDownload0) {
                }

                @Override  // dji.pilot.flyunlimit.interfaces.FlyforbidDataUpdateBaseCallback
                public void GU() {
                }

                @Override  // dji.pilot.flyunlimit.interfaces.FlyforbidDataUpdateBaseCallback
                public void onSuccess() {
                }
            }

        }
    }

    class StateDownloadFail extends StateFail {
        final FlyforbidUpdateStateMachine lxO;

        public StateDownloadFail(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateStateMachine$StateFail
        public boolean processMessage(Message message0) {
        }
    }

    class StateFail extends FlyforbidUpdateBaseState {
        final FlyforbidUpdateStateMachine lxO;

        public StateFail(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public boolean processMessage(Message message0) {
        }
    }

    class StateReady extends FlyforbidUpdateBaseState {
        final FlyforbidUpdateStateMachine lxO;

        public StateReady(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public boolean processMessage(Message message0) {
        }
    }

    class StateSendData extends FlyforbidUpdateBaseState {
        final FlyforbidUpdateStateMachine lxO;

        public StateSendData(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {
            super.enter();
            FlyforbidDataUpdateManager flyforbidDataUpdateManager0 = (FlyforbidDataUpdateManager)FlyforbidUpdateStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lxO).get();
            if(flyforbidDataUpdateManager0 == null) {
                return;
            }
            this.lxO.sendMessageDelayed(FlyforbidUpdateStateMachine.lxK, 10000L);
            flyforbidDataUpdateManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FrbDataSentListener() {
                final StateSendData lxQ;

                @Override  // dji.pilot.flyforbid.FlyfrbDataSender$FrbDataSentListener
                public void onFailure() {
                }

                @Override  // dji.pilot.flyforbid.FlyfrbDataSender$FrbDataSentListener
                public void onSuccess() {
                }
            });
        }
    }

    class StateSendDataFail extends StateFail {
        final FlyforbidUpdateStateMachine lxO;

        public StateSendDataFail(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateStateMachine$StateFail
        public boolean processMessage(Message message0) {
        }
    }

    public static int iZA;
    private WeakReference lxF;
    private FlyforbidUpdateBaseState lxG;
    private static final int lxH;
    public static int lxI;
    public static int lxJ;
    public static int lxK;
    public static int lxL;
    public static int lxM;
    public static int lxN;
    private DJILatLng mCurProcessPos;

    static {
    }

    public FlyforbidUpdateStateMachine(String s, Looper looper0, FlyforbidDataUpdateManager flyforbidDataUpdateManager0) {
    }

    static FlyforbidUpdateBaseState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0) {
    }

    static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0) {
    }

    static WeakReference Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0) {
    }

    static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, DJILatLng dJILatLng0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidUpdateStateMachine flyforbidUpdateStateMachine0, int v) {
    }

    private boolean showOperationContinue() {
        return (this.mCurProcessPos.isAvailable()) && this.lxF.get() != null;
    }
}

