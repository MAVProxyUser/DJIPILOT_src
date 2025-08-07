package org.bouncycastle.cms;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.Store;

public class CMSSignedGenerator {
    public static final String DATA;
    public static final String DIGEST_GOST3411;
    public static final String DIGEST_MD5;
    public static final String DIGEST_RIPEMD128;
    public static final String DIGEST_RIPEMD160;
    public static final String DIGEST_RIPEMD256;
    public static final String DIGEST_SHA1;
    public static final String DIGEST_SHA224;
    public static final String DIGEST_SHA256;
    public static final String DIGEST_SHA384;
    public static final String DIGEST_SHA512;
    private static final Map EC_ALGORITHMS;
    public static final String ENCRYPTION_DSA;
    public static final String ENCRYPTION_ECDSA;
    private static final String ENCRYPTION_ECDSA_WITH_SHA1;
    private static final String ENCRYPTION_ECDSA_WITH_SHA224;
    private static final String ENCRYPTION_ECDSA_WITH_SHA256;
    private static final String ENCRYPTION_ECDSA_WITH_SHA384;
    private static final String ENCRYPTION_ECDSA_WITH_SHA512;
    public static final String ENCRYPTION_ECGOST3410;
    public static final String ENCRYPTION_GOST3410;
    public static final String ENCRYPTION_RSA;
    public static final String ENCRYPTION_RSA_PSS;
    private static final Set NO_PARAMS;
    protected List _signers;
    protected List certs;
    protected List crls;
    protected Map digests;
    protected List signerGens;

    static {
    }

    public void addAttributeCertificate(X509AttributeCertificateHolder x509AttributeCertificateHolder0) throws CMSException {
    }

    public void addAttributeCertificates(Store store0) throws CMSException {
    }

    public void addCRL(X509CRLHolder x509CRLHolder0) {
        CertificateList certificateList0 = x509CRLHolder0.toASN1Structure();
        this.crls.add(certificateList0);
    }

    public void addCRLs(Store store0) throws CMSException {
    }

    public void addCertificate(X509CertificateHolder x509CertificateHolder0) throws CMSException {
    }

    public void addCertificates(Store store0) throws CMSException {
        this.certs.addAll(CMSUtils.getCertificatesFromStore(store0));
    }

    public void addOtherRevocationInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    public void addOtherRevocationInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, Store store0) {
        this.crls.addAll(CMSUtils.getOthersFromStore(aSN1ObjectIdentifier0, store0));
    }

    public void addSignerInfoGenerator(SignerInfoGenerator signerInfoGenerator0) {
    }

    public void addSigners(SignerInformationStore signerInformationStore0) {
    }

    protected Map getBaseParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
    }

    public Map getGeneratedDigests() {
    }
}

