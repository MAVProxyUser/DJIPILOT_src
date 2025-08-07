package com.adobe.xmp.options;

import com.adobe.xmp.XMPException;
import java.util.Map;

public abstract class Options {
    private Map bbs;
    private int options;

    public Options() {
    }

    public Options(int v) throws XMPException {
    }

    public void Wwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    protected abstract String cU(int arg1);

    public boolean cV(int v) {
    }

    public boolean cW(int v) {
        return (this.sX() & v) == v;
    }

    public boolean cX(int v) {
    }

    protected boolean cY(int v) {
    }

    public void cZ(int v) throws XMPException {
    }

    public void clear() {
    }

    protected void da(int v) throws XMPException {
    }

    private void db(int v) throws XMPException {
        int v1 = ~this.sS() & v;
        if(v1 == 0) {
            this.da(v);
            return;
        }
        throw new XMPException("The option bit(s) 0x" + Integer.toHexString(v1) + " are invalid!", 103);
    }

    private String dc(int v) {
    }

    @Override
    public boolean equals(Object object0) {
        return this.sX() == ((Options)object0).sX();
    }

    @Override
    public int hashCode() {
    }

    protected abstract int sS();

    public int sX() {
        return this.options;
    }

    public String sY() {
    }

    private Map sZ() {
    }

    @Override
    public String toString() {
        return "0x" + Integer.toHexString(this.options);
    }
}

