package com.drew.metadata.jpeg;

import com.drew.metadata.Directory;
import com.drew.metadata.MetadataException;
import java.util.HashMap;

public class JpegDirectory extends Directory {
    public static final int hQX;
    public static final int hQY;
    public static final int hQZ;
    public static final int hRa;
    public static final int hRb;
    public static final int hRc;
    public static final int hRd;
    protected static final HashMap hrp;
    public static final int hrs;
    public static final int hrt;

    static {
        JpegDirectory.hrp = new HashMap();
        JpegDirectory.hrp.put(Integer.valueOf(-3), "Compression Type");
        JpegDirectory.hrp.put(Integer.valueOf(0), "Data Precision");
        JpegDirectory.hrp.put(Integer.valueOf(3), "Image Width");
        JpegDirectory.hrp.put(Integer.valueOf(1), "Image Height");
        JpegDirectory.hrp.put(Integer.valueOf(5), "Number of Components");
        JpegDirectory.hrp.put(Integer.valueOf(6), "Component 1");
        JpegDirectory.hrp.put(Integer.valueOf(7), "Component 2");
        JpegDirectory.hrp.put(Integer.valueOf(8), "Component 3");
        JpegDirectory.hrp.put(Integer.valueOf(9), "Component 4");
    }

    public JpegComponent An(int v) {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    public int cmV() throws MetadataException {
    }

    public int getImageHeight() throws MetadataException {
        return this.getInt(1);
    }

    public int getImageWidth() throws MetadataException {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "JPEG";
    }
}

