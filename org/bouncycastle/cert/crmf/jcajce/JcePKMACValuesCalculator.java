package org.bouncycastle.cert.crmf.jcajce;

import java.security.MessageDigest;
import java.security.Provider;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cert.crmf.PKMACValuesCalculator;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.ProviderJcaJceHelper;

public class JcePKMACValuesCalculator implements PKMACValuesCalculator {
    private MessageDigest digest;
    private CRMFHelper helper;
    private Mac mac;

    public JcePKMACValuesCalculator() {
        this.helper = new CRMFHelper(new DefaultJcaJceHelper());
    }

    @Override  // org.bouncycastle.cert.crmf.PKMACValuesCalculator
    public byte[] calculateDigest(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.cert.crmf.PKMACValuesCalculator
    public byte[] calculateMac(byte[] arr_b, byte[] arr_b1) throws CRMFException {
    }

    public JcePKMACValuesCalculator setProvider(String s) {
    }

    public JcePKMACValuesCalculator setProvider(Provider provider0) {
        this.helper = new CRMFHelper(new ProviderJcaJceHelper(provider0));
        return this;
    }

    @Override  // org.bouncycastle.cert.crmf.PKMACValuesCalculator
    public void setup(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) throws CRMFException {
    }
}

