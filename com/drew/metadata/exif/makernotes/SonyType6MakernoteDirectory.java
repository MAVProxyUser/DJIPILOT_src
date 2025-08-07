package com.drew.metadata.exif.makernotes;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class SonyType6MakernoteDirectory extends Directory {
    public static final int hMY;
    public static final int hMZ;
    public static final int hNa;
    protected static final HashMap hrp;

    static {
        SonyType6MakernoteDirectory.hrp = new HashMap();
        SonyType6MakernoteDirectory.hrp.put(Integer.valueOf(0x513), "Makernote Thumb Offset");
        SonyType6MakernoteDirectory.hrp.put(Integer.valueOf(1300), "Makernote Thumb Length");
        SonyType6MakernoteDirectory.hrp.put(Integer.valueOf(0x2000), "Makernote Thumb Version");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

