package com.drew.metadata.jfxx;

import com.drew.metadata.Directory;
import com.drew.metadata.MetadataException;
import java.util.HashMap;

public class JfxxDirectory extends Directory {
    public static final int hQG;
    protected static final HashMap hrp;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    public int cmH() throws MetadataException {
        return this.getInt(5);
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

