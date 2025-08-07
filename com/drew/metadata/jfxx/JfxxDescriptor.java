package com.drew.metadata.jfxx;

import com.drew.metadata.TagDescriptor;

public class JfxxDescriptor extends TagDescriptor {
    public JfxxDescriptor(JfxxDirectory jfxxDirectory0) {
        super(jfxxDirectory0);
    }

    public String cmG() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        return v == 5 ? this.cmG() : super.zL(v);
    }
}

