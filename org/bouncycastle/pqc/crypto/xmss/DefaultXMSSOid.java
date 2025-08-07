package org.bouncycastle.pqc.crypto.xmss;

import java.util.Map;

public final class DefaultXMSSOid implements XMSSOid {
    private final int oid;
    private static final Map oidLookupTable;
    private final String stringRepresentation;

    static {
    }

    private DefaultXMSSOid(int v, String s) {
    }

    private static String createKey(String s, int v, int v1, int v2, int v3) {
        if(s != null) {
            return s + "-" + v + "-" + v1 + "-" + v2 + "-" + v3;
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSOid
    public int getOid() {
        return this.oid;
    }

    public static DefaultXMSSOid lookup(String s, int v, int v1, int v2, int v3) {
        if(s != null) {
            String s1 = DefaultXMSSOid.createKey(s, v, v1, v2, v3);
            return (DefaultXMSSOid)DefaultXMSSOid.oidLookupTable.get(s1);
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override  // org.bouncycastle.pqc.crypto.xmss.XMSSOid
    public String toString() {
    }
}

