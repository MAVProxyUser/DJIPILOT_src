package com.drew.metadata.exif;

import com.drew.lang.Rational;
import com.drew.metadata.TagDescriptor;

public class PanasonicRawDistortionDescriptor extends TagDescriptor {
    public PanasonicRawDistortionDescriptor(PanasonicRawDistortionDirectory panasonicRawDistortionDirectory0) {
        super(panasonicRawDistortionDirectory0);
    }

    public String cfb() {
    }

    public String cfc() {
    }

    public String cfd() {
    }

    public String cfe() {
    }

    public String cff() {
        Integer integer0 = ((PanasonicRawDistortionDirectory)this.hrk).zA(8);
        return integer0 == null ? null : new Rational(((long)(((int)integer0))), 0x7FA6L).toString();
    }

    public String cfg() {
    }

    public String cfh() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }

    public String zY(int v) {
    }
}

