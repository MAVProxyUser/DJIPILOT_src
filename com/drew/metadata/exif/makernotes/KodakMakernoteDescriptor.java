package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;

public class KodakMakernoteDescriptor extends TagDescriptor {
    public KodakMakernoteDescriptor(KodakMakernoteDirectory kodakMakernoteDirectory0) {
    }

    public String cdW() {
    }

    public String ceA() {
    }

    public String cfB() {
        Integer integer0 = ((KodakMakernoteDirectory)this.hrk).zA(92);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "Auto";
            }
            case 1: 
            case 16: {
                return "Fill Flash";
            }
            case 2: 
            case 0x20: {
                return "Off";
            }
            case 3: 
            case 0x40: {
                return "Red Eye";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cfE() {
    }

    public String cgF() {
        Integer integer0 = ((KodakMakernoteDirectory)this.hrk).zA(102);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 3: {
                return "B&W Yellow Filter";
            }
            case 4: {
                return "B&W Red Filter";
            }
            case 0x20: {
                return "Saturated Color";
            }
            case 0x100: {
                return "Saturated Color";
            }
            case 0x40: 
            case 0x200: {
                return "Neutral Color";
            }
            case 1: 
            case 0x2000: {
                return "B&W";
            }
            case 2: 
            case 0x4000: {
                return "Sepia";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cgG() {
    }

    public String cgH() {
    }

    public String cgI() {
    }

    public String cgs() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

