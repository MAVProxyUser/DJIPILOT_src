package org.bouncycastle.pqc.crypto.rainbow.util;

public class GF2Field {
    public static final int MASK;
    static final short[] exps;
    static final short[] logs;

    static {
    }

    public static short addElem(short v, short v1) {
    }

    public static short getExp(short v) {
    }

    public static short getLog(short v) {
        return GF2Field.logs[v];
    }

    public static short invElem(short v) {
        return v == 0 ? 0 : GF2Field.exps[0xFF - GF2Field.logs[v]];
    }

    public static short multElem(short v, short v1) {
    }
}

