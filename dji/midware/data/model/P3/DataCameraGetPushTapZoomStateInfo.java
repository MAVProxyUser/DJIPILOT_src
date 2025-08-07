package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushTapZoomStateInfo extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WorkingState extends Enum {
        private static final WorkingState[] $VALUES;
        public static final enum WorkingState IDLE;
        public static final enum WorkingState Unknown;
        public static final enum WorkingState ZOOM_IN;
        public static final enum WorkingState ZOOM_LIMITED;
        public static final enum WorkingState ZOOM_OUT;
        private int value;

        static {
            WorkingState.IDLE = new WorkingState("IDLE", 0, 0);
            WorkingState.ZOOM_IN = new WorkingState("ZOOM_IN", 1, 1);
            WorkingState.ZOOM_OUT = new WorkingState("ZOOM_OUT", 2, 2);
            WorkingState.ZOOM_LIMITED = new WorkingState("ZOOM_LIMITED", 3, 3);
            WorkingState.Unknown = new WorkingState("Unknown", 4, 0xFF);
            WorkingState.$VALUES = new WorkingState[]{WorkingState.IDLE, WorkingState.ZOOM_IN, WorkingState.ZOOM_OUT, WorkingState.ZOOM_LIMITED, WorkingState.Unknown};
        }

        private WorkingState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static WorkingState find(int v) {
        }

        public int value() {
        }

        public static WorkingState valueOf(String s) {
        }

        public static WorkingState[] values() {
        }
    }

    private static DataCameraGetPushTapZoomStateInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getGimbalState() {
    }

    public static DataCameraGetPushTapZoomStateInfo getInstance() {
    }

    public int getMultiplier() {
    }

    public int getMultiplier(int v) {
    }

    public int getTapZoomState() {
    }

    public WorkingState getWorkingState() {
        return WorkingState.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }
}

