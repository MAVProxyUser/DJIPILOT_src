package com.drew.metadata.exif;

import com.drew.lang.Rational;
import com.drew.metadata.Directory;
import com.drew.metadata.TagDescriptor;
import java.io.UnsupportedEncodingException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map.Entry;

public abstract class ExifDescriptorBase extends TagDescriptor {
    private final boolean hrB;

    public ExifDescriptorBase(Directory directory0) {
        super(directory0);
        this.hrB = true;
    }

    private static String Wwwwww(int[] arr_v) {
    }

    public String cdA() {
    }

    public String cdB() {
    }

    public String cdC() {
    }

    public String cdD() {
    }

    public String cdE() {
    }

    public String cdF() {
    }

    public String cdG() {
    }

    public String cdH() {
    }

    public String cdI() {
    }

    public String cdJ() {
    }

    public String cdK() {
        String s = this.hrk.getString(279);
        return s == null ? null : s + " bytes";
    }

    public String cdL() {
        Integer integer0 = this.hrk.zA(0x106);
        if(integer0 == null) {
            return null;
        }
        switch(((int)integer0)) {
            case 0: {
                return "WhiteIsZero";
            }
            case 1: {
                return "BlackIsZero";
            }
            case 2: {
                return "RGB";
            }
            case 3: {
                return "RGB Palette";
            }
            case 4: {
                return "Transparency Mask";
            }
            case 5: {
                return "CMYK";
            }
            case 6: {
                return "YCbCr";
            }
            case 8: {
                return "CIELab";
            }
            case 9: {
                return "ICCLab";
            }
            case 10: {
                return "ITULab";
            }
            case 0x8023: {
                return "Color Filter Array";
            }
            case 0x804C: {
                return "Pixar LogL";
            }
            case 0x804D: {
                return "Pixar LogLuv";
            }
            case 0x807C: {
                return "Linear Raw";
            }
            default: {
                return "Unknown colour space";
            }
        }
    }

    public String cdM() {
        String s = this.hrk.getString(0x102);
        return s == null ? null : s + " bits/component/pixel";
    }

    public String cdN() {
    }

    public String cdO() {
    }

    public String cdP() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xFE, 0, new String[]{"Full-resolution image", "Reduced-resolution image", "Single page of multi-page image", "Single page of multi-page reduced-resolution image", "Transparency mask", "Transparency mask of reduced-resolution image", "Transparency mask of multi-page image", "Transparency mask of reduced-resolution multi-page image"});
    }

    public String cdQ() {
    }

    public String cdR() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x107, 1, new String[]{"No dithering or halftoning", "Ordered dither or halftone", "Randomized dither"});
    }

    public String cdS() {
    }

    public String cdT() {
    }

    public String cdU() {
    }

    public String cdV() {
    }

    public String cdW() {
    }

    public String cdX() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xA409, new String[]{"None", "Low saturation", "High saturation"});
    }

    public String cdY() {
    }

    public String cdZ() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xA407, new String[]{"None", "Low gain up", "Low gain down", "High gain up", "High gain down"});
    }

    public String cds() {
    }

    public String cdt() {
    }

    public String cdu() {
    }

    public String cdv() {
    }

    public String cdw() {
    }

    public String cdx() {
        Rational rational0 = this.hrk.zH(282);
        if(rational0 == null) {
            return null;
        }
        String s = this.cdA();
        return String.format("%s dots per %s", rational0.toSimpleString(true), (s == null ? "unit" : s.toLowerCase()));
    }

    public String cdy() {
    }

    public String cdz() {
    }

    public String ceA() {
    }

    public String ceB() {
    }

    public String ceC() {
        Rational rational0 = this.hrk.zH(0x9206);
        return rational0 == null ? null : new DecimalFormat("0.0##").format(rational0.doubleValue()) + " metres";
    }

    public String ceD() {
    }

    public String ceE() {
    }

    public String ceF() {
    }

    public String ceG() {
    }

    public String ceH() {
    }

    public String ceI() {
    }

    public String ceJ() {
    }

    public String cea() {
    }

    public String ceb() {
    }

    public String cec() {
    }

    public String ced() {
    }

    public String cee() {
    }

    public String cef() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xA401, new String[]{"Normal process", "Custom process"});
    }

    public String ceg() {
        byte[] arr_b = this.hrk.getByteArray(37510);
        if(arr_b == null) {
            return null;
        }
        if(arr_b.length == 0) {
            return "";
        }
        HashMap hashMap0 = new HashMap();
        hashMap0.put("ASCII", System.getProperty("file.encoding"));
        hashMap0.put("UNICODE", "UTF-16LE");
        hashMap0.put("JIS", "Shift-JIS");
        try {
            if(arr_b.length >= 10) {
                String s = new String(arr_b, 0, 10);
                for(Object object0: hashMap0.entrySet()) {
                    String s1 = (String)((Map.Entry)object0).getKey();
                    String s2 = (String)((Map.Entry)object0).getValue();
                    if(!s.startsWith(s1)) {
                        continue;
                    }
                    int v = s1.length();
                    while(v < 10) {
                        switch(arr_b[v]) {
                            case 0: 
                            case 0x20: {
                                goto label_21;
                            }
                        }
                        return new String(arr_b, v, arr_b.length - v, s2).trim();
                    label_21:
                        ++v;
                    }
                    return new String(arr_b, 10, arr_b.length - 10, s2).trim();
                }
            }
            return new String(arr_b, System.getProperty("file.encoding")).trim();
        }
        catch(UnsupportedEncodingException unused_ex) {
            return null;
        }
    }

    public String ceh() {
    }

    public String cei() {
    }

    public String cej() {
    }

    public String cek() {
    }

    public String cel() {
    }

    public String cem() {
        byte[] arr_b = this.hrk.getByteArray(0x828E);
        if(arr_b == null) {
            return null;
        }
        int[] arr_v = this.hrk.getIntArray(0x828D);
        if(arr_v == null) {
            return String.format("Repeat Pattern not found for CFAPattern (%s)", super.zL(0x828E));
        }
        if(arr_v.length == 2 && arr_b.length == arr_v[0] * arr_v[1]) {
            int[] arr_v1 = new int[arr_b.length + 2];
            arr_v1[0] = arr_v[0];
            arr_v1[1] = arr_v[1];
            for(int v = 0; v < arr_b.length; ++v) {
                arr_v1[v + 2] = arr_b[v] & 0xFF;
            }
            return ExifDescriptorBase.Wwwwww(arr_v1);
        }
        return String.format("Unknown Pattern (%s)", super.zL(0x828E));
    }

    public String cen() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xA300, 1, new String[]{"Film Scanner", "Reflection Print Scanner", "Digital Still Camera (DSC)"});
    }

    public String ceo() {
    }

    public String cep() {
    }

    public String ceq() {
    }

    public String cer() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(34850, 1, new String[]{"Manual control", "Program normal", "Aperture priority", "Shutter priority", "Program creative (slow program)", "Program action (high-speed program)", "Portrait mode", "Landscape mode"});
    }

    public String ces() {
    }

    public String cet() {
    }

    public String ceu() {
    }

    public String cev() {
    }

    public String cew() {
    }

    public String cex() {
    }

    public String cey() {
    }

    public String cez() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }

    private String zU(int v) {
    }

    private int[] zV(int v) {
    }
}

