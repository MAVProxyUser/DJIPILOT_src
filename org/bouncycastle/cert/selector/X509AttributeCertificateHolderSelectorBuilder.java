package org.bouncycastle.cert.selector;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.cert.AttributeCertificateHolder;
import org.bouncycastle.cert.AttributeCertificateIssuer;
import org.bouncycastle.cert.X509AttributeCertificateHolder;

public class X509AttributeCertificateHolderSelectorBuilder {
    private X509AttributeCertificateHolder attributeCert;
    private Date attributeCertificateValid;
    private AttributeCertificateHolder holder;
    private AttributeCertificateIssuer issuer;
    private BigInteger serialNumber;
    private Collection targetGroups;
    private Collection targetNames;

    public X509AttributeCertificateHolderSelectorBuilder() {
        this.targetNames = new HashSet();
        this.targetGroups = new HashSet();
    }

    public void addTargetGroup(GeneralName generalName0) {
    }

    public void addTargetName(GeneralName generalName0) {
        this.targetNames.add(generalName0);
    }

    public X509AttributeCertificateHolderSelector build() {
        return new X509AttributeCertificateHolderSelector(this.holder, this.issuer, this.serialNumber, this.attributeCertificateValid, this.attributeCert, Collections.unmodifiableCollection(new HashSet(this.targetNames)), Collections.unmodifiableCollection(new HashSet(this.targetGroups)));
    }

    private Set extractGeneralNames(Collection collection0) throws IOException {
    }

    public void setAttributeCert(X509AttributeCertificateHolder x509AttributeCertificateHolder0) {
    }

    public void setAttributeCertificateValid(Date date0) {
    }

    public void setHolder(AttributeCertificateHolder attributeCertificateHolder0) {
    }

    public void setIssuer(AttributeCertificateIssuer attributeCertificateIssuer0) {
        this.issuer = attributeCertificateIssuer0;
    }

    public void setSerialNumber(BigInteger bigInteger0) {
    }

    public void setTargetGroups(Collection collection0) throws IOException {
        this.targetGroups = this.extractGeneralNames(collection0);
    }

    public void setTargetNames(Collection collection0) throws IOException {
        this.targetNames = this.extractGeneralNames(collection0);
    }
}

