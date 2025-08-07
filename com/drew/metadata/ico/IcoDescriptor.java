package com.drew.metadata.ico;

import com.drew.metadata.TagDescriptor;

public class IcoDescriptor extends TagDescriptor {
    public IcoDescriptor(IcoDirectory icoDirectory0) {
    }

    public String cdN() {
    }

    public String cdO() {
        Integer integer0 = ((IcoDirectory)this.hrk).zA(3);
        return integer0 == null ? null : (((int)integer0) == 0 ? 0x100 : ((int)integer0)) + " pixels";
    }

    public String clN() {
    }

    public String clO() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

