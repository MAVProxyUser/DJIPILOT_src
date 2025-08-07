package com.drew.metadata.jfif;

import com.drew.metadata.Directory;
import com.drew.metadata.MetadataException;
import java.util.HashMap;

public class JfifDirectory extends Directory {
    public static final int hLA;
    public static final int hQB;
    public static final int hQC;
    public static final int hQD;
    public static final int hQE;
    public static final int hQF;
    protected static final HashMap hrp;

    static {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    public int cmD() throws MetadataException {
    }

    public int cmE() throws MetadataException {
        return this.getInt(10);
    }

    public int cmF() throws MetadataException {
    }

    @Deprecated
    public int getImageHeight() throws MetadataException {
        return this.getInt(8);
    }

    public int getImageWidth() throws MetadataException {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }

    public int getVersion() throws MetadataException {
    }
}

