package com.drew.metadata.photoshop;

import com.drew.metadata.TagDescriptor;

public class PsdHeaderDescriptor extends TagDescriptor {
    public PsdHeaderDescriptor(PsdHeaderDirectory psdHeaderDirectory0) {
    }

    public String cdN() {
        try {
            Integer integer0 = ((PsdHeaderDirectory)this.hrk).zA(3);
            return integer0 == null ? null : integer0 + " pixel" + (((int)integer0) == 1 ? "" : "s");
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    public String cdO() {
    }

    public String cgF() {
    }

    public String cnd() {
    }

    public String cne() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

