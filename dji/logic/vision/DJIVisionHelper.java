package dji.logic.vision;

import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance.SensorType;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance;
import dji.midware.data.model.P3.DataEyeGetPushOmniAvoidance.Direction;
import dji.midware.data.model.P3.DataEyeGetPushOmniAvoidance;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIVisionHelper {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OmniVisionEvent extends Enum {
        public static final enum OmniVisionEvent OMNI_ALL_CHANGED;
        public static final enum OmniVisionEvent OMNI_BACK_CHANGED;
        public static final enum OmniVisionEvent OMNI_BOTTOM_CHANGED;
        public static final enum OmniVisionEvent OMNI_FRONT_CHANGED;
        public static final enum OmniVisionEvent OMNI_LEFT_CHANGED;
        public static final enum OmniVisionEvent OMNI_RIGHT_CHANGED;
        public static final enum OmniVisionEvent OMNI_TOP_CHANGED;
        private static final OmniVisionEvent[] jTf;

        static {
        }

        private OmniVisionEvent(String s, int v) {
        }

        public static OmniVisionEvent valueOf(String s) {
        }

        public static OmniVisionEvent[] values() {
        }
    }

    static final class SingletonHolder {
        private static final DJIVisionHelper jTg;

        static {
        }

        static DJIVisionHelper diU() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VisionEvent extends Enum {
        public static final enum VisionEvent RADAR_ALL_CHANGED;
        public static final enum VisionEvent RADAR_BACK_CHANGED;
        public static final enum VisionEvent RADAR_BOTTOM_CHANGED;
        public static final enum VisionEvent RADAR_FRONT_CHANGED;
        public static final enum VisionEvent RADAR_LEFT_CHANGED;
        public static final enum VisionEvent RADAR_RIGHT_CHANGED;
        public static final enum VisionEvent RADAR_TOP_CHANGED;
        private static final VisionEvent[] jTh;

        static {
        }

        private VisionEvent(String s, int v) {
            super(s, v);
        }

        public static VisionEvent valueOf(String s) {
        }

        public static VisionEvent[] values() {
        }
    }

    private final HashMap jTb;
    private final Map jTc;
    private final HashMap jTd;
    private final Map jTe;

    private DJIVisionHelper() {
    }

    DJIVisionHelper(dji.logic.vision.DJIVisionHelper.1 dJIVisionHelper$10) {
    }

    public DataEyeGetPushFrontAvoidance Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SensorType dataEyeGetPushFrontAvoidance$SensorType0) {
        HashMap hashMap0 = this.jTd;
        synchronized(hashMap0) {
            return (DataEyeGetPushFrontAvoidance)this.jTd.get(dataEyeGetPushFrontAvoidance$SensorType0);
        }
    }

    public DataEyeGetPushOmniAvoidance Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Direction dataEyeGetPushOmniAvoidance$Direction0) {
        Map map0 = this.jTe;
        synchronized(map0) {
            return (DataEyeGetPushOmniAvoidance)this.jTe.get(dataEyeGetPushOmniAvoidance$Direction0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushFrontAvoidance dataEyeGetPushFrontAvoidance0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushOmniAvoidance dataEyeGetPushOmniAvoidance0) {
    }

    public void destroy() {
    }

    private void diR() {
    }

    public HashMap diT() {
    }

    public static DJIVisionHelper getInstance() {
    }

    public void init() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
        if(DataCameraEvent.ConnectLose == dataCameraEvent0) {
            this.diR();
        }
    }

    class dji.logic.vision.DJIVisionHelper.1 {
    }

}

