package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;
import java.text.DecimalFormat;

public class NikonType2MakernoteDescriptor extends TagDescriptor {
    public NikonType2MakernoteDescriptor(NikonType2MakernoteDirectory nikonType2MakernoteDirectory0) {
    }

    private String Aa(int v) {
        int[] arr_v = ((NikonType2MakernoteDirectory)this.hrk).getIntArray(v);
        return arr_v == null || arr_v.length < 2 || arr_v.length < 3 || arr_v[2] == 0 ? null : new DecimalFormat("0.##").format(((double)(arr_v[0] * arr_v[1])) / ((double)arr_v[2])) + " EV";
    }

    public String cex() {
    }

    public String cfF() {
    }

    public String cfs() {
    }

    public String cgF() {
    }

    public String cgS() {
    }

    public String cgT() {
    }

    public String cgU() {
    }

    public String cgV() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x93, 1, new String[]{"Lossy (Type 1)", 0, "Uncompressed", 0, 0, 0, "Lossless", "Lossy (Type 2)"});
    }

    public String cgW() {
    }

    public String cgX() {
        Integer integer0 = ((NikonType2MakernoteDirectory)this.hrk).zA(34);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "Off";
            }
            case 1: {
                return "Light";
            }
            case 3: {
                return "Normal";
            }
            case 5: {
                return "High";
            }
            case 7: {
                return "Extra High";
            }
            case 0xFFFF: {
                return "Auto";
            }
            default: {
                return "Unknown (" + integer0 + ")";
            }
        }
    }

    public String cgY() {
    }

    public String cgZ() {
    }

    public String cha() {
    }

    public String chb() {
    }

    public String chc() {
    }

    public String chd() {
    }

    public String che() {
        return this.Aa(24);
    }

    public String chf() {
    }

    public String chg() {
    }

    public String chh() {
        int[] arr_v = ((NikonType2MakernoteDirectory)this.hrk).getIntArray(2);
        if(arr_v == null) {
            return null;
        }
        return arr_v[0] != 0 || arr_v[1] == 0 ? "Unknown (" + ((NikonType2MakernoteDirectory)this.hrk).getString(2) + ")" : "ISO " + arr_v[1];
    }

    public String chi() {
        return this.zR(0x84);
    }

    public String chj() {
    }

    public String chk() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

