package com.dji.realname.util;

import android.content.Context;
import android.util.Base64;
import dji.midware.data.config.P3.ProductType;
import dji.midware.util.BytesUtil;
import java.security.SignatureException;
import java.util.Locale;

public class RealNameUtils {
    private static final String HMAC_SHA1_ALGORITHM;
    private static final String hjo;
    private static final String hjp;

    public static boolean FM() {
    }

    public static boolean Illlllllllllll(Context context0) {
    }

    public static int Kkkkkkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    public static byte[] Xxxxx(String s, String s1) throws SignatureException {
    }

    public static byte[] Xxxxxx(String s, String s1) throws SignatureException {
    }

    public static String Xxxxxxx(String s, String s1) {
        try {
            return Base64.encodeToString(RealNameUtils.Xxxxxx(s, s1), 2);
        }
        catch(SignatureException signatureException0) {
            signatureException0.printStackTrace();
            return Base64.encodeToString(new byte[0], 2);
        }
    }

    public static String Xxxxxxxx(String s, String s1) {
    }

    public static String Xxxxxxxxx(String s, String s1) {
        try {
            return BytesUtil.Llllllll(RealNameUtils.Xxxxx(s, s1)).toUpperCase(Locale.ENGLISH);
        }
        catch(SignatureException signatureException0) {
            signatureException0.printStackTrace();
            return "";
        }
    }

    public static String bA(Context context0) {
    }

    public static String oY(String s) {
    }

    class com.dji.realname.util.RealNameUtils.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$ProductType;

        static {
            com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType = new int[ProductType.values().length];
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.N1.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.A3.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.N3.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.KumquatS.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.KumquatX.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Pomato.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Tomato.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Potato.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.litchiC.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.litchiS.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.litchiX.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.P34K.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.BigBanana.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Orange.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Orange2.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Olives.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.OrangeCV600.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.OrangeRAW.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM820.ordinal()] = 19;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM820PRO.ordinal()] = 20;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.M200.ordinal()] = 21;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.M210.ordinal()] = 22;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.M210RTK.ordinal()] = 23;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM420.ordinal()] = 24;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM420PRO.ordinal()] = 25;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM420PRO_RTK.ordinal()] = 26;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM430PRO_RTK.ordinal()] = 27;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.AG405.ordinal()] = 28;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.realname.util.RealNameUtils.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Mammoth.ordinal()] = 29;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

