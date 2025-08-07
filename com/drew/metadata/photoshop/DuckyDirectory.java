package com.drew.metadata.photoshop;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class DuckyDirectory extends Directory {
    public static final int hNf;
    protected static final HashMap hrp;
    public static final int hsK;
    public static final int hyj;

    static {
        DuckyDirectory.hrp = new HashMap();
        DuckyDirectory.hrp.put(Integer.valueOf(1), "Quality");
        DuckyDirectory.hrp.put(Integer.valueOf(2), "Comment");
        DuckyDirectory.hrp.put(Integer.valueOf(3), "Copyright");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

