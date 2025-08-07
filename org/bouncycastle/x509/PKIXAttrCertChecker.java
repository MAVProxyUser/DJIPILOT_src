package org.bouncycastle.x509;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.util.Collection;
import java.util.Set;

public abstract class PKIXAttrCertChecker implements Cloneable {
    public abstract void check(X509AttributeCertificate arg1, CertPath arg2, CertPath arg3, Collection arg4) throws CertPathValidatorException;

    @Override
    public abstract Object clone();

    public abstract Set getSupportedExtensions();
}

