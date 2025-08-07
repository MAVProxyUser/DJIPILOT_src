package com.drew.metadata.webp;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class WebpDirectory extends Directory {
    public static final int hTp;
    public static final int hTq;
    protected static final HashMap hrp;
    public static final int hrs;
    public static final int hrt;

    static {
        WebpDirectory.hrp = new HashMap();
        WebpDirectory.hrp.put(Integer.valueOf(1), "Image Height");
        WebpDirectory.hrp.put(Integer.valueOf(2), "Image Width");
        WebpDirectory.hrp.put(Integer.valueOf(3), "Has Alpha");
        WebpDirectory.hrp.put(Integer.valueOf(4), "Is Animation");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "WebP";
    }
}

