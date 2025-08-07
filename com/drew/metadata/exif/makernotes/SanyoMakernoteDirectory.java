package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class SanyoMakernoteDirectory extends Directory {
    public static final int hAa;
    public static final int hBz;
    public static final int hGD;
    public static final int hGE;
    public static final int hGz;
    public static final int hLJ;
    public static final int hLK;
    public static final int hLL;
    public static final int hLM;
    public static final int hLN;
    public static final int hLO;
    public static final int hLP;
    public static final int hLQ;
    public static final int hLR;
    public static final int hLS;
    public static final int hLT;
    public static final int hLU;
    public static final int hLV;
    public static final int hLW;
    public static final int hLX;
    public static final int hLY;
    public static final int hLZ;
    public static final int hMa;
    protected static final HashMap hrp;
    public static final int huw;
    public static final int hyk;
    public static final int hys;
    public static final int hzL;

    static {
        SanyoMakernoteDirectory.hrp = new HashMap();
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0xFF), "Makernote Offset");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x100), "Sanyo Thumbnail");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x200), "Special Mode");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x201), "Sanyo Quality");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x202), "Macro");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x204), "Digital Zoom");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x207), "Software Version");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(520), "Pict Info");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x209), "Camera ID");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x20E), "Sequential Shot");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x20F), "Wide Range");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x210), "Color Adjustment Node");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(531), "Quick Shot");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(532), "Self Timer");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(534), "Voice Memo");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(535), "Record Shutter Release");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(536), "Flicker Reduce");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(537), "Optical Zoom On");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(539), "Digital Zoom On");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(541), "Light Source Special");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(542), "Resaved");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0x21F), "Scene Select");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(547), "Manual Focus Distance or Face Info");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(548), "Sequence Shot Interval");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(549), "Flash Mode");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0xE00), "Print IM");
        SanyoMakernoteDirectory.hrp.put(Integer.valueOf(0xF00), "Data Dump");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return SanyoMakernoteDirectory.hrp;
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

