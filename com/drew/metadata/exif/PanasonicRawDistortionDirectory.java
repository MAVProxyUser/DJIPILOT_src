package com.drew.metadata.exif;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class PanasonicRawDistortionDirectory extends Directory {
    protected static final HashMap hrp;
    public static final int hvn;
    public static final int hvo;
    public static final int hvp;
    public static final int hvq;
    public static final int hvr;
    public static final int hvs;
    public static final int hvt;
    public static final int hvu;

    static {
        PanasonicRawDistortionDirectory.hrp = new HashMap();
        PanasonicRawDistortionDirectory.hrp.put(Integer.valueOf(2), "Distortion Param 2");
        PanasonicRawDistortionDirectory.hrp.put(Integer.valueOf(4), "Distortion Param 4");
        PanasonicRawDistortionDirectory.hrp.put(Integer.valueOf(5), "Distortion Scale");
        PanasonicRawDistortionDirectory.hrp.put(Integer.valueOf(7), "Distortion Correction");
        PanasonicRawDistortionDirectory.hrp.put(Integer.valueOf(8), "Distortion Param 8");
        PanasonicRawDistortionDirectory.hrp.put(Integer.valueOf(9), "Distortion Param 9");
        PanasonicRawDistortionDirectory.hrp.put(Integer.valueOf(11), "Distortion Param 11");
        PanasonicRawDistortionDirectory.hrp.put(Integer.valueOf(12), "Distortion N");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return PanasonicRawDistortionDirectory.hrp;
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

