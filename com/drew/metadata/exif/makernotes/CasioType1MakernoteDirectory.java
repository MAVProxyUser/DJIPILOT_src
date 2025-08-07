package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class CasioType1MakernoteDirectory extends Directory {
    protected static final HashMap hrp;
    public static final int hto;
    public static final int huj;
    public static final int huk;
    public static final int hul;
    public static final int hyj;
    public static final int hyk;
    public static final int hym;
    public static final int hyo;
    public static final int hys;
    public static final int hyw;
    public static final int hzA;
    public static final int hzB;
    public static final int hzs;
    public static final int hzt;
    public static final int hzu;
    public static final int hzv;
    public static final int hzw;
    public static final int hzx;
    public static final int hzy;
    public static final int hzz;

    static {
    }

    public CasioType1MakernoteDirectory() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CasioType1MakernoteDescriptor(this));
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "Casio Makernote";
    }
}

