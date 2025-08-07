package com.dji.industry.pandora.media;

import java.util.HashMap;
import java.util.Locale;

public class MediaScannerHelper {
    public static class MediaFileType {
        public final int ceG;
        public final String mimeType;

        protected MediaFileType(int v, String s) {
        }
    }

    public static final int cdA;
    public static final int cdB;
    public static final int cdC;
    public static final int cdD;
    public static final int cdE;
    public static final int cdF;
    public static final int cdG;
    public static final int cdH;
    public static final int cdI;
    public static final int cdJ;
    private static final int cdK;
    private static final int cdL;
    public static final int cdM;
    public static final int cdN;
    private static final int cdO;
    private static final int cdP;
    public static final int cdQ;
    public static final int cdR;
    public static final int cdS;
    public static final int cdT;
    public static final int cdU;
    public static final int cdV;
    private static final int cdW;
    private static final int cdX;
    public static final int cdY;
    public static final int cdZ;
    public static final int cdi;
    public static final int cdj;
    public static final int cdk;
    public static final int cdm;
    public static final int cdn;
    public static final int cdo;
    public static final int cdp;
    public static final int cdq;
    public static final int cdr;
    public static final int cds;
    private static final int cdt;
    private static final int cdu;
    public static final int cdv;
    public static final int cdw;
    public static final int cdx;
    private static final int cdy;
    private static final int cdz;
    public static final int ceA;
    private static final HashMap ceB;
    private static final HashMap ceC;
    private static final HashMap ceD;
    private static final HashMap ceE;
    private static final HashMap ceF;
    public static final int cea;
    public static final int ceb;
    public static final int cec;
    public static final int ced;
    public static final int cee;
    public static final int cef;
    public static final int ceg;
    public static final int ceh;
    private static final int cei;
    private static final int cej;
    public static final int cek;
    public static final int cel;
    public static final int cem;
    public static final int cen;
    private static final int ceo;
    private static final int cep;
    public static final int ceq;
    private static final int cer;
    private static final int ces;
    public static final int cet;
    public static final int ceu;
    public static final int cev;
    public static final int cew;
    public static final int cex;
    public static final int cey;
    public static final int cez;

    static {
    }

    public static int Illl(String s, String s1) {
        if(s1 != null) {
            Integer integer0 = (Integer)MediaScannerHelper.ceE.get(s1);
            if(integer0 != null) {
                return (int)integer0;
            }
        }
        int v = s.lastIndexOf(46);
        if(v > 0) {
            Integer integer1 = (Integer)MediaScannerHelper.ceD.get(s.substring(v + 1).toUpperCase(Locale.ROOT));
            return integer1 == null ? 0x3000 : ((int)integer1);
        }
        return 0x3000;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1) {
    }

    public static MediaFileType cN(String s) {
        int v = s.lastIndexOf(46);
        return v >= 0 ? ((MediaFileType)MediaScannerHelper.ceB.get(s.substring(v + 1).toUpperCase(Locale.ROOT))) : null;
    }

    public static boolean cO(String s) {
    }

    public static String cP(String s) {
        int v = s.lastIndexOf(0x2F);
        if(v >= 0 && v + 1 < s.length()) {
            s = s.substring(v + 1);
        }
        int v1 = s.lastIndexOf(46);
        return v1 <= 0 ? s : s.substring(0, v1);
    }

    public static int cQ(String s) {
        Integer integer0 = (Integer)MediaScannerHelper.ceC.get(s);
        return integer0 == null ? 0 : ((int)integer0);
    }

    public static String cR(String s) {
    }

    public static boolean ft(int v) {
    }

    public static boolean fu(int v) {
    }

    public static boolean fv(int v) {
        return v >= 0x1F && v <= 36 || v >= 300 && v <= 309;
    }

    public static boolean fw(int v) {
        return v >= 300 && v <= 309;
    }

    public static boolean fx(int v) {
    }

    public static boolean fy(int v) {
    }

    public static String fz(int v) {
    }
}

