package org.bouncycastle.jcajce;

import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.util.Collection;
import org.bouncycastle.util.Selector;

public class PKIXCRLStoreSelector implements Selector {
    public static class Builder {
        private final CRLSelector baseSelector;
        private boolean completeCRLEnabled;
        private boolean deltaCRLIndicator;
        private byte[] issuingDistributionPoint;
        private boolean issuingDistributionPointEnabled;
        private BigInteger maxBaseCRLNumber;

        public Builder(CRLSelector cRLSelector0) {
            this.deltaCRLIndicator = false;
            this.completeCRLEnabled = false;
            this.maxBaseCRLNumber = null;
            this.issuingDistributionPoint = null;
            this.issuingDistributionPointEnabled = false;
            this.baseSelector = (CRLSelector)cRLSelector0.clone();
        }

        static CRLSelector access$100(Builder pKIXCRLStoreSelector$Builder0) {
        }

        static boolean access$200(Builder pKIXCRLStoreSelector$Builder0) {
        }

        static boolean access$300(Builder pKIXCRLStoreSelector$Builder0) {
        }

        static BigInteger access$400(Builder pKIXCRLStoreSelector$Builder0) {
        }

        static byte[] access$500(Builder pKIXCRLStoreSelector$Builder0) {
        }

        static boolean access$600(Builder pKIXCRLStoreSelector$Builder0) {
        }

        public PKIXCRLStoreSelector build() {
        }

        public Builder setCompleteCRLEnabled(boolean z) {
        }

        public Builder setDeltaCRLIndicatorEnabled(boolean z) {
        }

        public void setIssuingDistributionPoint(byte[] arr_b) {
        }

        public void setIssuingDistributionPointEnabled(boolean z) {
        }

        public void setMaxBaseCRLNumber(BigInteger bigInteger0) {
        }
    }

    static class SelectorClone extends X509CRLSelector {
        private final PKIXCRLStoreSelector selector;

        SelectorClone(PKIXCRLStoreSelector pKIXCRLStoreSelector0) {
        }

        @Override
        public boolean match(CRL cRL0) {
        }
    }

    private final CRLSelector baseSelector;
    private final boolean completeCRLEnabled;
    private final boolean deltaCRLIndicator;
    private final byte[] issuingDistributionPoint;
    private final boolean issuingDistributionPointEnabled;
    private final BigInteger maxBaseCRLNumber;

    private PKIXCRLStoreSelector(Builder pKIXCRLStoreSelector$Builder0) {
    }

    PKIXCRLStoreSelector(Builder pKIXCRLStoreSelector$Builder0, org.bouncycastle.jcajce.PKIXCRLStoreSelector.1 pKIXCRLStoreSelector$10) {
    }

    static CRLSelector access$700(PKIXCRLStoreSelector pKIXCRLStoreSelector0) {
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    public static Collection getCRLs(PKIXCRLStoreSelector pKIXCRLStoreSelector0, CertStore certStore0) throws CertStoreException {
    }

    public X509Certificate getCertificateChecking() {
    }

    public byte[] getIssuingDistributionPoint() {
    }

    public BigInteger getMaxBaseCRLNumber() {
    }

    public boolean isCompleteCRLEnabled() {
        return this.completeCRLEnabled;
    }

    public boolean isDeltaCRLIndicatorEnabled() {
    }

    public boolean isIssuingDistributionPointEnabled() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    public boolean match(CRL cRL0) {
    }

    class org.bouncycastle.jcajce.PKIXCRLStoreSelector.1 {
    }

}

