package org.bouncycastle.cms.jcajce;

import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;

public class JceAlgorithmIdentifierConverter {
    private EnvelopedDataHelper helper;
    private SecureRandom random;

    public AlgorithmParameters getAlgorithmParameters(AlgorithmIdentifier algorithmIdentifier0) throws CMSException {
        if(algorithmIdentifier0.getParameters() == null) {
            return null;
        }
        try {
            AlgorithmParameters algorithmParameters0 = this.helper.createAlgorithmParameters(algorithmIdentifier0.getAlgorithm());
            CMSUtils.loadParameters(algorithmParameters0, algorithmIdentifier0.getParameters());
            return algorithmParameters0;
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            throw new CMSException("can\'t find parameters for algorithm", noSuchAlgorithmException0);
        }
        catch(NoSuchProviderException noSuchProviderException0) {
            throw new CMSException("can\'t find provider for algorithm", noSuchProviderException0);
        }
    }

    public JceAlgorithmIdentifierConverter setProvider(String s) {
    }

    public JceAlgorithmIdentifierConverter setProvider(Provider provider0) {
        this.helper = new EnvelopedDataHelper(new ProviderJcaJceExtHelper(provider0));
        return this;
    }
}

