package org.bouncycastle.x509;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.Holder;
import org.bouncycastle.asn1.x509.ObjectDigestInfo;
import org.bouncycastle.jce.PrincipalUtil;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Selector;

public class AttributeCertificateHolder implements CertSelector, Selector {
    final Holder holder;

    public AttributeCertificateHolder(int v, String s, String s1, byte[] arr_b) {
        this.holder = new Holder(new ObjectDigestInfo(v, new ASN1ObjectIdentifier(s1), new AlgorithmIdentifier(new ASN1ObjectIdentifier(s)), Arrays.clone(arr_b)));
    }

    public AttributeCertificateHolder(X509Certificate x509Certificate0) throws CertificateParsingException {
    }

    public AttributeCertificateHolder(X500Principal x500Principal0) {
        this(X509Util.convertPrincipal(x500Principal0));
    }

    public AttributeCertificateHolder(X500Principal x500Principal0, BigInteger bigInteger0) {
        this(X509Util.convertPrincipal(x500Principal0), bigInteger0);
    }

    AttributeCertificateHolder(ASN1Sequence aSN1Sequence0) {
    }

    public AttributeCertificateHolder(X509Principal x509Principal0) {
    }

    public AttributeCertificateHolder(X509Principal x509Principal0, BigInteger bigInteger0) {
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
        return new AttributeCertificateHolder(((ASN1Sequence)this.holder.toASN1Primitive()));
    }

    @Override
    public boolean equals(Object object0) {
    }

    private GeneralNames generateGeneralNames(X509Principal x509Principal0) {
    }

    public String getDigestAlgorithm() {
        return this.holder.getObjectDigestInfo() == null ? null : this.holder.getObjectDigestInfo().getDigestAlgorithm().getAlgorithm().getId();
    }

    public int getDigestedObjectType() {
    }

    public Principal[] getEntityNames() {
    }

    public Principal[] getIssuer() {
    }

    private Object[] getNames(GeneralName[] arr_generalName) {
    }

    public byte[] getObjectDigest() {
    }

    public String getOtherObjectTypeID() {
    }

    private Principal[] getPrincipals(GeneralNames generalNames0) {
    }

    public BigInteger getSerialNumber() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    @Override
    public boolean match(Certificate certificate0) {
        MessageDigest messageDigest0;
        if(!(certificate0 instanceof X509Certificate)) {
            return false;
        }
        X509Certificate x509Certificate0 = (X509Certificate)certificate0;
        try {
            if(this.holder.getBaseCertificateID() != null) {
                BigInteger bigInteger0 = x509Certificate0.getSerialNumber();
                return (this.holder.getBaseCertificateID().getSerial().getValue().equals(bigInteger0)) && (this.matchesDN(PrincipalUtil.getIssuerX509Principal(x509Certificate0), this.holder.getBaseCertificateID().getIssuer()));
            }
            if(this.holder.getEntityName() != null && (this.matchesDN(PrincipalUtil.getSubjectX509Principal(x509Certificate0), this.holder.getEntityName()))) {
                return true;
            }
            if(this.holder.getObjectDigestInfo() != null) {
                try {
                    messageDigest0 = MessageDigest.getInstance(this.getDigestAlgorithm(), "BC");
                }
                catch(Exception unused_ex) {
                    return false;
                }
                switch(this.getDigestedObjectType()) {
                    case 0: {
                        messageDigest0.update(certificate0.getPublicKey().getEncoded());
                        break;
                    }
                    case 1: {
                        messageDigest0.update(certificate0.getEncoded());
                    }
                }
                messageDigest0.digest();
                this.getObjectDigest();
            }
        }
        catch(CertificateEncodingException unused_ex) {
        }
        return false;
    }

    private boolean matchesDN(X509Principal x509Principal0, GeneralNames generalNames0) {
    }
}

