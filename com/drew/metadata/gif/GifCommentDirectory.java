package com.drew.metadata.gif;

import com.drew.metadata.Directory;
import com.drew.metadata.StringValue;
import java.util.HashMap;

public class GifCommentDirectory extends Directory {
    public static final int hNf;
    protected static final HashMap hrp;

    static {
        GifCommentDirectory.hrp = new HashMap();
        GifCommentDirectory.hrp.put(Integer.valueOf(1), "Comment");
    }

    public GifCommentDirectory(StringValue stringValue0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new GifCommentDescriptor(this));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, stringValue0);
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

