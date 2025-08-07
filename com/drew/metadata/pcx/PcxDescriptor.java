package com.drew.metadata.pcx;

import com.drew.metadata.TagDescriptor;

public class PcxDescriptor extends TagDescriptor {
    public PcxDescriptor(PcxDirectory pcxDirectory0) {
        super(pcxDirectory0);
    }

    public String ckL() {
    }

    public String cmW() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(10, 3, new String[]{"24-bit color", "16 colors"});
    }

    public String cmX() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(12, 1, new String[]{"Color or B&W", "Grayscale"});
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

