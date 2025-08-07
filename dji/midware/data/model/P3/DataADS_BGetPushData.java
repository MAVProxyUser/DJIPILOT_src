package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.ArrayList;

public class DataADS_BGetPushData extends DataBase {
    public static class ADS_BItem {
        public String ICAOAddress;
        public float altitude;
        public String callsign;
        public float hSpeed;
        public float heading;
        public ADS_B_HeightFrom heightFrom;
        public ADS_B_InfoFrom infoFrom;
        public double latitude;
        public double longitude;
        public float vSpeed;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ADS_B_HeightFrom extends Enum {
        private static final ADS_B_HeightFrom[] $VALUES;
        public static final enum ADS_B_HeightFrom GNSS;
        public static final enum ADS_B_HeightFrom OTHER;
        public static final enum ADS_B_HeightFrom Pressure;
        private int data;

        static {
        }

        private ADS_B_HeightFrom(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ADS_B_HeightFrom find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ADS_B_HeightFrom valueOf(String s) {
        }

        public static ADS_B_HeightFrom[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ADS_B_InfoFrom extends Enum {
        private static final ADS_B_InfoFrom[] $VALUES;
        public static final enum ADS_B_InfoFrom ES1090;
        public static final enum ADS_B_InfoFrom OTHER;
        public static final enum ADS_B_InfoFrom UAT;
        private int data;

        static {
        }

        private ADS_B_InfoFrom(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ADS_B_InfoFrom find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ADS_B_InfoFrom valueOf(String s) {
        }

        public static ADS_B_InfoFrom[] values() {
        }
    }

    private ArrayList list;
    private static DataADS_BGetPushData mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataADS_BGetPushData getInstance() {
    }

    public ArrayList getList() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

