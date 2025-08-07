package org.bouncycastle.crypto.tls;

import java.math.BigInteger;
import java.util.Vector;
import org.bouncycastle.crypto.agreement.srp.SRP6StandardGroups;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

public class DefaultTlsSRPGroupVerifier implements TlsSRPGroupVerifier {
    protected static final Vector DEFAULT_GROUPS;
    protected Vector groups;

    static {
        DefaultTlsSRPGroupVerifier.DEFAULT_GROUPS = new Vector();
        DefaultTlsSRPGroupVerifier.DEFAULT_GROUPS.addElement(SRP6StandardGroups.rfc5054_1024);
        DefaultTlsSRPGroupVerifier.DEFAULT_GROUPS.addElement(SRP6StandardGroups.rfc5054_1536);
        DefaultTlsSRPGroupVerifier.DEFAULT_GROUPS.addElement(SRP6StandardGroups.rfc5054_2048);
        DefaultTlsSRPGroupVerifier.DEFAULT_GROUPS.addElement(SRP6StandardGroups.rfc5054_3072);
        DefaultTlsSRPGroupVerifier.DEFAULT_GROUPS.addElement(SRP6StandardGroups.rfc5054_4096);
        DefaultTlsSRPGroupVerifier.DEFAULT_GROUPS.addElement(SRP6StandardGroups.rfc5054_6144);
        DefaultTlsSRPGroupVerifier.DEFAULT_GROUPS.addElement(SRP6StandardGroups.rfc5054_8192);
    }

    public DefaultTlsSRPGroupVerifier() {
    }

    public DefaultTlsSRPGroupVerifier(Vector vector0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSRPGroupVerifier
    public boolean accept(SRP6GroupParameters sRP6GroupParameters0) {
    }

    protected boolean areGroupsEqual(SRP6GroupParameters sRP6GroupParameters0, SRP6GroupParameters sRP6GroupParameters1) {
    }

    protected boolean areParametersEqual(BigInteger bigInteger0, BigInteger bigInteger1) {
    }
}

