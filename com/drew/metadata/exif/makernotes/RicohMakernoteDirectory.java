package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class RicohMakernoteDirectory extends Directory {
    public static final int hLA;
    public static final int hLB;
    public static final int hLz;
    protected static final HashMap hrp;
    public static final int huw;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "Ricoh Makernote";
    }
}

