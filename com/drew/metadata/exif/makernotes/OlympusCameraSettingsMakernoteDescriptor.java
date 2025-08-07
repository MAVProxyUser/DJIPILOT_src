package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;
import java.util.HashMap;

public class OlympusCameraSettingsMakernoteDescriptor extends TagDescriptor {
    private static final HashMap hDm;
    private static final HashMap hDn;

    static {
    }

    public OlympusCameraSettingsMakernoteDescriptor(OlympusCameraSettingsMakernoteDirectory olympusCameraSettingsMakernoteDirectory0) {
    }

    private String Ab(int v) {
        int[] arr_v = ((OlympusCameraSettingsMakernoteDirectory)this.hrk).getIntArray(v);
        return arr_v == null || arr_v.length < 3 ? null : String.format("%d (min %d, max %d)", ((int)arr_v[0]), ((int)arr_v[1]), ((int)arr_v[2]));
    }

    private String Ac(int v) {
    }

    public String ceB() {
    }

    public String cee() {
    }

    public String cex() {
    }

    public String cfB() {
    }

    public String cfD() {
    }

    public String cfT() {
    }

    public String cfe() {
    }

    public String cfv() {
    }

    public String cgd() {
    }

    public String cgo() {
        Integer integer0 = ((OlympusCameraSettingsMakernoteDirectory)this.hrk).zA(0x50A);
        if(integer0 == null) {
            return null;
        }
        if(((int)integer0) == 0) {
            return "(none)";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        int v = (int)integer0;
        if((v & 1) != 0) {
            stringBuilder0.append("Noise Reduction, ");
        }
        if((v >> 1 & 1) != 0) {
            stringBuilder0.append("Noise Filter, ");
        }
        if((v >> 2 & 1) != 0) {
            stringBuilder0.append("Noise Filter (ISO Boost), ");
        }
        if((v >> 3 & 1) != 0) {
            stringBuilder0.append("Auto, ");
        }
        return stringBuilder0.length() == 0 ? "(none)" : stringBuilder0.substring(0, stringBuilder0.length() - 2);
    }

    public String cgs() {
    }

    public String cgu() {
    }

    public String chA() {
    }

    public String chB() {
    }

    public String chC() {
    }

    public String chD() {
    }

    public String chE() {
    }

    public String chF() {
    }

    public String chG() {
    }

    public String chH() {
    }

    public String chI() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x525, new String[]{"n/a", "Neutral", "Yellow", "Orange", "Red", "Green"});
    }

    public String chJ() {
    }

    public String chK() {
        int[] arr_v = ((OlympusCameraSettingsMakernoteDirectory)this.hrk).getIntArray(0x527);
        if(arr_v == null) {
            return null;
        }
        String s = String.format("%d %d %d", ((int)arr_v[0]), ((int)arr_v[1]), ((int)arr_v[2]));
        if(s.equals("0 0 0")) {
            return "n/a";
        }
        if(s.equals("-2 -2 1")) {
            return "Off";
        }
        if(s.equals("-1 -2 1")) {
            return "Low";
        }
        if(s.equals("0 -2 1")) {
            return "Standard";
        }
        return s.equals("1 -2 1") ? "High" : "Unknown (" + s + ")";
    }

    public String chL() {
    }

    public String chM() {
    }

    public String chN() {
    }

    public String chO() {
    }

    public String chP() {
    }

    public String chQ() {
    }

    public String chR() {
        int[] arr_v = ((OlympusCameraSettingsMakernoteDirectory)this.hrk).getIntArray(0x600);
        if(arr_v == null) {
            return null;
        }
        if(arr_v.length != 0 && arr_v[0] != 0) {
            StringBuilder stringBuilder0 = new StringBuilder();
            if(arr_v[0] == 5 && arr_v.length >= 3) {
                int v = arr_v[2];
                if((v & 1) > 0) {
                    stringBuilder0.append("AE");
                }
                if((v >> 1 & 1) > 0) {
                    stringBuilder0.append("WB");
                }
                if((v >> 2 & 1) > 0) {
                    stringBuilder0.append("FL");
                }
                if((v >> 3 & 1) > 0) {
                    stringBuilder0.append("MF");
                }
                if((v >> 6 & 1) > 0) {
                    stringBuilder0.append("Focus");
                }
                stringBuilder0.append(" Bracketing");
            }
            else {
                int v1 = arr_v[0];
                switch(v1) {
                    case 1: {
                        stringBuilder0.append("Continuous Shooting");
                        break;
                    }
                    case 2: {
                        stringBuilder0.append("Exposure Bracketing");
                        break;
                    }
                    case 3: {
                        stringBuilder0.append("White Balance Bracketing");
                        break;
                    }
                    default: {
                        if(v1 == 4) {
                            stringBuilder0.append("Exposure+WB Bracketing");
                        }
                        else {
                            stringBuilder0.append("Unknown (");
                            stringBuilder0.append(arr_v[0]);
                            stringBuilder0.append(")");
                        }
                    }
                }
            }
            stringBuilder0.append(", Shot ");
            stringBuilder0.append(arr_v[1]);
            return stringBuilder0.toString();
        }
        return "Single Shot";
    }

    public String chS() {
    }

    public String chT() {
    }

    public String chU() {
    }

    public String chV() {
    }

    public String chW() {
    }

    public String chX() {
    }

    public String chY() {
    }

    public String chZ() {
    }

    public String chl() {
    }

    public String chm() {
    }

    public String chn() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x201, new String[]{"Off", "On"});
    }

    public String cho() {
    }

    public String chp() {
    }

    public String chq() {
    }

    public String chr() {
    }

    public String chs() {
    }

    public String cht() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x306, new String[]{"Off", "On"});
    }

    public String chu() {
    }

    public String chv() {
    }

    public String chw() {
    }

    public String chx() {
    }

    public String chy() {
    }

    public String chz() {
    }

    public String cia() {
    }

    public String cib() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

