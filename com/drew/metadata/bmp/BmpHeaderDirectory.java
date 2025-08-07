package com.drew.metadata.bmp;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class BmpHeaderDirectory extends Directory {
    public static final int hrA;
    protected static final HashMap hrp;
    public static final int hrr;
    public static final int hrs;
    public static final int hrt;
    public static final int hru;
    public static final int hrv;
    public static final int hrw;
    public static final int hrx;
    public static final int hry;
    public static final int hrz;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return BmpHeaderDirectory.hrp;
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

