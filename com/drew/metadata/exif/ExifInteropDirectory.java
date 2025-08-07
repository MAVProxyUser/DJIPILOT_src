package com.drew.metadata.exif;

import java.util.HashMap;

public class ExifInteropDirectory extends ExifDirectoryBase {
    protected static final HashMap hrp;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "Interoperability";
    }
}

