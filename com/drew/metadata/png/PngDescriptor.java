package com.drew.metadata.png;

import com.drew.metadata.TagDescriptor;

public class PngDescriptor extends TagDescriptor {
    public PngDescriptor(PngDirectory pngDirectory0) {
    }

    public String cnf() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(5, new String[]{"Deflate"});
    }

    public String cng() {
    }

    public String cnh() {
    }

    public String cni() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(9, new String[]{0, "Yes"});
    }

    public String cnj() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(10, new String[]{"Perceptual", "Relative Colorimetric", "Saturation", "Absolute Colorimetric"});
    }

    public String cnk() {
    }

    public String cnl() {
    }

    public String cnm() {
    }

    public String getColorTypeDescription() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

