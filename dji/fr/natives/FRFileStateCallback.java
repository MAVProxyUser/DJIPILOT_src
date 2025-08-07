package dji.fr.natives;

import java.util.List;

public class FRFileStateCallback {
    public interface IOnRecordFileStateListener {
        void vd(String arg1);

        void ve(String arg1);

        void vf(String arg1);

        void vg(String arg1);
    }

    private static final String TAG;
    public static FRFileState currentState;
    private static List sStateListeners;
    public static String sfileName;

    static {
        FRFileStateCallback.TAG = FRFileStateCallback.class.getSimpleName();
        FRFileStateCallback.currentState = FRFileState.CLOSED;
    }

    private static void LOGD(String s) {
    }

    private static void LOGE(String s) {
    }

    static List access$000() {
        return FRFileStateCallback.sStateListeners;
    }

    public static void addStateListener(IOnRecordFileStateListener fRFileStateCallback$IOnRecordFileStateListener0) {
    }

    private static void invokeCallback(FRFileState fRFileState0, String s) {

        final class dji.fr.natives.FRFileStateCallback.1 implements Runnable {
            final String bcR;
            final FRFileState jew;

            dji.fr.natives.FRFileStateCallback.1(FRFileState fRFileState0, String s) {
                this.jew = fRFileState0;
                this.bcR = s;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public static void onFlightRecordEngineEventFileClosed(String s) {
    }

    public static void onFlightRecordEngineEventFileCreated(String s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("onFlightRecordEngineEventFileCreated: ");
        stringBuilder0.append(s);
        FRFileStateCallback.sfileName = s;
        FRFileStateCallback.currentState = FRFileState.CREATED;
        FRFileStateCallback.invokeCallback(FRFileStateCallback.currentState, s);
    }

    public static void onFlightRecordEngineEventFileResumed(String s) {
    }

    public static void onFlightRecordEngineEventFileSuspended(String s) {
    }

    public static void removeStateListener(IOnRecordFileStateListener fRFileStateCallback$IOnRecordFileStateListener0) {
        if(fRFileStateCallback$IOnRecordFileStateListener0 != null && (FRFileStateCallback.sStateListeners != null && (FRFileStateCallback.sStateListeners.contains(fRFileStateCallback$IOnRecordFileStateListener0)))) {
            FRFileStateCallback.sStateListeners.remove(fRFileStateCallback$IOnRecordFileStateListener0);
        }
    }

    class dji.fr.natives.FRFileStateCallback.2 {
        static final int[] jex;

        static {
            dji.fr.natives.FRFileStateCallback.2.jex = new int[FRFileState.values().length];
            try {
                dji.fr.natives.FRFileStateCallback.2.jex[FRFileState.CREATED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.fr.natives.FRFileStateCallback.2.jex[FRFileState.RESUMED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.fr.natives.FRFileStateCallback.2.jex[FRFileState.SUSPENDED.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.fr.natives.FRFileStateCallback.2.jex[FRFileState.CLOSED.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

