package org.bouncycastle.crypto.tls;

import java.security.SecureRandom;
import org.bouncycastle.crypto.prng.RandomGenerator;

abstract class AbstractTlsContext implements TlsContext {
    private ProtocolVersion clientVersion;
    private static long counter;
    private RandomGenerator nonceRandom;
    private SecureRandom secureRandom;
    private SecurityParameters securityParameters;
    private ProtocolVersion serverVersion;
    private TlsSession session;
    private Object userObject;

    static {
    }

    AbstractTlsContext(SecureRandom secureRandom0, SecurityParameters securityParameters0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public byte[] exportKeyingMaterial(String s, byte[] arr_b, int v) {
        if(arr_b != null && !TlsUtils.isValidUint16(arr_b.length)) {
            throw new IllegalArgumentException("\'context_value\' must have length less than 2^16 (or be null)");
        }
        SecurityParameters securityParameters0 = this.getSecurityParameters();
        byte[] arr_b1 = securityParameters0.getClientRandom();
        byte[] arr_b2 = securityParameters0.getServerRandom();
        int v1 = arr_b == null ? arr_b1.length + arr_b2.length : arr_b1.length + arr_b2.length + (arr_b.length + 2);
        byte[] arr_b3 = new byte[v1];
        System.arraycopy(arr_b1, 0, arr_b3, 0, arr_b1.length);
        System.arraycopy(arr_b2, 0, arr_b3, arr_b1.length, arr_b2.length);
        int v2 = arr_b1.length + arr_b2.length;
        if(arr_b != null) {
            TlsUtils.writeUint16(arr_b.length, arr_b3, v2);
            System.arraycopy(arr_b, 0, arr_b3, v2 + 2, arr_b.length);
            v2 = v2 + 2 + arr_b.length;
        }
        if(v2 == v1) {
            return TlsUtils.PRF(this, securityParameters0.getMasterSecret(), s, arr_b3, v);
        }
        throw new IllegalStateException("error in calculation of seed for export");
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public ProtocolVersion getClientVersion() {
        return this.clientVersion;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public RandomGenerator getNonceRandomGenerator() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public TlsSession getResumableSession() {
        return this.session;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public SecureRandom getSecureRandom() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public SecurityParameters getSecurityParameters() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public ProtocolVersion getServerVersion() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public Object getUserObject() {
    }

    private static long nextCounterValue() {
    }

    void setClientVersion(ProtocolVersion protocolVersion0) {
    }

    void setResumableSession(TlsSession tlsSession0) {
    }

    void setServerVersion(ProtocolVersion protocolVersion0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public void setUserObject(Object object0) {
    }
}

