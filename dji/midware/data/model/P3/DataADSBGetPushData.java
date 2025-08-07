package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.util.BytesUtil;
import java.util.ArrayList;

public class DataADSBGetPushData extends DataBase {
    public static class ADS_BItem {
        public String ICAOAddress;
        public int NACP;
        public int NIC;
        public float altitude;
        public String callsign;
        public String debugInfo;
        public float hSpeed;
        public float heading;
        public ADS_B_HeightFrom heightFrom;
        public ADS_B_InfoFrom infoFrom;
        public boolean isCallsignUpdated;
        public boolean isIcaoUpdated;
        public boolean isNicOrNacpUpdated;
        public boolean isPosUpdated;
        public boolean isSpeedOrHeadingUpdated;
        public double latitude;
        public double longitude;
        public int timeStamp;
        public int updates;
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
            ADS_B_InfoFrom dataADSBGetPushData$ADS_B_InfoFrom0 = ADS_B_InfoFrom.OTHER;
            for(int v1 = 0; v1 < ADS_B_InfoFrom.values().length; ++v1) {
                if(ADS_B_InfoFrom.values()[v1]._equals(v)) {
                    return ADS_B_InfoFrom.values()[v1];
                }
            }
            return dataADSBGetPushData$ADS_B_InfoFrom0;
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
    private static DataADSBGetPushData mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataADSBGetPushData getInstance() {
    }

    public ArrayList getList() {
        return this.list;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
        super.setPushRecData(arr_b);
        this.list.clear();
        if(arr_b != null) {
            int v = arr_b.length / 50;
            for(int v1 = 0; v1 < v; ++v1) {
                ADS_BItem dataADSBGetPushData$ADS_BItem0 = new ADS_BItem();
                boolean z = true;
                dataADSBGetPushData$ADS_BItem0.heightFrom = ADS_B_HeightFrom.find(((int)(((Integer)this.get(v1 * 50, 1, Integer.class)))) >> 3 & 3);
                dataADSBGetPushData$ADS_BItem0.infoFrom = ADS_B_InfoFrom.find(((int)(((Integer)this.get(v1 * 50, 1, Integer.class)))) & 7);
                dataADSBGetPushData$ADS_BItem0.ICAOAddress = this.getUTF8(v1 * 50 + 1, 7);
                dataADSBGetPushData$ADS_BItem0.callsign = this.getUTF8(v1 * 50 + 8, 9).replace("_", "");
                dataADSBGetPushData$ADS_BItem0.latitude = ((double)(((int)(((Integer)this.get(v1 * 50 + 17, 4, Integer.class)))))) * 1.0 / 1000000.0;
                dataADSBGetPushData$ADS_BItem0.longitude = ((double)(((int)(((Integer)this.get(v1 * 50 + 21, 4, Integer.class)))))) * 1.0 / 1000000.0;
                dataADSBGetPushData$ADS_BItem0.altitude = (float)(((double)(((int)(((Integer)this.get(v1 * 50 + 25, 4, Integer.class)))))) * 1.0 / 1000.0);
                dataADSBGetPushData$ADS_BItem0.hSpeed = (float)(((double)(((int)(((Integer)this.get(v1 * 50 + 29, 4, Integer.class)))))) * 1.0 / 1000.0);
                dataADSBGetPushData$ADS_BItem0.vSpeed = (float)(((double)(((int)(((Integer)this.get(v1 * 50 + 33, 4, Integer.class)))))) * 1.0 / 1000.0);
                dataADSBGetPushData$ADS_BItem0.heading = (float)(((double)(((int)(((Integer)this.get(v1 * 50 + 37, 4, Integer.class)))))) * 1.0 / 1000.0);
                int v2 = v1 * 50 + 41;
                dataADSBGetPushData$ADS_BItem0.NIC = BytesUtil.Wwwwwwww(this._recData[v2]) & 15;
                dataADSBGetPushData$ADS_BItem0.NACP = BytesUtil.Wwwwwwww(this._recData[v2]) >> 4;
                int v3 = v1 * 50 + 42;
                dataADSBGetPushData$ADS_BItem0.updates = BytesUtil.Wwwwwwww(this._recData[v3]);
                dataADSBGetPushData$ADS_BItem0.isPosUpdated = (BytesUtil.Wwwwwwww(this._recData[v3]) & 1) == 1;
                dataADSBGetPushData$ADS_BItem0.isSpeedOrHeadingUpdated = (BytesUtil.Wwwwwwww(this._recData[v3]) >> 1 & 1) == 1;
                dataADSBGetPushData$ADS_BItem0.isIcaoUpdated = (BytesUtil.Wwwwwwww(this._recData[v3]) >> 2 & 1) == 1;
                dataADSBGetPushData$ADS_BItem0.isCallsignUpdated = (BytesUtil.Wwwwwwww(this._recData[v3]) >> 3 & 1) == 1;
                if((BytesUtil.Wwwwwwww(this._recData[v3]) >> 4 & 1) != 1) {
                    z = false;
                }
                dataADSBGetPushData$ADS_BItem0.isNicOrNacpUpdated = z;
                dataADSBGetPushData$ADS_BItem0.timeStamp = (int)(((Integer)this.get(v1 * 50 + 43, 2, Integer.class)));
                dataADSBGetPushData$ADS_BItem0.debugInfo = BytesUtil.Wwwwwwww(this._recData[v1 * 50 + 45]) + " " + BytesUtil.Wwwwwwww(this._recData[v1 * 50 + 46]) + " " + BytesUtil.Wwwwwwww(this._recData[v1 * 50 + 0x2F]) + " " + BytesUtil.Wwwwwwww(this._recData[v1 * 50 + 0x30]) + " " + BytesUtil.Wwwwwwww(this._recData[v1 * 50 + 49]);
                this.list.add(dataADSBGetPushData$ADS_BItem0);
            }
        }
    }
}

