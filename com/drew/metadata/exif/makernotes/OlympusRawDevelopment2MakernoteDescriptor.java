package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;
import java.util.HashMap;

public class OlympusRawDevelopment2MakernoteDescriptor extends TagDescriptor {
    private static final HashMap hDn;

    static {
    }

    public OlympusRawDevelopment2MakernoteDescriptor(OlympusRawDevelopment2MakernoteDirectory olympusRawDevelopment2MakernoteDirectory0) {
        super(olympusRawDevelopment2MakernoteDirectory0);
    }

    public String Ae(int v) {
    }

    public String cjE() {
    }

    public String cjF() {
    }

    public String cjG() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x109, new String[]{"sRGB", "Adobe RGB", "Pro Photo RGB"});
    }

    public String cjH() {
    }

    public String cjI() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x10B, new String[]{"High Speed", "High Function", "Advanced High Speed", "Advanced High Function"});
    }

    public String cjJ() {
    }

    public String cjK() {
    }

    public String cjL() {
    }

    public String cjM() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        switch(v) {
            case 0: {
                return this.cjE();
            }
            case 0x100: {
                return this.cjF();
            }
            case 0x109: {
                return this.cjG();
            }
            case 0x10A: {
                return this.cjH();
            }
            case 0x10B: {
                return this.cjI();
            }
            case 0x10C: {
                return this.cjJ();
            }
            case 0x110: {
                return this.cjK();
            }
            case 273: {
                return this.cjL();
            }
            case 289: {
                return this.cjM();
            }
            default: {
                return super.zL(v);
            }
        }
    }
}

