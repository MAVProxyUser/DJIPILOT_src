package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

abstract class DigestAlgorithmProvider extends AlgorithmProvider {
    protected void addHMACAlgorithm(ConfigurableProvider configurableProvider0, String s, String s1, String s2) {
    }

    protected void addHMACAlias(ConfigurableProvider configurableProvider0, String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }
}

