package org.bouncycastle.jcajce.provider.util;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

public abstract class AsymmetricAlgorithmProvider extends AlgorithmProvider {
    protected void addSignatureAlgorithm(ConfigurableProvider configurableProvider0, String s, String s1, String s2, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    protected void registerOid(ConfigurableProvider configurableProvider0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter0) {
        configurableProvider0.addAlgorithm("Alg.Alias.KeyFactory." + aSN1ObjectIdentifier0, s);
        configurableProvider0.addAlgorithm("Alg.Alias.KeyPairGenerator." + aSN1ObjectIdentifier0, s);
        configurableProvider0.addKeyInfoConverter(aSN1ObjectIdentifier0, asymmetricKeyInfoConverter0);
    }

    protected void registerOidAlgorithmParameterGenerator(ConfigurableProvider configurableProvider0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    protected void registerOidAlgorithmParameters(ConfigurableProvider configurableProvider0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }
}

