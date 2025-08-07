package com.drew.metadata.png;

import com.drew.imaging.png.PngChunkType;
import com.drew.metadata.Directory;
import java.util.HashMap;

public class PngDirectory extends Directory {
    public static final int hQX;
    public static final int hRy;
    public static final int hSY;
    public static final int hSZ;
    public static final int hTa;
    public static final int hTb;
    public static final int hTc;
    public static final int hTd;
    public static final int hTe;
    public static final int hTf;
    public static final int hTg;
    public static final int hTh;
    public static final int hTi;
    public static final int hTj;
    public static final int hTk;
    private final PngChunkType hTl;
    public static final int hrG;
    protected static final HashMap hrp;
    public static final int hrs;
    public static final int hrt;
    public static final int huv;

    static {
    }

    public PngDirectory(PngChunkType pngChunkType0) {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
        return PngDirectory.hrp;
    }

    public PngChunkType cnn() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

