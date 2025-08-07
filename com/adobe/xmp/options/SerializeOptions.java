package com.adobe.xmp.options;

import com.adobe.xmp.XMPException;

public final class SerializeOptions extends Options {
    public static final int bbI;
    public static final int bbJ;
    public static final int bbK;
    public static final int bbL;
    public static final int bbM;
    public static final int bbN;
    public static final int bbO;
    public static final int bbP;
    private static final int bbQ;
    private static final int bbR;
    public static final int bbS;
    public static final int bbT;
    public static final int bbU;
    private static final int bbV;
    private int bbW;
    private boolean bbX;
    private String indent;
    private String newline;
    private int padding;

    public SerializeOptions() {
        this.padding = 0x800;
        this.newline = "\n";
        this.indent = "  ";
        this.bbW = 0;
        this.bbX = false;
    }

    public SerializeOptions(int v) throws XMPException {
        super(v);
        this.padding = 0x800;
        this.newline = "\n";
        this.indent = "  ";
        this.bbW = 0;
        this.bbX = false;
    }

    public SerializeOptions Ll(boolean z) {
        this.Wwwwwwwwwwwwwwwwww(0x40, z);
        return this;
    }

    public SerializeOptions Lll(boolean z) {
        this.Wwwwwwwwwwwwwwwwww(0x20, z);
        return this;
    }

    public SerializeOptions Llll(boolean z) {
    }

    public SerializeOptions Lllll(boolean z) {
    }

    public SerializeOptions OO0000000(String s) {
    }

    public SerializeOptions OO00000000(String s) {
    }

    public SerializeOptions Uuuuuuu(boolean z) {
    }

    public SerializeOptions Uuuuuuuu(boolean z) {
    }

    public SerializeOptions Uuuuuuuuu(boolean z) {
    }

    public SerializeOptions Uuuuuuuuuu(boolean z) {
    }

    public SerializeOptions Uuuuuuuuuuu(boolean z) {
    }

    public SerializeOptions Uuuuuuuuuuuu(boolean z) {
    }

    @Override  // com.adobe.xmp.options.Options
    protected String cU(int v) {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        try {
            Object object0 = new SerializeOptions(this.sX());
            ((SerializeOptions)object0).dd(this.bbW);
            ((SerializeOptions)object0).OO00000000(this.indent);
            ((SerializeOptions)object0).OO0000000(this.newline);
            ((SerializeOptions)object0).de(this.padding);
            return object0;
        }
        catch(XMPException unused_ex) {
            return null;
        }
    }

    public SerializeOptions dd(int v) {
    }

    public SerializeOptions de(int v) {
    }

    public String getEncoding() {
    }

    // String Decryptor: 2 succeeded, 0 failed
    public String getIndent() {
        return this.indent;
    }

    public int getPadding() {
    }

    @Override  // com.adobe.xmp.options.Options
    protected int sS() {
        return 0x3370;
    }

    public int tA() {
        return this.bbW;
    }

    public String tB() {
    }

    public boolean tC() {
    }

    public boolean tq() {
    }

    public boolean tr() {
    }

    public boolean ts() {
    }

    public boolean tt() {
        return this.cY(0x40);
    }

    public boolean tu() {
    }

    public boolean tv() {
    }

    public boolean tw() {
    }

    public boolean tx() {
    }

    public boolean ty() {
        return (this.sX() & 3) == 2;
    }

    public boolean tz() {
    }
}

