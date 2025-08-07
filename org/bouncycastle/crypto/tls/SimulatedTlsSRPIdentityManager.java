package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.agreement.srp.SRP6VerifierGenerator;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

public class SimulatedTlsSRPIdentityManager implements TlsSRPIdentityManager {
    private static final byte[] PREFIX_PASSWORD;
    private static final byte[] PREFIX_SALT;
    protected SRP6GroupParameters group;
    protected Mac mac;
    protected SRP6VerifierGenerator verifierGenerator;

    static {
    }

    public SimulatedTlsSRPIdentityManager(SRP6GroupParameters sRP6GroupParameters0, SRP6VerifierGenerator sRP6VerifierGenerator0, Mac mac0) {
        this.group = sRP6GroupParameters0;
        this.verifierGenerator = sRP6VerifierGenerator0;
        this.mac = mac0;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSRPIdentityManager
    public TlsSRPLoginParameters getLoginParameters(byte[] arr_b) {
    }

    public static SimulatedTlsSRPIdentityManager getRFC5054Default(SRP6GroupParameters sRP6GroupParameters0, byte[] arr_b) {
    }
}

