package dji.pilot.flyforbid.update.state;

import android.os.Looper;
import android.os.Message;
import com.dji.mapkit.core.models.DJILatLng;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.data.manager.P3.ServiceManager;
import dji.pilot.flyforbid.FlyfrbPolygonDataUpdateManager;
import dji.pilot.flyunlimit.interfaces.FlyforbidDataUpdateBaseCallback;
import dji.pilot.flyunlimit.interfaces.PolygonUpdateCmpUuidCallback;
import java.lang.ref.WeakReference;

public class FlyfrbPolygonUpdateStateMachine extends StateMachineDecorator {
    class StateFetchCmpltWait extends StateFlowFail {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateFetchCmpltWait(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }
    }

    class StateFlowComplete extends FlyforbidUpdateBaseState {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateFlowComplete(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public boolean processMessage(Message message0) {
            if(message0.what == FlyfrbPolygonUpdateStateMachine.iZA) {
                FlyforbidUpdateBaseState flyforbidUpdateBaseState0 = FlyfrbPolygonUpdateStateMachine.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lyr);
                this.lyr.transitionTo(flyforbidUpdateBaseState0);
                return true;
            }
            return super.processMessage(message0);
        }
    }

    class StateFlowFail extends FlyforbidUpdateBaseState {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateFlowFail(StateMachineDecorator stateMachineDecorator0) {
            super(stateMachineDecorator0, flyfrbPolygonUpdateStateMachine0.lyC);
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public boolean processMessage(Message message0) {
        }
    }

    class StateJudgeFetchServer extends FlyforbidUpdateBaseState {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateJudgeFetchServer(StateMachineDecorator stateMachineDecorator0) {
            super(stateMachineDecorator0, flyfrbPolygonUpdateStateMachine0.lyC);
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {
        }
    }

    class StateReady extends FlyforbidUpdateBaseState {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateReady(StateMachineDecorator stateMachineDecorator0) {
            super(stateMachineDecorator0, flyfrbPolygonUpdateStateMachine0.lyC);
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public boolean processMessage(Message message0) {
            if(message0.what == FlyfrbPolygonUpdateStateMachine.lxI) {
                DJILatLng dJILatLng0 = FlyforbidUtils.convertMsgObjToLatLng(message0.obj);
                FlyfrbPolygonUpdateStateMachine.this.mCurProcessPos = dJILatLng0;
            }
            return super.processMessage(message0);
        }
    }

    class StateRemoteUpload extends FlyforbidUpdateBaseState {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateRemoteUpload(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {

            class dji.pilot.flyforbid.update.state.FlyfrbPolygonUpdateStateMachine.StateRemoteUpload.1 implements FlyforbidDataUpdateBaseCallback {
                final StateRemoteUpload lys;

                dji.pilot.flyforbid.update.state.FlyfrbPolygonUpdateStateMachine.StateRemoteUpload.1(StateRemoteUpload flyfrbPolygonUpdateStateMachine$StateRemoteUpload0) {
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

    class StateRemoteUuidGet extends FlyforbidUpdateBaseState {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateRemoteUuidGet(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {
            super.enter();
            if(!this.lyr.showOperationContinue()) {
                return;
            }
            if(!ServiceManager.getInstance().isRemoteOK()) {
                this.lyr.sendMessage(FlyfrbPolygonUpdateStateMachine.lyh);
                return;
            }
            FlyfrbPolygonDataUpdateManager flyfrbPolygonDataUpdateManager0 = (FlyfrbPolygonDataUpdateManager)this.lyr.lxF.get();
            if(flyfrbPolygonDataUpdateManager0 == null) {
                return;
            }
            flyfrbPolygonDataUpdateManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PolygonUpdateCmpUuidCallback() {
                final StateRemoteUuidGet lyt;

                @Override  // dji.pilot.flyunlimit.interfaces.FlyforbidDataUpdateBaseCallback
                public void GU() {
                }

                @Override  // dji.pilot.flyunlimit.interfaces.PolygonUpdateCmpUuidCallback
                public void dLy() {
                }

                @Override  // dji.pilot.flyunlimit.interfaces.PolygonUpdateCmpUuidCallback
                public void dLz() {
                    this.lyt.lyr.sendMessage(FlyfrbPolygonUpdateStateMachine.lyi);
                }

                @Override  // dji.pilot.flyunlimit.interfaces.FlyforbidDataUpdateBaseCallback
                public void onSuccess() {
                }
            });
        }
    }

    class StateServerFetch extends FlyforbidUpdateBaseState {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateServerFetch(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public void enter() {

            class dji.pilot.flyforbid.update.state.FlyfrbPolygonUpdateStateMachine.StateServerFetch.1 implements FlyforbidDataUpdateBaseCallback {
                final StateServerFetch lyu;

                dji.pilot.flyforbid.update.state.FlyfrbPolygonUpdateStateMachine.StateServerFetch.1(StateServerFetch flyfrbPolygonUpdateStateMachine$StateServerFetch0) {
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

    class StateServerFetchFail extends FlyforbidUpdateBaseState {
        final FlyfrbPolygonUpdateStateMachine lyr;

        public StateServerFetchFail(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0, StateMachineDecorator stateMachineDecorator0) {
        }

        @Override  // dji.pilot.flyforbid.update.state.FlyforbidUpdateBaseState
        public boolean processMessage(Message message0) {
        }
    }

    public static int iZA;
    private WeakReference lxF;
    private FlyforbidUpdateBaseState lxG;
    public static int lxI;
    public static int lya;
    public static int lyb;
    public static int lyc;
    public static int lyd;
    public static int lye;
    public static int lyf;
    public static int lyg;
    public static int lyh;
    public static int lyi;
    private FlyforbidUpdateBaseState lyj;
    private FlyforbidUpdateBaseState lyk;
    private FlyforbidUpdateBaseState lyl;
    private FlyforbidUpdateBaseState lym;
    private FlyforbidUpdateBaseState lyn;
    private FlyforbidUpdateBaseState lyo;
    private FlyforbidUpdateBaseState lyp;
    private FlyforbidUpdateBaseState lyq;
    private DJILatLng mCurProcessPos;

    static {
    }

    public FlyfrbPolygonUpdateStateMachine(String s, Looper looper0, FlyfrbPolygonDataUpdateManager flyfrbPolygonDataUpdateManager0) {
    }

    static FlyforbidUpdateBaseState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0) {
    }

    static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbPolygonUpdateStateMachine flyfrbPolygonUpdateStateMachine0) {
    }

    private boolean showOperationContinue() {
        return (this.mCurProcessPos.isAvailable()) && this.lxF.get() != null;
    }
}

