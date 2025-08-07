package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class PentaxMakernoteDirectory extends Directory {
    public static final int hAb;
    public static final int hKU;
    public static final int hKV;
    public static final int hKW;
    public static final int hKX;
    public static final int hKY;
    protected static final HashMap hrp;
    public static final int hto;
    public static final int huj;
    public static final int huk;
    public static final int hul;
    public static final int huw;
    public static final int hyk;
    public static final int hys;
    public static final int hzM;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "Pentax Makernote";
    }
}

