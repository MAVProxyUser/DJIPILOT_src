package com.drew.metadata.exif;

import java.util.HashMap;

public class ExifThumbnailDirectory extends ExifDirectoryBase {
    protected static final HashMap hrp;
    public static final int huF;
    public static final int huG;
    public static final int huH;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "Exif Thumbnail";
    }
}

