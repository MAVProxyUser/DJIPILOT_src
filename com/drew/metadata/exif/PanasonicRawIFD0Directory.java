package com.drew.metadata.exif;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class PanasonicRawIFD0Directory extends Directory {
    protected static final HashMap hrp;
    public static final int hvA;
    public static final int hvB;
    public static final int hvC;
    public static final int hvD;
    public static final int hvE;
    public static final int hvF;
    public static final int hvG;
    public static final int hvH;
    public static final int hvI;
    public static final int hvJ;
    public static final int hvK;
    public static final int hvL;
    public static final int hvM;
    public static final int hvN;
    public static final int hvO;
    public static final int hvP;
    public static final int hvQ;
    public static final int hvR;
    public static final int hvS;
    public static final int hvT;
    public static final int hvU;
    public static final int hvV;
    public static final int hvW;
    public static final int hvX;
    public static final int hvY;
    public static final int hvZ;
    public static final int hvv;
    public static final int hvw;
    public static final int hvx;
    public static final int hvy;
    public static final int hvz;
    public static final int hwa;
    public static final int hwb;
    public static final int hwc;
    public static final int hwd;
    public static final int hwe;
    public static final int hwf;
    public static final int hwg;
    public static final int hwh;
    public static final int hwi;

    static {
        PanasonicRawIFD0Directory.hrp = new HashMap();
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(1), "Panasonic Raw Version");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(2), "Sensor Width");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(3), "Sensor Height");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(4), "Sensor Top Border");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(5), "Sensor Left Border");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(6), "Sensor Bottom Border");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(7), "Sensor Right Border");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(8), "Black Level 1");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(9), "Black Level 2");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(10), "Black Level 3");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(14), "Linearity Limit Red");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(15), "Linearity Limit Green");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(16), "Linearity Limit Blue");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(17), "Red Balance");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(18), "Blue Balance");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(23), "ISO");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(24), "High ISO Multiplier Red");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(25), "High ISO Multiplier Green");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(26), "High ISO Multiplier Blue");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(28), "Black Level Red");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(29), "Black Level Green");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(30), "Black Level Blue");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(36), "WB Red Level");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(37), "WB Green Level");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(38), "WB Blue Level");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(46), "Jpg From Raw");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(0x2F), "Crop Top");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(0x30), "Crop Left");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(49), "Crop Bottom");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(50), "Crop Right");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(0x10F), "Make");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(0x110), "Model");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(273), "Strip Offsets");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(274), "Orientation");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(278), "Rows Per Strip");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(279), "Strip Byte Counts");
        PanasonicRawIFD0Directory.hrp.put(Integer.valueOf(280), "Raw Data Offset");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

