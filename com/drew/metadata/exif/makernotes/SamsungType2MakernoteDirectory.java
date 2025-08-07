package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class SamsungType2MakernoteDirectory extends Directory {
    public static final int hGm;
    public static final int hLC;
    public static final int hLD;
    public static final int hLE;
    public static final int hLF;
    public static final int hLG;
    public static final int hLH;
    public static final int hLI;
    protected static final HashMap hrp;

    static {
    }

    public SamsungType2MakernoteDirectory() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SamsungType2MakernoteDescriptor(this));
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

