package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;

public class SonyType1MakernoteDescriptor extends TagDescriptor {
    public SonyType1MakernoteDescriptor(SonyType1MakernoteDirectory sonyType1MakernoteDirectory0) {
    }

    public String ceA() {
        Integer integer0 = ((SonyType1MakernoteDirectory)this.hrk).zA(277);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "Auto";
            }
            case 1: {
                return "Color Temperature/Color Filter";
            }
            case 16: {
                return "Daylight";
            }
            case 0x20: {
                return "Cloudy";
            }
            case 0x30: {
                return "Shade";
            }
            case 0x40: {
                return "Tungsten";
            }
            case 80: {
                return "Flash";
            }
            case 0x60: {
                return "Fluorescent";
            }
            case 0x70: {
                return "Custom";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cee() {
    }

    public String cfe() {
    }

    public String cgF() {
    }

    public String cgp() {
    }

    public String cgr() {
    }

    public String cgs() {
    }

    public String chC() {
        Integer integer0 = ((SonyType1MakernoteDirectory)this.hrk).zA(0xB023);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "Standard";
            }
            case 1: {
                return "Portrait";
            }
            case 2: {
                return "Text";
            }
            case 3: {
                return "Night Scene";
            }
            case 4: {
                return "Sunset";
            }
            case 5: {
                return "Sports";
            }
            case 6: {
                return "Landscape";
            }
            case 7: {
                return "Night Portrait";
            }
            case 8: {
                return "Macro";
            }
            case 9: {
                return "Super Macro";
            }
            case 16: {
                return "Auto";
            }
            case 17: {
                return "Night View/Portrait";
            }
            case 18: {
                return "Sweep Panorama";
            }
            case 19: {
                return "Handheld Night Shot";
            }
            case 20: {
                return "Anti Motion Blur";
            }
            case 21: {
                return "Cont. Priority AE";
            }
            case 22: {
                return "Auto+";
            }
            case 23: {
                return "3D Sweep Panorama";
            }
            case 24: {
                return "Superior Auto";
            }
            case 25: {
                return "High Sensitivity";
            }
            case 26: {
                return "Fireworks";
            }
            case 27: {
                return "Food";
            }
            case 28: {
                return "Pet";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String chU() {
    }

    public String chd() {
    }

    public String ciH() {
    }

    public String cjB() {
    }

    public String cki() {
    }

    public String clA() {
    }

    public String clB() {
    }

    public String clC() {
    }

    public String clD() {
    }

    public String cln() {
    }

    public String clo() {
    }

    public String clp() {
    }

    public String clq() {
    }

    public String clr() {
    }

    public String cls() {
    }

    public String clt() {
    }

    public String clu() {
    }

    public String clv() {
    }

    public String clw() {
    }

    public String clx() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x201E, new String[]{"Auto", "Center", "Top", "Upper-right", "Right", "Lower-right", "Bottom", "Lower-left", "Left", "Upper-left\t  \t", "Far Right", "Far Left", "Upper-middle", "Near Right", "Lower-middle", "Near Left", "Upper Far Right", "Lower Far Right", "Lower Far Left", "Upper Far Left"});
    }

    public String cly() {
    }

    public String clz() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

