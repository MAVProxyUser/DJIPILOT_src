package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class OlympusEquipmentMakernoteDirectory extends Directory {
    public static final int hAr;
    public static final int hAs;
    public static final int hAt;
    public static final int hAu;
    public static final int hEA;
    public static final int hEB;
    public static final int hEC;
    public static final int hED;
    public static final int hEE;
    public static final int hEF;
    public static final int hEG;
    public static final int hEH;
    public static final int hEI;
    public static final int hEJ;
    public static final int hEK;
    public static final int hEL;
    public static final int hEM;
    public static final int hEN;
    public static final int hEy;
    public static final int hEz;
    protected static final HashMap hrp;
    public static final int htk;
    public static final int hut;
    public static final int huu;
    public static final int hyx;
    public static final int hzT;

    static {
        OlympusEquipmentMakernoteDirectory.hrp = new HashMap();
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0), "Equipment Version");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x100), "Camera Type 2");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x101), "Serial Number");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x102), "Internal Serial Number");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x103), "Focal Plane Diagonal");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(260), "Body Firmware Version");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x201), "Lens Type");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x202), "Lens Serial Number");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x203), "Lens Model");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x204), "Lens Firmware Version");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x205), "Max Aperture At Min Focal");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x206), "Max Aperture At Max Focal");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x207), "Min Focal Length");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(520), "Max Focal Length");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x20A), "Max Aperture");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x20B), "Lens Properties");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x301), "Extender");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(770), "Extender Serial Number");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x303), "Extender Model");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x304), "Extender Firmware Version");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x403), "Conversion Lens");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x1000), "Flash Type");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x1001), "Flash Model");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x1002), "Flash Firmware Version");
        OlympusEquipmentMakernoteDirectory.hrp.put(Integer.valueOf(0x1003), "Flash Serial Number");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

