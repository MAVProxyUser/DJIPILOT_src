package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataPayloadAppSystemInfoNotify extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AppLanguage extends Enum {
        public static final enum AppLanguage ENGLISH;
        public static final enum AppLanguage FRENCH;
        public static final enum AppLanguage JAPANESE;
        public static final enum AppLanguage SIMPLIFIED_CHINESE;
        public static final enum AppLanguage UNKNOWN;
        private static volatile AppLanguage[] kAG;
        private static final AppLanguage[] kAH;
        private final String language;
        private final int value;

        static {
        }

        private AppLanguage(String s, int v, int v1, String s1) {
        }

        public static AppLanguage fromValue(int v) {
        }

        public static AppLanguage fromValue(String s) {
            if(AppLanguage.kAG == null) {
                AppLanguage.kAG = AppLanguage.values();
            }
            AppLanguage[] arr_dataPayloadAppSystemInfoNotify$AppLanguage = AppLanguage.kAG;
            for(int v = 0; v < arr_dataPayloadAppSystemInfoNotify$AppLanguage.length; ++v) {
                AppLanguage dataPayloadAppSystemInfoNotify$AppLanguage0 = arr_dataPayloadAppSystemInfoNotify$AppLanguage[v];
                if(dataPayloadAppSystemInfoNotify$AppLanguage0.language.equals(s)) {
                    return dataPayloadAppSystemInfoNotify$AppLanguage0;
                }
            }
            return AppLanguage.UNKNOWN;
        }

        public int getValue() {
        }

        public static AppLanguage valueOf(String s) {
        }

        public static AppLanguage[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ScreenType extends Enum {
        public static final enum ScreenType BIG;
        public static final enum ScreenType SMALL;
        public static final enum ScreenType UNKNOWN;
        private static volatile ScreenType[] kAI;
        private static final ScreenType[] kAJ;
        private final int value;

        static {
        }

        private ScreenType(String s, int v, int v1) {
        }

        public static ScreenType fromValue(int v) {
        }

        public int getValue() {
        }

        public static ScreenType valueOf(String s) {
        }

        public static ScreenType[] values() {
        }
    }

    private AppLanguage kAE;
    private ScreenType kAF;
    private int receiverType;

    public DataPayloadAppSystemInfoNotify OK(int v) {
        this.receiverType = v;
        return this;
    }

    public DataPayloadAppSystemInfoNotify Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppLanguage dataPayloadAppSystemInfoNotify$AppLanguage0) {
    }

    public DataPayloadAppSystemInfoNotify Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenType dataPayloadAppSystemInfoNotify$ScreenType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

