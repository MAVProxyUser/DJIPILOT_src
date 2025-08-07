package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataEyeSetQuickMovieParams extends DataBase implements DJIDataSyncListener {
    public static class ActionParam {
        public ActionParamIndex krM;
        public Number krN;

        public ActionParam(ActionParamIndex dataEyeSetQuickMovieParams$ActionParamIndex0) {
        }

        public ActionParam(ActionParamIndex dataEyeSetQuickMovieParams$ActionParamIndex0, Number number0) {
            this.krM = dataEyeSetQuickMovieParams$ActionParamIndex0;
            this.krN = number0;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActionParamIndex extends Enum {
        public static final enum ActionParamIndex ACTION_TYPE;
        public static final enum ActionParamIndex DISTANCE;
        public static final enum ActionParamIndex END_OF_PARAMS;
        public static final enum ActionParamIndex IS_START;
        public static final enum ActionParamIndex PROGRESS;
        public static final enum ActionParamIndex TIME;
        public static final enum ActionParamIndex VELOCITY_X;
        public static final enum ActionParamIndex VELOCITY_Y;
        public static final enum ActionParamIndex VELOCITY_Z;
        private static final ActionParamIndex[] krO;
        private int size;
        private int value;

        static {
        }

        private ActionParamIndex(String s, int v, int v1, int v2) {
            super(s, v);
            this.value = v1;
            this.size = v2;
        }

        public static ActionParamIndex find(int v) {
        }

        public int getSize() {
        }

        public static int getTotalPackageSize() {
            ActionParamIndex[] arr_dataEyeSetQuickMovieParams$ActionParamIndex = ActionParamIndex.values();
            int v1 = 0;
            for(int v = 0; v < arr_dataEyeSetQuickMovieParams$ActionParamIndex.length; ++v) {
                v1 = v1 + 2 + arr_dataEyeSetQuickMovieParams$ActionParamIndex[v].getSize();
            }
            return v1;
        }

        public int getValue() {
            return this.value;
        }

        public static ActionParamIndex valueOf(String s) {
        }

        public static ActionParamIndex[] values() {
        }
    }

    public interface ActionType {
        public static final int CIRCLE;
        public static final int NONE;
        public static final int krP;
        public static final int krQ;
        public static final int krR;
        public static final int krS;
        public static final int krT;
        public static final int krU;

    }

    public interface FailedReason {
        public static final int FAILED;
        public static final int NONE;
        public static final int UNKNOWN;

    }

    public static class FailedReasonStruct {
        public int index;
        public int reason;

        public FailedReasonStruct() {
        }

        public FailedReasonStruct(int v, int v1) {
        }
    }

    private static final int krJ;
    private static DataEyeSetQuickMovieParams krK;
    private ArrayList krL;

    public DataEyeSetQuickMovieParams Wwwwwww(ArrayList arrayList0) {
        this.krL = arrayList0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public ArrayList dtA() {
    }

    public static DataEyeSetQuickMovieParams getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

