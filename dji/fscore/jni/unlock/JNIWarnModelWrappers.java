package dji.fscore.jni.unlock;

import dji.flysafe.CDLWarningEventType;
import dji.flysafe.LimitArea;
import dji.flysafe.ShowCDLWarningContext;
import dji.flysafe.ShowTipsContext;
import dji.flysafe.ShowWarningContext;
import dji.fscore.jni.util.ProtobufHelper;
import dji.midware.data.forbid.model.FlyfrbAreaJniElement;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.pilot.flyforbid.FlyfrbTipEventManager.NewFlyFrbUIAction;
import java.util.List;

public class JNIWarnModelWrappers {
    public static class ShowCDLWarningWrapper {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class CDLEventType extends Enum {
            private static final CDLEventType[] $VALUES;
            public static final enum CDLEventType IN_AUTH_AREA_WITH_LICENSE;
            public static final enum CDLEventType NORMAL;

            static {
            }

            private CDLEventType(String s, int v) {
            }

            public static CDLEventType convertFromJniType(CDLWarningEventType cDLWarningEventType0) {
                return cDLWarningEventType0 == CDLWarningEventType.InAuthAreaWithLicense ? CDLEventType.IN_AUTH_AREA_WITH_LICENSE : CDLEventType.NORMAL;
            }

            public static CDLEventType valueOf(String s) {
            }

            public static CDLEventType[] values() {
            }
        }

        public int limitHeight;
        public int mCDTime;
        public CDLEventType mEventType;
        public List mWarnElements;
        public CDLWarningEventType type;

        public static ShowCDLWarningWrapper convertFromJniModel(ShowCDLWarningContext showCDLWarningContext0) {
        }
    }

    public static class ShowTipsWrapper {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class NormalTipsType extends Enum {
            private static final NormalTipsType[] $VALUES;
            public static final enum NormalTipsType CollisionWithAuthAreaWithoutLicense;
            public static final enum NormalTipsType CollisionWithGoHomeMode;
            public static final enum NormalTipsType CollisionWithLimitArea;
            public static final enum NormalTipsType CollisionWithLimitHeightArea;
            public static final enum NormalTipsType CollisionWithSmartMode;
            public static final enum NormalTipsType CollisionWithSpecialUnlockArea;
            public static final enum NormalTipsType OTHER;
            public static final enum NormalTipsType TakeOffUnderLimitHeightArea;
            public static final enum NormalTipsType TakeOffUnderWarningArea;
            public static final enum NormalTipsType TakeOffWithLimitHeightWithoutGPS;
            private static volatile NormalTipsType[] sValues;
            private final int value;

            static {
            }

            private NormalTipsType(String s, int v, int v1) {
                super(s, v);
                this.value = v1;
            }

            public static NormalTipsType fromValue(int v) {
            }

            public int getValue() {
            }

            public static NormalTipsType valueOf(String s) {
            }

            public static NormalTipsType[] values() {
            }
        }

        public int mLimitHeight;
        public NormalTipsType mTipsType;
        public List mWarnElements;

        public static ShowTipsWrapper convertFromJniModel(ShowTipsContext showTipsContext0) {
        }
    }

    public static class ShowWarningWrapper {
        public int mLimitHeight;
        public NewFlyFrbUIAction mWarnActionType;
        public List mWarnElements;

        public static ShowWarningWrapper convertFromJniModel(ShowWarningContext showWarningContext0) {
            ShowWarningWrapper jNIWarnModelWrappers$ShowWarningWrapper0 = new ShowWarningWrapper();
            if(showWarningContext0.type == null) {
                jNIWarnModelWrappers$ShowWarningWrapper0.mWarnActionType = NewFlyFrbUIAction.ofValue(0);
                NFZLogUtil.savedLOGD("JNI warning wrappers-protoBuf warning context type null!!!");
            }
            else {
                jNIWarnModelWrappers$ShowWarningWrapper0.mWarnActionType = NewFlyFrbUIAction.ofValue(showWarningContext0.type.getValue());
                NFZLogUtil.savedLOGD(("JNI warning wrappers-protoBuf warning type: " + showWarningContext0.type.getValue() + " translated type: " + jNIWarnModelWrappers$ShowWarningWrapper0.mWarnActionType));
            }
            jNIWarnModelWrappers$ShowWarningWrapper0.mLimitHeight = (int)ProtobufHelper.toDouble(showWarningContext0.limitHeight);
            NFZLogUtil.savedLOGD(("JNI warning wrappers-translated limit height: " + jNIWarnModelWrappers$ShowWarningWrapper0.mLimitHeight));
            if(showWarningContext0.areas != null) {
                NFZLogUtil.savedLOGD(("JNI warning wrappers-limit areas size: " + showWarningContext0.areas.size()));
                for(Object object0: showWarningContext0.areas) {
                    jNIWarnModelWrappers$ShowWarningWrapper0.mWarnElements.add(FlyfrbAreaJniElement.convertFromProtobuf(((LimitArea)object0)));
                }
            }
            return jNIWarnModelWrappers$ShowWarningWrapper0;
        }
    }

    private static final String TAG;

}

