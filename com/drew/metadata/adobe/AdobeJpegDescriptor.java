package com.drew.metadata.adobe;

import com.drew.metadata.TagDescriptor;

public class AdobeJpegDescriptor extends TagDescriptor {
    public AdobeJpegDescriptor(AdobeJpegDirectory adobeJpegDirectory0) {
    }

    private String cdq() {
    }

    private String cdr() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        switch(v) {
            case 0: {
                return this.cdq();
            }
            case 3: {
                return this.cdr();
            }
            default: {
                return super.zL(v);
            }
        }
    }
}

