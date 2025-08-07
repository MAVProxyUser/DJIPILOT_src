package com.drew.metadata.exif;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class PrintIMDirectory extends Directory {
    protected static final HashMap hrp;
    public static final int hwF;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "PrintIM";
    }
}

