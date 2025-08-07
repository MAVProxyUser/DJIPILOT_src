package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGimbalGetPushTutorialStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TutorialStatus extends Enum {
        private static final TutorialStatus[] $VALUES;
        public static final enum TutorialStatus OTHER;
        public static final enum TutorialStatus STEP_APP_CONTROL;
        public static final enum TutorialStatus STEP_FINISH;
        public static final enum TutorialStatus STEP_FOLLOW;
        public static final enum TutorialStatus STEP_HOLD_GIMBAL_UPRIGHT;
        public static final enum TutorialStatus STEP_LOCK_DIRECTION;
        public static final enum TutorialStatus STEP_PUSH;
        public static final enum TutorialStatus STEP_RECENTER;
        public static final enum TutorialStatus STEP_SELFIE;
        public static final enum TutorialStatus STEP_START;
        public static final enum TutorialStatus STEP_STICK;
        public static final enum TutorialStatus STEP_UNLOCK_GIMBAL;
        private int data;

        static {
        }

        private TutorialStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TutorialStatus find(int v) {
            TutorialStatus dataGimbalGetPushTutorialStatus$TutorialStatus0 = TutorialStatus.STEP_FINISH;
            for(int v1 = 0; v1 < TutorialStatus.values().length; ++v1) {
                if(TutorialStatus.values()[v1]._equals(v)) {
                    return TutorialStatus.values()[v1];
                }
            }
            return dataGimbalGetPushTutorialStatus$TutorialStatus0;
        }

        public int value() {
        }

        public static TutorialStatus valueOf(String s) {
        }

        public static TutorialStatus[] values() {
        }
    }

    private static DataGimbalGetPushTutorialStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public TutorialStatus getCurStep() {
    }

    public static DataGimbalGetPushTutorialStatus getInstance() {
        DataGimbalGetPushTutorialStatus dataGimbalGetPushTutorialStatus0;
        Class class0 = DataGimbalGetPushTutorialStatus.class;
        synchronized(class0) {
            if(DataGimbalGetPushTutorialStatus.instance == null) {
                DataGimbalGetPushTutorialStatus.instance = new DataGimbalGetPushTutorialStatus();
            }
            dataGimbalGetPushTutorialStatus0 = DataGimbalGetPushTutorialStatus.instance;
        }
        return dataGimbalGetPushTutorialStatus0;
    }

    public int getIsAppControlFinish() {
    }

    public int getIsFollowFinish() {
    }

    public int getIsHandlePushFinish() {
    }

    public int getIsLockDirectionFinish() {
        return ((int)(((Integer)this.get(1, 4, Integer.class)))) >> 4 & 1;
    }

    public int getIsRecentFinish() {
    }

    public int getIsSelfieFinish() {
    }

    public int getIsStickFinish() {
    }

    public int getIsUnlock() {
    }

    public int getIsUpright() {
    }

    public boolean getStepStatus(TutorialStatus dataGimbalGetPushTutorialStatus$TutorialStatus0) {
    }
}

