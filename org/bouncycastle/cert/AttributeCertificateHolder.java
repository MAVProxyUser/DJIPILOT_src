package org.bouncycastle.cert;

import java.io.OutputStream;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.Holder;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Selector;

public class AttributeCertificateHolder implements Selector {
    private static DigestCalculatorProvider digestCalculatorProvider;
    final Holder holder;

    public AttributeCertificateHolder(int v, ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1ObjectIdentifier aSN1ObjectIdentifier1, byte[] arr_b) {
    }

    AttributeCertificateHolder(ASN1Sequence aSN1Sequence0) {
        this.holder = Holder.getInstance(aSN1Sequence0);
    }

    public AttributeCertificateHolder(X500Name x500Name0) {
    }

    public AttributeCertificateHolder(X500Name x500Name0, BigInteger bigInteger0) {
    }

    public AttributeCertificateHolder(X509CertificateHolder x509CertificateHolder0) {
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
        return new AttributeCertificateHolder(((ASN1Sequence)this.holder.toASN1Primitive()));
    }

    @Override
    public boolean equals(Object object0) {
    }

    private GeneralNames generateGeneralNames(X500Name x500Name0) {
        return new GeneralNames(new GeneralName(x500Name0));
    }

    public AlgorithmIdentifier getDigestAlgorithm() {
    }

    public int getDigestedObjectType() {
    }

    public X500Name[] getEntityNames() {
        return this.holder.getEntityName() == null ? null : this.getPrincipals(this.holder.getEntityName().getNames());
    }

    public X500Name[] getIssuer() {
    }

    public byte[] getObjectDigest() {
    }

    public ASN1ObjectIdentifier getOtherObjectTypeID() {
    }

    private X500Name[] getPrincipals(GeneralName[] arr_generalName) {
    }

    public BigInteger getSerialNumber() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
        if(!(object0 instanceof X509CertificateHolder)) {
            return false;
        }
        X509CertificateHolder x509CertificateHolder0 = (X509CertificateHolder)object0;
        if(this.holder.getBaseCertificateID() != null) {
            return (this.holder.getBaseCertificateID().getSerial().getValue().equals(x509CertificateHolder0.getSerialNumber())) && (this.matchesDN(x509CertificateHolder0.getIssuer(), this.holder.getBaseCertificateID().getIssuer()));
        }
        if(this.holder.getEntityName() != null && (this.matchesDN(x509CertificateHolder0.getSubject(), this.holder.getEntityName()))) {
            return true;
        }
        if(this.holder.getObjectDigestInfo() != null) {
            try {
                DigestCalculator digestCalculator0 = AttributeCertificateHolder.digestCalculatorProvider.get(this.holder.getObjectDigestInfo().getDigestAlgorithm());
                OutputStream outputStream0 = digestCalculator0.getOutputStream();
                switch(this.getDigestedObjectType()) {
                    case 0: {
                        outputStream0.write(x509CertificateHolder0.getSubjectPublicKeyInfo().getEncoded());
                        break;
                    }
                    case 1: {
                        outputStream0.write(x509CertificateHolder0.getEncoded());
                    }
                }
                outputStream0.close();
                digestCalculator0.getDigest();
                this.getObjectDigest();
            }
            catch(Exception unused_ex) {
            }
        }
        return false;
    }

    private boolean matchesDN(X500Name x500Name0, GeneralNames generalNames0) {
    }

    public static void setDigestCalculatorProvider(DigestCalculatorProvider digestCalculatorProvider0) {
    }
}

