package com.drew.metadata.exif;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class PanasonicRawWbInfo2Directory extends Directory {
    protected static final HashMap hrp;
    public static final int hwj;
    public static final int hwk;
    public static final int hwl;
    public static final int hwm;
    public static final int hwn;
    public static final int hwo;
    public static final int hwp;
    public static final int hwq;
    public static final int hwr;
    public static final int hws;
    public static final int hwt;
    public static final int hwu;
    public static final int hwv;
    public static final int hww;
    public static final int hwx;

    static {
    }

    public PanasonicRawWbInfo2Directory() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PanasonicRawWbInfo2Descriptor(this));
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "PanasonicRaw WbInfo2";
    }
}

