package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class OlympusFocusInfoMakernoteDirectory extends Directory {
    public static final int hEO;
    public static final int hEP;
    public static final int hEQ;
    public static final int hER;
    public static final int hES;
    public static final int hET;
    public static final int hEU;
    public static final int hEV;
    public static final int hEW;
    public static final int hEX;
    public static final int hEY;
    public static final int hEZ;
    public static final int hEo;
    public static final int hFa;
    public static final int hFb;
    public static final int hFc;
    public static final int hFd;
    public static final int hFe;
    public static final int hFf;
    public static final int hFg;
    public static final int hFh;
    protected static final HashMap hrp;

    static {
        OlympusFocusInfoMakernoteDirectory.hrp = new HashMap();
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0), "Focus Info Version");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x209), "Auto Focus");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x210), "Scene Detect");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(529), "Scene Area");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(530), "Scene Detect Data");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x300), "Zoom Step Count");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x301), "Focus Step Count");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x303), "Focus Step Infinity");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x304), "Focus Step Near");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x305), "Focus Distance");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x308), "AF Point");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(808), "AF Info");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(4609), "External Flash");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x1203), "External Flash Guide Number");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x1204), "External Flash Bounce");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x1205), "External Flash Zoom");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x1208), "Internal Flash");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x1209), "Manual Flash");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x120A), "Macro LED");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x1500), "Sensor Temperature");
        OlympusFocusInfoMakernoteDirectory.hrp.put(Integer.valueOf(0x1600), "Image Stabilization");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return OlympusFocusInfoMakernoteDirectory.hrp;
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "Olympus Focus Info";
    }
}

