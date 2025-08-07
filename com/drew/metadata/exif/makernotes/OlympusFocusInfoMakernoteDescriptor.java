package com.drew.metadata.exif.makernotes;

import com.drew.lang.Rational;
import com.drew.metadata.TagDescriptor;

public class OlympusFocusInfoMakernoteDescriptor extends TagDescriptor {
    public OlympusFocusInfoMakernoteDescriptor(OlympusFocusInfoMakernoteDirectory olympusFocusInfoMakernoteDirectory0) {
    }

    public String chU() {
    }

    public String cin() {
        return this.aL(0, 4);
    }

    public String cio() {
    }

    public String cip() {
        Rational rational0 = ((OlympusFocusInfoMakernoteDirectory)this.hrk).zH(0x305);
        if(rational0 == null) {
            return "inf";
        }
        return rational0.getNumerator() == 0xFFFFFFFFL || rational0.getNumerator() == 0L ? "inf" : ((double)rational0.getNumerator()) / 1000.0 + " m";
    }

    public String ciq() {
    }

    public String cir() {
    }

    public String cis() {
    }

    public String cit() {
    }

    public String ciu() {
    }

    public String civ() {
    }

    public String ciw() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

