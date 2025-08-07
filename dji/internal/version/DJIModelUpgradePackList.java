package dji.internal.version;

import dji.midware.data.config.P3.ProductType;
import java.util.ArrayList;

public class DJIModelUpgradePackList {
    public static class DJIUpgradeAnnouncement {
        public String en;
        public String guid;
        public String jp;
        public String zh;

    }

    public static class DJIUpgradeAppVersion {
        public String android;
        public int significant1;

    }

    public static class DJIUpgradeDevice {
        public int isLock;
        public String name;
        public String version;

    }

    public static class DJIUpgradePack {
        public int android_ignore;
        public long date;
        public String m0100;
        public String m0101;
        public String m0104;
        public String m0106;
        public String m0305;
        public String m0306;
        public String m0400;
        public String m0401;
        public String m0402;
        public String m0403;
        public String m0407;
        public String m0500;
        public String m0700;
        public String m0800;
        public String m0801;
        public String m0807;
        public String m0900;
        public String m1100;
        public String m1101;
        public String m1102;
        public String m1103;
        public String m1104;
        public String m1105;
        public String m1106;
        public String m1200;
        public String m1201;
        public String m1202;
        public String m1203;
        public String m1204;
        public String m1205;
        public String m1300;
        public String m1301;
        public String m1400;
        public String m1401;
        public String m1405;
        public String m1500;
        public String m1501;
        public String m1600;
        public String m1601;
        public String m1700;
        public String m1701;
        public String m1900;
        public String m2000;
        public String m2001;
        public String m2002;
        public String m2500;
        public String m2501;
        public String m2601;
        public String m2700;
        public String m2900;
        public String packurl;
        public int priority;
        public String rc1url;
        public String rcurl;
        public String rcversion;
        public ReleaseNote release_note;
        public String version;

        public static int getFlag(String s) {
        }

        public static String getVersion(String s) {
        }
    }

    public static class ReleaseNote {
        public String cn;
        public String en;

    }

    public DJIUpgradeAnnouncement announcement;
    public DJIUpgradeAnnouncement announcementAndroid;
    public DJIUpgradeAppVersion application;
    public ArrayList versionlist;
    public ArrayList versionlistHG300;
    public ArrayList versionlistHG301;
    public ArrayList versionlistc;
    public ArrayList versionlistcv600;
    public ArrayList versionlisthg;
    public ArrayList versionlisthgX5;
    public ArrayList versionlisthgX5R;
    public ArrayList versionlistlb2;
    public ArrayList versionlistm100;
    public ArrayList versionlistm600;
    public ArrayList versionlistm600pro;
    public ArrayList versionlistp4a;
    public ArrayList versionlistp4p;
    public ArrayList versionlists;
    public ArrayList versionlistx;
    public ArrayList versionlistx5;
    public ArrayList versionlistx5r;
    public ArrayList versionlistxt;
    public ArrayList versionlistz3;

    public ArrayList getVersionList(ProductType productType0) {
    }

    class dji.internal.version.DJIModelUpgradePackList.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$ProductType;

        static {
        }
    }

}

