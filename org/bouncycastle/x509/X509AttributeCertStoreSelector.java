package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.util.Selector;

public class X509AttributeCertStoreSelector implements Selector {
    private X509AttributeCertificate attributeCert;
    private Date attributeCertificateValid;
    private AttributeCertificateHolder holder;
    private AttributeCertificateIssuer issuer;
    private BigInteger serialNumber;
    private Collection targetGroups;
    private Collection targetNames;

    public void addTargetGroup(GeneralName generalName0) {
        this.targetGroups.add(generalName0);
    }

    public void addTargetGroup(byte[] arr_b) throws IOException {
    }

    public void addTargetName(GeneralName generalName0) {
    }

    public void addTargetName(byte[] arr_b) throws IOException {
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    private Set extractGeneralNames(Collection collection0) throws IOException {
        if(collection0 != null && !collection0.isEmpty()) {
            Set set0 = new HashSet();
            for(Object object0: collection0) {
                if(!(object0 instanceof GeneralName)) {
                    object0 = GeneralName.getInstance(ASN1Primitive.fromByteArray(((byte[])object0)));
                }
                set0.add(object0);
            }
            return set0;
        }
        return new HashSet();
    }

    public X509AttributeCertificate getAttributeCert() {
    }

    public Date getAttributeCertificateValid() {
    }

    public AttributeCertificateHolder getHolder() {
    }

    public AttributeCertificateIssuer getIssuer() {
    }

    public BigInteger getSerialNumber() {
    }

    public Collection getTargetGroups() {
        return Collections.unmodifiableCollection(this.targetGroups);
    }

    public Collection getTargetNames() {
        return Collections.unmodifiableCollection(this.targetNames);
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    public void setAttributeCert(X509AttributeCertificate x509AttributeCertificate0) {
    }

    public void setAttributeCertificateValid(Date date0) {
        if(date0 != null) {
            this.attributeCertificateValid = new Date(date0.getTime());
            return;
        }
        this.attributeCertificateValid = null;
    }

    public void setHolder(AttributeCertificateHolder attributeCertificateHolder0) {
    }

    public void setIssuer(AttributeCertificateIssuer attributeCertificateIssuer0) {
    }

    public void setSerialNumber(BigInteger bigInteger0) {
    }

    public void setTargetGroups(Collection collection0) throws IOException {
        this.targetGroups = this.extractGeneralNames(collection0);
    }

    public void setTargetNames(Collection collection0) throws IOException {
    }
}

