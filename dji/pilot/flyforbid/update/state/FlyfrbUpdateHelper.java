package dji.pilot.flyforbid.update.state;

import dji.flysafe.SupervisorRecordContext;
import dji.fscore.jni.util.ProtobufHelper;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.pilot.flyforbid.FlyforbidEventManager.ResetTfrFetchCondition;

public class FlyfrbUpdateHelper {
    public static class FlyfrbDebugInfo {
        public long lyw;
        public String lyx;
        public String lyy;
        public int lyz;

        public FlyfrbDebugInfo Sr(int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SupervisorRecordContext supervisorRecordContext0) {
            this.lyw = (long)ProtobufHelper.toInt(supervisorRecordContext0.tfr_update_state);
            NFZLogUtil.LOGD(("supervisor mTFRUploadStep: " + this.lyw));
            if(supervisorRecordContext0.app_dynamic_db_uuid != null) {
                this.lyx = supervisorRecordContext0.app_dynamic_db_uuid;
                NFZLogUtil.LOGD(("supervisor mAppDynamicDbUuid: " + this.lyx));
            }
            if(supervisorRecordContext0.dji_flight_dynamic_db_uuid != null) {
                this.lyy = supervisorRecordContext0.dji_flight_dynamic_db_uuid;
                NFZLogUtil.LOGD(("supervisor mFlightDynamicDBUid: " + this.lyy));
            }
            this.lyz = ProtobufHelper.toInt(supervisorRecordContext0.upload_number);
            NFZLogUtil.LOGD(("supervisor mUploadNum: " + this.lyz));
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbDebugInfo flyfrbUpdateHelper$FlyfrbDebugInfo0) {
        }

        public void reset() {
        }

        public FlyfrbDebugInfo zO(String s) {
        }

        public FlyfrbDebugInfo zP(String s) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlyfrbUpdateDebugUploadStep extends Enum {
        public static final enum FlyfrbUpdateDebugUploadStep OTHER;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_ONE_DOWNLOAD_FAIL;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_ONE_DOWNLOAD_STARTED;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_ONE_DOWNLOAD_SUCCESS;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_ONE_FETCH_FAIL;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_ONE_FETCH_SUCCESS;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_ONE_UPLOAD_FAIL;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_ONE_UPLOAD_SUCCESS;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_THREE_FETCH_FAIL;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_THREE_FETCH_STARTED;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_THREE_FETCH_SUCCESS;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_THREE_UPLOAD_FAIL;
        public static final enum FlyfrbUpdateDebugUploadStep STAGE_THREE_UPLOAD_SUCCESS;
        private static volatile FlyfrbUpdateDebugUploadStep[] lyA;
        private static final FlyfrbUpdateDebugUploadStep[] lyB;
        private int value;

        static {
        }

        private FlyfrbUpdateDebugUploadStep(String s, int v, int v1) {
        }

        public int getValue() {
        }

        public static FlyfrbUpdateDebugUploadStep ofValue(int v) {
        }

        public static FlyfrbUpdateDebugUploadStep valueOf(String s) {
        }

        public static FlyfrbUpdateDebugUploadStep[] values() {
        }
    }

    private static int lyv;

    static {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResetTfrFetchCondition flyforbidEventManager$ResetTfrFetchCondition0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3, long v) {
    }

    public static boolean dLA() {
    }

    public static int dLB() {
    }
}

