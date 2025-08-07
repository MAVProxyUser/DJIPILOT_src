package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class LeicaType5MakernoteDirectory extends Directory {
    public static final int hBb;
    public static final int hBc;
    public static final int hBd;
    public static final int hBe;
    public static final int hBf;
    public static final int hBg;
    public static final int hBh;
    protected static final HashMap hrp;

    static {
    }

    public LeicaType5MakernoteDirectory() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LeicaType5MakernoteDescriptor(this));
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return LeicaType5MakernoteDirectory.hrp;
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

