package dji.dbox.upgrade.p4.model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class DJIUpCfgModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIFirmwareGroup extends Enum {
        private static final DJIFirmwareGroup[] $VALUES;
        public static final enum DJIFirmwareGroup AC;
        public static final enum DJIFirmwareGroup BS;
        public static final enum DJIFirmwareGroup GL;
        public static final enum DJIFirmwareGroup RC;

        static {
        }

        private DJIFirmwareGroup(String s, int v) {
        }

        public static DJIFirmwareGroup valueOf(String s) {
        }

        public static DJIFirmwareGroup[] values() {
        }
    }

    public static class DJIUpModule {
        public boolean hfr;
        public String iWP;
        public int iWQ;
        public DJIFirmwareGroup iWR;
        public String id;
        public String md5;
        public int modelId;
        public String name;
        public int size;
        public String type;
        public String version;

        public void setId(String s) {
        }

        public DJIFirmwareGroup tk(String s) {
        }
    }

    public int cMa;
    public String deviceId;
    public String from;
    public String iWE;
    public int iWF;
    public String iWG;
    public int iWH;
    public String iWI;
    public ArrayList iWJ;
    public String iWK;
    public String iWL;
    private SimpleDateFormat iWM;
    public boolean iWN;
    private static final int iWO;

    public boolean Kkkkkkkkkkkkkkkkkkkkkk(int v, String s) {
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkkkk(int v, String s) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1) {
    }

    private SimpleDateFormat cPh() {
    }

    public long cPi() {
        if(this.iWL == null) {
            return -1L;
        }
        try {
            return this.cPh().parse(this.iWL).getTime();
        }
        catch(ParseException parseException0) {
            parseException0.printStackTrace();
            return -1L;
        }
    }

    public static boolean isNull(String s) {
    }

    public boolean isNull() {
        return this.iWE == null || (this.iWE.equals("00.00.0000"));
    }

    private int ti(String s) {
    }

    public static DJIUpCfgModel tj(String s) {
    }
}

