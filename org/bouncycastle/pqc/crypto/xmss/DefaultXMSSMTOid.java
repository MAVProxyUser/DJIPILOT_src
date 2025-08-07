package org.bouncycastle.pqc.crypto.xmss;

import java.util.Map;

public final class DefaultXMSSMTOid implements XMSSOid {
    private final int oid;
    private static final Map oidLookupTable;
    private final String stringRepresentation;

    static {
    }

    private DefaultXMSSMTOid(int v, String s) {
    }

    private static String createKey(String s, int v, int v1, int v2, int v3, int v4) {
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSOid
    public int getOid() {
    }

    public static DefaultXMSSMTOid lookup(String s, int v, int v1, int v2, int v3, int v4) {
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSOid
    public String toString() {
        return this.stringRepresentation;
    }
}

