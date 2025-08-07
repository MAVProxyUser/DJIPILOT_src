package org.bouncycastle.x509;

import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.X509CRLSelector;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Selector;

public class X509CRLStoreSelector extends X509CRLSelector implements Selector {
    private X509AttributeCertificate attrCertChecking;
    private boolean completeCRLEnabled;
    private boolean deltaCRLIndicator;
    private byte[] issuingDistributionPoint;
    private boolean issuingDistributionPointEnabled;
    private BigInteger maxBaseCRLNumber;

    public X509CRLStoreSelector() {
        this.deltaCRLIndicator = false;
        this.completeCRLEnabled = false;
        this.maxBaseCRLNumber = null;
        this.issuingDistributionPoint = null;
        this.issuingDistributionPointEnabled = false;
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    public X509AttributeCertificate getAttrCertificateChecking() {
    }

    public static X509CRLStoreSelector getInstance(X509CRLSelector x509CRLSelector0) {
    }

    public byte[] getIssuingDistributionPoint() {
        return Arrays.clone(this.issuingDistributionPoint);
    }

    public BigInteger getMaxBaseCRLNumber() {
        return this.maxBaseCRLNumber;
    }

    public boolean isCompleteCRLEnabled() {
    }

    public boolean isDeltaCRLIndicatorEnabled() {
    }

    public boolean isIssuingDistributionPointEnabled() {
        return this.issuingDistributionPointEnabled;
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    @Override
    public boolean match(CRL cRL0) {
    }

    public void setAttrCertificateChecking(X509AttributeCertificate x509AttributeCertificate0) {
    }

    public void setCompleteCRLEnabled(boolean z) {
    }

    public void setDeltaCRLIndicatorEnabled(boolean z) {
    }

    public void setIssuingDistributionPoint(byte[] arr_b) {
    }

    public void setIssuingDistributionPointEnabled(boolean z) {
    }

    public void setMaxBaseCRLNumber(BigInteger bigInteger0) {
        this.maxBaseCRLNumber = bigInteger0;
    }
}

