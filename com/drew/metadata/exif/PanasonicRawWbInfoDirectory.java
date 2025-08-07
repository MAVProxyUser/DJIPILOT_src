package com.drew.metadata.exif;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class PanasonicRawWbInfoDirectory extends Directory {
    protected static final HashMap hrp;
    public static final int hwA;
    public static final int hwB;
    public static final int hwC;
    public static final int hwD;
    public static final int hwE;
    public static final int hwj;
    public static final int hwk;
    public static final int hwm;
    public static final int hwo;
    public static final int hwq;
    public static final int hws;
    public static final int hwu;
    public static final int hww;
    public static final int hwy;
    public static final int hwz;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return PanasonicRawWbInfoDirectory.hrp;
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

