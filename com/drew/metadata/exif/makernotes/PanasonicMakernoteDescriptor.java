package com.drew.metadata.exif.makernotes;

import com.drew.lang.Charsets;
import com.drew.metadata.Face;
import com.drew.metadata.TagDescriptor;

public class PanasonicMakernoteDescriptor extends TagDescriptor {
    private static final String[] hJE;

    static {
    }

    public PanasonicMakernoteDescriptor(PanasonicMakernoteDirectory panasonicMakernoteDirectory0) {
    }

    private String Af(int v) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Face[] arr_face) {
        if(arr_face == null) {
            return null;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < arr_face.length; ++v) {
            stringBuilder0.append("Face ");
            stringBuilder0.append(v + 1);
            stringBuilder0.append(": ");
            stringBuilder0.append(arr_face[v].toString());
            stringBuilder0.append("\n");
        }
        return stringBuilder0.length() <= 0 ? null : stringBuilder0.substring(0, stringBuilder0.length() - 1);
    }

    public String cdY() {
    }

    public String ceA() {
    }

    public String cei() {
    }

    public String cfD() {
    }

    public String cfG() {
    }

    public String cgF() {
    }

    public String cgG() {
    }

    public String cgI() {
    }

    public String cgb() {
    }

    public String cgi() {
    }

    public String cgl() {
    }

    public String cgo() {
    }

    public String cgs() {
    }

    public String chC() {
    }

    public String chD() {
    }

    public String chU() {
    }

    public String chZ() {
    }

    public String cia() {
    }

    public String cig() {
    }

    public String cjS() {
    }

    public String cjT() {
    }

    public String cjU() {
    }

    public String cjV() {
    }

    public String cjW() {
    }

    public String cjX() {
    }

    public String cjY() {
    }

    public String cjZ() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(93, new String[]{"Off", "Low", "Standard", "High"});
    }

    public String ckA() {
    }

    public String ckB() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(40, 1, new String[]{"Off", "Warm", "Cool", "Black & White", "Sepia"});
    }

    public String ckC() {
    }

    public String ckD() {
    }

    public String ckE() {
    }

    public String ckF() {
    }

    public String ckG() {
    }

    public String ckH() {
    }

    public String ckI() {
    }

    public String ckJ() {
    }

    public String ckK() {
    }

    public String ckL() {
    }

    public String ckM() {
    }

    public String ckN() {
    }

    public String ckO() {
    }

    public String cka() {
    }

    public String ckb() {
        return PanasonicMakernoteDescriptor.ps(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(105, Charsets.UTF_8));
    }

    public String ckc() {
    }

    public String ckd() {
    }

    public String cke() {
    }

    public String ckf() {
    }

    public String ckg() {
    }

    public String ckh() {
    }

    public String cki() {
    }

    public String ckj() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x79, new String[]{"Off", "Low", "Standard", "High"});
    }

    public String ckk() {
    }

    public String ckl() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x89, new String[]{"Auto", "Standard or Custom", "Vivid", "Natural", "Monochrome", "Scenery", "Portrait"});
    }

    public String ckm() {
        Integer integer0 = ((PanasonicMakernoteDirectory)this.hrk).zA(140);
        return integer0 == null ? null : String.valueOf(integer0.shortValue());
    }

    public String ckn() {
        Integer integer0 = ((PanasonicMakernoteDirectory)this.hrk).zA(0x8D);
        return integer0 == null ? null : String.valueOf(integer0.shortValue());
    }

    public String cko() {
    }

    public String ckp() {
    }

    public String ckq() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x93, new String[]{"Off", "Left to Right", "Right to Left", "Top to Bottom", "Bottom to Top"});
    }

    public String ckr() {
    }

    public String cks() {
    }

    public String ckt() {
    }

    public String cku() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xAB, new String[]{"Off", "On"});
    }

    public String ckv() {
    }

    public String ckw() {
    }

    public String ckx() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x70, new String[]{"Off", 0, "Auto", "On"});
    }

    public String cky() {
    }

    public String ckz() {
    }

    private static String ps(String s) {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

