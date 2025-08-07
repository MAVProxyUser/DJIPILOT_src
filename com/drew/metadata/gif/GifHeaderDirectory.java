package com.drew.metadata.gif;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class GifHeaderDirectory extends Directory {
    public static final int hNk;
    public static final int hNn;
    public static final int hNo;
    public static final int hNp;
    public static final int hNq;
    public static final int hNr;
    public static final int hNs;
    protected static final HashMap hrp;
    public static final int hrs;
    public static final int hrt;
    public static final int hrv;

    static {
        GifHeaderDirectory.hrp = new HashMap();
        GifHeaderDirectory.hrp.put(Integer.valueOf(1), "GIF Format Version");
        GifHeaderDirectory.hrp.put(Integer.valueOf(3), "Image Height");
        GifHeaderDirectory.hrp.put(Integer.valueOf(2), "Image Width");
        GifHeaderDirectory.hrp.put(Integer.valueOf(4), "Color Table Size");
        GifHeaderDirectory.hrp.put(Integer.valueOf(5), "Is Color Table Sorted");
        GifHeaderDirectory.hrp.put(Integer.valueOf(6), "Bits per Pixel");
        GifHeaderDirectory.hrp.put(Integer.valueOf(7), "Has Global Color Table");
        GifHeaderDirectory.hrp.put(Integer.valueOf(8), "Background Color Index");
        GifHeaderDirectory.hrp.put(Integer.valueOf(9), "Pixel Aspect Ratio");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

