package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class OlympusCameraSettingsMakernoteDirectory extends Directory {
    public static final int hBe;
    public static final int hDA;
    public static final int hDB;
    public static final int hDC;
    public static final int hDD;
    public static final int hDE;
    public static final int hDF;
    public static final int hDG;
    public static final int hDH;
    public static final int hDI;
    public static final int hDJ;
    public static final int hDK;
    public static final int hDL;
    public static final int hDM;
    public static final int hDN;
    public static final int hDO;
    public static final int hDP;
    public static final int hDQ;
    public static final int hDR;
    public static final int hDS;
    public static final int hDT;
    public static final int hDU;
    public static final int hDV;
    public static final int hDW;
    public static final int hDX;
    public static final int hDY;
    public static final int hDZ;
    public static final int hDo;
    public static final int hDp;
    public static final int hDq;
    public static final int hDr;
    public static final int hDs;
    public static final int hDt;
    public static final int hDu;
    public static final int hDv;
    public static final int hDw;
    public static final int hDx;
    public static final int hDy;
    public static final int hDz;
    public static final int hEa;
    public static final int hEb;
    public static final int hEc;
    public static final int hEd;
    public static final int hEe;
    public static final int hEf;
    public static final int hEg;
    public static final int hEh;
    public static final int hEi;
    public static final int hEj;
    public static final int hEk;
    public static final int hEl;
    public static final int hEm;
    public static final int hEn;
    public static final int hEo;
    public static final int hEp;
    public static final int hEq;
    public static final int hEr;
    public static final int hEs;
    public static final int hEt;
    public static final int hEu;
    public static final int hEv;
    protected static final HashMap hrp;
    public static final int hvq;

    static {
        OlympusCameraSettingsMakernoteDirectory.hrp = new HashMap();
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0), "Camera Settings Version");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x100), "Preview Image Valid");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x101), "Preview Image Start");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x102), "Preview Image Length");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x200), "Exposure Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x201), "AE Lock");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x202), "Metering Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x203), "Exposure Shift");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x204), "ND Filter");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x300), "Macro Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x301), "Focus Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(770), "Focus Process");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x303), "AF Search");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x304), "AF Areas");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x305), "AF Point Selected");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x306), "AF Fine Tune");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x307), "AF Fine Tune Adj");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x400), "Flash Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x401), "Flash Exposure Comp");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x403), "Flash Remote Control");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x404), "Flash Control Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x405), "Flash Intensity");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(1030), "Manual Flash Strength");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x500), "White Balance 2");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x501), "White Balance Temperature");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x502), "White Balance Bracket");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x503), "Custom Saturation");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x504), "Modified Saturation");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x505), "Contrast Setting");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x506), "Sharpness Setting");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x507), "Color Space");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x509), "Scene Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x50A), "Noise Reduction");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x50B), "Distortion Correction");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x50C), "Shading Compensation");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x50D), "Compression Factor");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x50F), "Gradation");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x520), "Picture Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x521), "Picture Mode Saturation");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x522), "Picture Mode Hue");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x523), "Picture Mode Contrast");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x524), "Picture Mode Sharpness");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x525), "Picture Mode BW Filter");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x526), "Picture Mode Tone");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x527), "Noise Filter");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x529), "Art Filter");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x52C), "Magic Filter");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x52D), "Picture Mode Effect");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x52E), "Tone Level");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x52F), "Art Filter Effect");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(1330), "Color Creator Effect");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x600), "Drive Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x601), "Panorama Mode");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x603), "Image Quality 2");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x604), "Image Stabilization");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x804), "Stacked Image");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x900), "Manometer Pressure");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x901), "Manometer Reading");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x902), "Extended WB Detect");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x903), "Roll Angle");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x904), "Pitch Angle");
        OlympusCameraSettingsMakernoteDirectory.hrp.put(Integer.valueOf(0x908), "Date Time UTC");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

