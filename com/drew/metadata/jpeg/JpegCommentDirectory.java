package com.drew.metadata.jpeg;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class JpegCommentDirectory extends Directory {
    public static final int hNf;
    protected static final HashMap hrp;

    static {
        JpegCommentDirectory.hrp = new HashMap();
        JpegCommentDirectory.hrp.put(Integer.valueOf(0), "JPEG Comment");
    }

    public JpegCommentDirectory() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new JpegCommentDescriptor(this));
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

