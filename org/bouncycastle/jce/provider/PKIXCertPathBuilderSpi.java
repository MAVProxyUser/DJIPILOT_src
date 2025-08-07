package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.X509Certificate;
import java.util.List;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;

public class PKIXCertPathBuilderSpi extends CertPathBuilderSpi {
    private Exception certPathException;

    protected CertPathBuilderResult build(X509Certificate x509Certificate0, PKIXExtendedBuilderParameters pKIXExtendedBuilderParameters0, List list0) {
    }

    @Override
    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters0) throws CertPathBuilderException, InvalidAlgorithmParameterException {
    }
}

