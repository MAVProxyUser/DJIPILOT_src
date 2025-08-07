package com.adobe.xmp.options;

import com.adobe.xmp.XMPException;

public final class AliasOptions extends Options {
    public static final int bbj;
    public static final int bbk;
    public static final int bbl;
    public static final int bbm;
    public static final int bbn;

    public AliasOptions() {
    }

    public AliasOptions(int v) throws XMPException {
        super(v);
    }

    public AliasOptions Sssssss(boolean z) {
    }

    public AliasOptions Ssssssss(boolean z) {
    }

    public AliasOptions Sssssssss(boolean z) {
    }

    public AliasOptions Ssssssssss(boolean z) {
    }

    @Override  // com.adobe.xmp.options.Options
    protected String cU(int v) {
    }

    public boolean isArray() {
        return this.cY(0x200);
    }

    public boolean isSimple() {
    }

    public boolean sO() {
        return this.cY(0x400);
    }

    public boolean sP() {
    }

    public boolean sQ() {
        return this.cY(0x1000);
    }

    public PropertyOptions sR() throws XMPException {
    }

    @Override  // com.adobe.xmp.options.Options
    protected int sS() {
    }
}

