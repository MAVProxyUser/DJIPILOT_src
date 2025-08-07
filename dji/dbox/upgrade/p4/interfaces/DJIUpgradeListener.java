package dji.dbox.upgrade.p4.interfaces;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;

public interface DJIUpgradeListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UploadFailReason extends Enum {
        public static final enum UploadFailReason Enter;
        public static final enum UploadFailReason Init;
        public static final enum UploadFailReason Pretrans;
        public static final enum UploadFailReason Quit;
        public static final enum UploadFailReason Transing;
        private static final UploadFailReason[] iWD;

        static {
        }

        private UploadFailReason(String s, int v) {
        }

        public static UploadFailReason valueOf(String s) {
        }

        public static UploadFailReason[] values() {
        }
    }

    void onCollectDeviceCfgComplete();

    void onCollectFail(String arg1);

    void onCollectProductTypeComplete();

    void onCollectProductTypeStart();

    void onCollectVersionComplete();

    void onCollectVersionStart();

    void onUpgradeComplete();

    void onUpgradeFail(DJIUpgradeCompleteReason arg1);

    void onUpgradeProgress(String arg1, int arg2);

    void onUploadComplete();

    void onUploadFail(UploadFailReason arg1, Ccode arg2);

    void onUploadProgress(int arg1);

    void onUploadStart();

    void onWaitTimeout();

    void onZipComplete();

    void onZipFail();

    void onZipProgress(int arg1);

    void onZipStart();
}

