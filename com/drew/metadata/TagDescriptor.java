package com.drew.metadata;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TagDescriptor {
    static final boolean $assertionsDisabled;
    protected final Directory hrk;

    static {
    }

    public TagDescriptor(Directory directory0) {
    }

    protected static String Kkkkkkkkkkkkkkkkkkkk(double f) {
    }

    protected static String Kkkkkkkkkkkkkkkkkkkkk(double f) {
    }

    protected String Kkkkkkkkkkkkkkkkkkkkkkkk(int v, String s) {
    }

    protected String Kkkkkkkkkkkkkkkkkkkkkkkkk(int v, String s) {
    }

    protected String Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v, String s) {
    }

    protected String Wwwwwwwwwwwwwwwwwwwwww(short v) {
    }

    protected String Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    protected String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Charset charset0) {
    }

    protected String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String[] arr_s) {
    }

    protected String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String[] arr_s) {
    }

    protected String aL(int v, int v1) {
    }

    protected String aM(int v, int v1) {
    }

    public String zL(int v) {
        Object object0 = this.hrk.getObject(v);
        if(object0 == null) {
            return null;
        }
        if(object0.getClass().isArray()) {
            int v1 = Array.getLength(object0);
            if(v1 > 16) {
                return String.format("[%d values]", v1);
            }
        }
        return (object0 instanceof Date) ? new SimpleDateFormat("EEE MMM dd HH:mm:ss Z yyyy").format(((Date)object0)).replaceAll("([0-9]{2} [^ ]+)$", ":$1") : this.hrk.getString(v);
    }

    protected String zM(int v) {
    }

    protected String zN(int v) {
    }

    protected String zO(int v) {
    }

    protected String zP(int v) {
    }

    protected String zQ(int v) {
    }

    protected String zR(int v) {
    }

    protected String zS(int v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, 1, new String[]{"Top, left side (Horizontal / normal)", "Top, right side (Mirror horizontal)", "Bottom, right side (Rotate 180)", "Bottom, left side (Mirror vertical)", "Left side, top (Mirror horizontal and rotate 270 CW)", "Right side, top (Rotate 90 CW)", "Right side, bottom (Mirror horizontal and rotate 90 CW)", "Left side, bottom (Rotate 270 CW)"});
    }

    protected String zT(int v) {
    }
}

