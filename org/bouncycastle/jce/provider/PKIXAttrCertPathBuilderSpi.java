package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Principal;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jcajce.PKIXCertStoreSelector;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters.Builder;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jce.exception.ExtCertPathBuilderException;
import org.bouncycastle.x509.ExtendedPKIXBuilderParameters;
import org.bouncycastle.x509.ExtendedPKIXParameters;
import org.bouncycastle.x509.X509AttributeCertStoreSelector;
import org.bouncycastle.x509.X509AttributeCertificate;
import org.bouncycastle.x509.X509CertStoreSelector;

public class PKIXAttrCertPathBuilderSpi extends CertPathBuilderSpi {
    private Exception certPathException;

    private CertPathBuilderResult build(X509AttributeCertificate x509AttributeCertificate0, X509Certificate x509Certificate0, PKIXExtendedBuilderParameters pKIXExtendedBuilderParameters0, List list0) {
    }

    @Override
    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters0) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        Collection collection0;
        PKIXExtendedBuilderParameters pKIXExtendedBuilderParameters0;
        if(!(certPathParameters0 instanceof PKIXBuilderParameters) && !(certPathParameters0 instanceof ExtendedPKIXBuilderParameters) && !(certPathParameters0 instanceof PKIXExtendedBuilderParameters)) {
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + PKIXExtendedBuilderParameters.class.getName() + ".");
        }
        List list0 = new ArrayList();
        if((certPathParameters0 instanceof PKIXBuilderParameters)) {
            Builder pKIXExtendedBuilderParameters$Builder0 = new Builder(((PKIXBuilderParameters)certPathParameters0));
            if((certPathParameters0 instanceof ExtendedPKIXParameters)) {
                pKIXExtendedBuilderParameters$Builder0.addExcludedCerts(((ExtendedPKIXBuilderParameters)certPathParameters0).getExcludedCerts());
                pKIXExtendedBuilderParameters$Builder0.setMaxPathLength(((ExtendedPKIXBuilderParameters)certPathParameters0).getMaxPathLength());
                list0 = ((ExtendedPKIXBuilderParameters)certPathParameters0).getStores();
            }
            pKIXExtendedBuilderParameters0 = pKIXExtendedBuilderParameters$Builder0.build();
        }
        else {
            pKIXExtendedBuilderParameters0 = (PKIXExtendedBuilderParameters)certPathParameters0;
        }
        ArrayList arrayList0 = new ArrayList();
        PKIXCertStoreSelector pKIXCertStoreSelector0 = pKIXExtendedBuilderParameters0.getBaseParameters().getTargetConstraints();
        if((pKIXCertStoreSelector0 instanceof X509AttributeCertStoreSelector)) {
            try {
                collection0 = PKIXAttrCertPathBuilderSpi.findCertificates(((X509AttributeCertStoreSelector)pKIXCertStoreSelector0), list0);
            }
            catch(AnnotatedException annotatedException0) {
                throw new ExtCertPathBuilderException("Error finding target attribute certificate.", annotatedException0);
            }
            if(!collection0.isEmpty()) {
                CertPathBuilderResult certPathBuilderResult0 = null;
                Iterator iterator0 = collection0.iterator();
            label_22:
                while((iterator0.hasNext()) && certPathBuilderResult0 == null) {
                    Object object0 = iterator0.next();
                    X509AttributeCertificate x509AttributeCertificate0 = (X509AttributeCertificate)object0;
                    X509CertStoreSelector x509CertStoreSelector0 = new X509CertStoreSelector();
                    Principal[] arr_principal = x509AttributeCertificate0.getIssuer().getPrincipals();
                    HashSet hashSet0 = new HashSet();
                    for(int v = 0; v < arr_principal.length; ++v) {
                        try {
                            if((arr_principal[v] instanceof X500Principal)) {
                                x509CertStoreSelector0.setSubject(((X500Principal)arr_principal[v]).getEncoded());
                            }
                            PKIXCertStoreSelector pKIXCertStoreSelector1 = new org.bouncycastle.jcajce.PKIXCertStoreSelector.Builder(x509CertStoreSelector0).build();
                            hashSet0.addAll(CertPathValidatorUtilities.findCertificates(pKIXCertStoreSelector1, pKIXExtendedBuilderParameters0.getBaseParameters().getCertStores()));
                            hashSet0.addAll(CertPathValidatorUtilities.findCertificates(pKIXCertStoreSelector1, pKIXExtendedBuilderParameters0.getBaseParameters().getCertificateStores()));
                        }
                        catch(AnnotatedException annotatedException1) {
                            throw new ExtCertPathBuilderException("Public key certificate for attribute certificate cannot be searched.", annotatedException1);
                        }
                        catch(IOException iOException0) {
                            throw new ExtCertPathBuilderException("cannot encode X500Principal.", iOException0);
                        }
                    }
                    if(!hashSet0.isEmpty()) {
                        Iterator iterator1 = hashSet0.iterator();
                        while(true) {
                            if(!iterator1.hasNext() || certPathBuilderResult0 != null) {
                                continue label_22;
                            }
                            Object object1 = iterator1.next();
                            certPathBuilderResult0 = this.build(x509AttributeCertificate0, ((X509Certificate)object1), pKIXExtendedBuilderParameters0, arrayList0);
                        }
                    }
                    throw new CertPathBuilderException("Public key certificate for attribute certificate cannot be found.");
                }
                if(certPathBuilderResult0 == null) {
                    Exception exception0 = this.certPathException;
                    if(exception0 == null) {
                        goto label_53;
                    }
                    throw new ExtCertPathBuilderException("Possible certificate chain could not be validated.", exception0);
                }
            label_53:
                if(certPathBuilderResult0 == null && this.certPathException == null) {
                    throw new CertPathBuilderException("Unable to find certificate chain.");
                }
                return certPathBuilderResult0;
            }
            throw new CertPathBuilderException("No attribute certificate found matching targetContraints.");
        }
        throw new CertPathBuilderException("TargetConstraints must be an instance of " + X509AttributeCertStoreSelector.class.getName() + " for " + this.getClass().getName() + " class.");
    }

    protected static Collection findCertificates(X509AttributeCertStoreSelector x509AttributeCertStoreSelector0, List list0) throws AnnotatedException {
    }
}

