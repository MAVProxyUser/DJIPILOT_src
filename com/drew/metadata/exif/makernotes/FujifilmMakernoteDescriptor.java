package com.drew.metadata.exif.makernotes;

import com.drew.lang.Rational;
import com.drew.metadata.TagDescriptor;

public class FujifilmMakernoteDescriptor extends TagDescriptor {
    public FujifilmMakernoteDescriptor(FujifilmMakernoteDirectory fujifilmMakernoteDirectory0) {
        super(fujifilmMakernoteDirectory0);
    }

    public String cdW() {
        Integer integer0 = ((FujifilmMakernoteDirectory)this.hrk).zA(0x1001);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 1: {
                return "Softest";
            }
            case 2: {
                return "Soft";
            }
            case 3: {
                return "Normal";
            }
            case 4: {
                return "Hard";
            }
            case 5: {
                return "Hardest";
            }
            case 130: {
                return "Medium Soft";
            }
            case 0x84: {
                return "Medium Hard";
            }
            case 0x8000: {
                return "Film Simulation";
            }
            case 0xFFFF: {
                return "N/A";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cdY() {
    }

    public String ceA() {
    }

    public String cfB() {
    }

    public String cgA() {
    }

    public String cgB() {
    }

    public String cgC() {
    }

    public String cgD() {
    }

    public String cgE() {
        Integer integer0 = ((FujifilmMakernoteDirectory)this.hrk).zA(0x1402);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "Auto (100-400%)";
            }
            case 1: {
                return "Manual";
            }
            case 0x100: {
                return "Standard (100%)";
            }
            case 0x200: {
                return "Wide 1 (230%)";
            }
            case 0x201: {
                return "Wide 2 (400%)";
            }
            case 0x8000: {
                return "Film Simulation";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    private String cgl() {
        return this.aL(0, 2);
    }

    public String cgm() {
    }

    public String cgn() {
    }

    public String cgo() {
        Integer integer0 = ((FujifilmMakernoteDirectory)this.hrk).zA(0x100B);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0x40: {
                return "Low";
            }
            case 0x80: {
                return "Normal";
            }
            case 0x100: {
                return "N/A";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cgp() {
        Integer integer0 = ((FujifilmMakernoteDirectory)this.hrk).zA(0x100E);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "Normal";
            }
            case 0x100: {
                return "Strong";
            }
            case 0x200: {
                return "Weak";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cgq() {
        Rational rational0 = ((FujifilmMakernoteDirectory)this.hrk).zH(0x1011);
        return rational0 == null ? null : rational0.toSimpleString(false) + " EV (Apex)";
    }

    public String cgr() {
    }

    public String cgs() {
    }

    public String cgt() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x1030, new String[]{"Off", "On"});
    }

    public String cgu() {
    }

    public String cgv() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x1033, new String[]{"Auto", "Manual"});
    }

    public String cgw() {
    }

    public String cgx() {
    }

    public String cgy() {
        Integer integer0 = ((FujifilmMakernoteDirectory)this.hrk).zA(0x1210);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "Standard";
            }
            case 16: {
                return "Chrome";
            }
            case 0x30: {
                return "B&W";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cgz() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x1300, new String[]{"No Blur Warning", "Blur warning"});
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

