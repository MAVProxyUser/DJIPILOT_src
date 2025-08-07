package com.adobe.xmp.options;

import com.adobe.xmp.XMPException;

public final class PropertyOptions extends Options {
    public static final int ARRAY;
    public static final int NO_OPTIONS;
    public static final int STRUCT;
    public static final int bbA;
    public static final int bbB;
    public static final int bbC;
    public static final int bbD;
    public static final int bbE;
    public static final int bbF;
    public static final int bbG;
    public static final int bbH;
    public static final int bbe;
    public static final int bbz;

    public PropertyOptions() {
    }

    public PropertyOptions(int v) throws XMPException {
    }

    public PropertyOptions Llllll(boolean z) {
    }

    public PropertyOptions Lllllll(boolean z) {
        this.Wwwwwwwwwwwwwwwwww(0x1000, z);
        return this;
    }

    public PropertyOptions Llllllll(boolean z) {
        this.Wwwwwwwwwwwwwwwwww(0x800, z);
        return this;
    }

    public PropertyOptions Lllllllll(boolean z) {
        this.Wwwwwwwwwwwwwwwwww(0x400, z);
        return this;
    }

    public PropertyOptions Llllllllll(boolean z) {
    }

    public PropertyOptions Lllllllllll(boolean z) {
    }

    public PropertyOptions Llllllllllll(boolean z) {
    }

    public PropertyOptions Ooo(boolean z) {
    }

    public PropertyOptions Oooo(boolean z) {
        this.Wwwwwwwwwwwwwwwwww(0x20, z);
        return this;
    }

    public PropertyOptions Ooooo(boolean z) {
    }

    public PropertyOptions Oooooo(boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyOptions propertyOptions0) throws XMPException {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PropertyOptions propertyOptions0) {
    }

    @Override  // com.adobe.xmp.options.Options
    protected String cU(int v) {
    }

    @Override  // com.adobe.xmp.options.Options
    public void da(int v) throws XMPException {
        if((v & 0x100) > 0 && (v & 0x200) > 0) {
            throw new XMPException("IsStruct and IsArray options are mutually exclusive", 103);
        }
        if((v & 2) > 0 && (v & 0x300) > 0) {
            throw new XMPException("Structs and arrays can\'t have \"value\" options", 103);
        }
    }

    public boolean isArray() {
    }

    public boolean isSimple() {
    }

    public boolean sO() {
    }

    public boolean sP() {
    }

    public boolean sQ() {
    }

    @Override  // com.adobe.xmp.options.Options
    protected int sS() {
    }

    public boolean tg() {
    }

    public boolean th() {
        return this.cY(16);
    }

    public boolean ti() {
    }

    public boolean tj() {
    }

    public boolean tk() {
    }

    public boolean tl() {
    }

    public boolean tm() {
    }

    public boolean tn() {
    }

    public boolean tp() {
    }
}

