package com.drew.metadata.file;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class FileMetadataDirectory extends Directory {
    public static final int hNb;
    public static final int hNc;
    public static final int hNd;
    protected static final HashMap hrp;

    static {
        FileMetadataDirectory.hrp = new HashMap();
        FileMetadataDirectory.hrp.put(Integer.valueOf(1), "File Name");
        FileMetadataDirectory.hrp.put(Integer.valueOf(2), "File Size");
        FileMetadataDirectory.hrp.put(Integer.valueOf(3), "File Modified Date");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

