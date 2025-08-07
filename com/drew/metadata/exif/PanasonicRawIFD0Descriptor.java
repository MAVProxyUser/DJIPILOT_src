package com.drew.metadata.exif;

import com.drew.metadata.TagDescriptor;

public class PanasonicRawIFD0Descriptor extends TagDescriptor {
    public PanasonicRawIFD0Descriptor(PanasonicRawIFD0Directory panasonicRawIFD0Directory0) {
        super(panasonicRawIFD0Directory0);
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        switch(v) {
            case 1: {
                return this.aL(1, 2);
            }
            case 274: {
                return this.zS(274);
            }
            default: {
                return super.zL(v);
            }
        }
    }
}

