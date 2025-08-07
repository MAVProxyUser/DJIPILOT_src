package com.drew.metadata.exif;

import java.util.HashMap;

public class ExifIFD0Directory extends ExifDirectoryBase {
    protected static final HashMap hrp;
    public static final int huB;
    public static final int huC;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return ExifIFD0Directory.hrp;
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

