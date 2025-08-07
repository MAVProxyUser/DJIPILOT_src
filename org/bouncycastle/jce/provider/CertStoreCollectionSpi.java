package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.security.cert.CollectionCertStoreParameters;
import java.util.Collection;

public class CertStoreCollectionSpi extends CertStoreSpi {
    private CollectionCertStoreParameters params;

    public CertStoreCollectionSpi(CertStoreParameters certStoreParameters0) throws InvalidAlgorithmParameterException {
        super(certStoreParameters0);
        if((certStoreParameters0 instanceof CollectionCertStoreParameters)) {
            this.params = (CollectionCertStoreParameters)certStoreParameters0;
            return;
        }
        throw new InvalidAlgorithmParameterException("org.bouncycastle.jce.provider.CertStoreCollectionSpi: parameter must be a CollectionCertStoreParameters object\n" + certStoreParameters0.toString());
    }

    @Override
    public Collection engineGetCRLs(CRLSelector cRLSelector0) throws CertStoreException {
    }

    @Override
    public Collection engineGetCertificates(CertSelector certSelector0) throws CertStoreException {
    }
}

