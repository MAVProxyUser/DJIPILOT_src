package com.drew.metadata.xmp;

import com.adobe.xmp.XMPMeta;
import com.drew.metadata.Directory;
import java.util.HashMap;
import java.util.Map;

public class XmpDirectory extends Directory {
    public static final int hTr;
    private XMPMeta hTs;
    protected static final HashMap hrp;

    static {
        XmpDirectory.hrp = new HashMap();
        XmpDirectory.hrp.put(Integer.valueOf(0xFFFF), "XMP Value Count");
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0) {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    public Map cnp() {
    }

    public XMPMeta cnq() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "XMP";
    }
}

