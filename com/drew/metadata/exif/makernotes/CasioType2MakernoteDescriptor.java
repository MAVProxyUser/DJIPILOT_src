package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;

public class CasioType2MakernoteDescriptor extends TagDescriptor {
    public CasioType2MakernoteDescriptor(CasioType2MakernoteDirectory casioType2MakernoteDirectory0) {
    }

    public String cdW() {
    }

    public String cdX() {
    }

    public String cdY() {
    }

    public String ceM() {
    }

    public String cey() {
    }

    public String cfE() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x3002, 3, new String[]{"Fine"});
    }

    public String cfG() {
    }

    public String cfS() {
    }

    public String cfW() {
    }

    public String cfX() {
    }

    public String cfY() {
    }

    public String cfZ() {
    }

    public String cfn() {
    }

    public String cfy() {
        Integer integer0 = ((CasioType2MakernoteDirectory)this.hrk).zA(9);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "640 x 480 pixels";
            }
            case 4: {
                return "1600 x 1200 pixels";
            }
            case 5: {
                return "2048 x 1536 pixels";
            }
            case 20: {
                return "2288 x 1712 pixels";
            }
            case 21: {
                return "2592 x 1944 pixels";
            }
            case 22: {
                return "2304 x 1728 pixels";
            }
            case 36: {
                return "3008 x 2008 pixels";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cfz() {
    }

    public String cga() {
    }

    public String cgb() {
    }

    public String cgc() {
    }

    public String cgd() {
    }

    public String cge() {
    }

    public String cgf() {
    }

    public String cgg() {
    }

    public String cgh() {
    }

    public String cgi() {
    }

    public String cgj() {
        Integer integer0 = ((CasioType2MakernoteDirectory)this.hrk).zA(3);
        return integer0 == null ? null : Integer.toString(integer0.intValue()) + " bytes";
    }

    public String cgk() {
        int[] arr_v = ((CasioType2MakernoteDirectory)this.hrk).getIntArray(2);
        return arr_v == null || arr_v.length != 2 ? ((CasioType2MakernoteDirectory)this.hrk).getString(2) : arr_v[0] + " x " + arr_v[1] + " pixels";
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

