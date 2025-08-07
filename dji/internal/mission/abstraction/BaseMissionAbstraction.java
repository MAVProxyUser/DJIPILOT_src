package dji.internal.mission.abstraction;

import android.os.Handler;
import dji.common.error.DJIError;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.mission.MissionResultPicker;
import dji.internal.mission.fsm.FSMTempStateTimer;
import dji.internal.mission.fsm.FiniteStateMachine;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.listener.DJISetCallback;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseMissionAbstraction {
    protected final long DEFAULT_TIMEOUT_FOR_NAVIGATION;
    protected Handler handler;
    protected static final double jBX;
    private static final String jBY;
    private static final String jBZ;
    protected FiniteStateMachine jCa;
    public FSMTempStateTimer jCb;
    protected List jCc;
    protected AbstractionDataHolder jCd;
    protected CompletionCallback jCe;
    protected Runnable jCf;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, Builder abstractionDataHolder$Builder0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder arg1);

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, Builder abstractionDataHolder$Builder0) {
    }

    protected ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState[] arr_missionState) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEvent missionEvent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, Builder abstractionDataHolder$Builder0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMissionAbstraction baseMissionAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMissionAbstraction baseMissionAbstraction0, MissionState missionState0, Builder abstractionDataHolder$Builder0) {
        baseMissionAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState0, abstractionDataHolder$Builder0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState[] arr_missionState) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, Builder abstractionDataHolder$Builder0, boolean z) {
    }

    protected DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionResultPicker missionResultPicker0, MissionState missionState0, ArrayList arrayList0, double f, MissionState missionState1, Builder abstractionDataHolder$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
        return new DJIDataCallBack(missionResultPicker0, missionState0, f, missionState1, abstractionDataHolder$Builder0, arrayList0, commonCallbacks$CompletionCallback0) {
            final MissionResultPicker jCg;
            final MissionState jCh;
            final double jCi;
            final MissionState jCj;
            final Builder jCk;
            final ArrayList jCl;
            final BaseMissionAbstraction jCm;
            final CompletionCallback val$callback;

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, Builder abstractionDataHolder$Builder0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, Builder abstractionDataHolder$Builder0) {
            }

            private void bgr() {
            }

            private void dbU() {
            }

            public static void lambda$gLVV0IjEeQgqjROPStQErtztjEg(dji.internal.mission.abstraction.BaseMissionAbstraction.1 baseMissionAbstraction$10) {
            }

            public static void lambda$sQGqT8n7cfhsPEsmLGPKoiUmWnY(dji.internal.mission.abstraction.BaseMissionAbstraction.1 baseMissionAbstraction$10) {
                baseMissionAbstraction$10.bgr();
            }

            public static void lambda$vYVqU9F77lK63cXpax8TZCziteI(dji.internal.mission.abstraction.BaseMissionAbstraction.1 baseMissionAbstraction$10, MissionState missionState0, Builder abstractionDataHolder$Builder0) {
            }

            public static void lambda$vgWuvKvIWZ3hJxgpdi6jpuPoebQ(dji.internal.mission.abstraction.BaseMissionAbstraction.1 baseMissionAbstraction$10, MissionState missionState0, Builder abstractionDataHolder$Builder0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        };
    }

    protected DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionResultPicker missionResultPicker0, MissionState missionState0, ArrayList arrayList0, MissionState missionState1, Builder abstractionDataHolder$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionResultPicker0, missionState0, arrayList0, 0.5, missionState1, abstractionDataHolder$Builder0, commonCallbacks$CompletionCallback0);
    }

    protected abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState arg1, MissionEvent arg2);

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, Builder abstractionDataHolder$Builder0) {
    }

    protected abstract FiniteStateMachine dbN();

    public MissionState dbO() {
    }

    private void dbP() {
    }

    private void dbQ() {
        this.handler.postDelayed(this.jCf, 3000L);
    }

    protected CompletionCallback dbR() {
    }

    protected boolean dbS() {
    }

    protected boolean dbT() {
    }

    public void destroy() {
    }

    public void setupEnvironment(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.BaseMissionAbstraction.2 implements DJISetCallback {
            final BaseMissionAbstraction jCm;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.BaseMissionAbstraction.2(BaseMissionAbstraction baseMissionAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                if(this.jCm.dbR() != null) {
                    this.jCm.handler.removeCallbacks(this.jCm.jCf);
                }
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    class dji.internal.mission.abstraction.BaseMissionAbstraction.3 implements Runnable {
        final BaseMissionAbstraction jCm;

        dji.internal.mission.abstraction.BaseMissionAbstraction.3(BaseMissionAbstraction baseMissionAbstraction0) {
        }

        @Override
        public void run() {
        }
    }

}

