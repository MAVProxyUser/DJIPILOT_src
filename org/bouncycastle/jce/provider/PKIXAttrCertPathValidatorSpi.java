package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class PKIXAttrCertPathValidatorSpi extends CertPathValidatorSpi {
    private final JcaJceHelper helper;

    @Override
    public CertPathValidatorResult engineValidate(CertPath certPath0, CertPathParameters certPathParameters0) throws CertPathValidatorException, InvalidAlgorithmParameterException {
    }
}

