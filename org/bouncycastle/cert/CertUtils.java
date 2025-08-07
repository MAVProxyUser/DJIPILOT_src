package org.bouncycastle.cert;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.AttributeCertificate;
import org.bouncycastle.asn1.x509.AttributeCertificateInfo;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.asn1.x509.TBSCertList;
import org.bouncycastle.asn1.x509.TBSCertificate;
import org.bouncycastle.operator.ContentSigner;

class CertUtils {
    private static List EMPTY_LIST;
    private static Set EMPTY_SET;

    static {
        CertUtils.EMPTY_SET = Collections.unmodifiableSet(new HashSet());
        CertUtils.EMPTY_LIST = Collections.unmodifiableList(new ArrayList());
    }

    static void addExtension(ExtensionsGenerator extensionsGenerator0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws CertIOException {
    }

    static boolean[] bitStringToBoolean(DERBitString dERBitString0) {
    }

    static DERBitString booleanToBitString(boolean[] arr_z) {
    }

    private static AttributeCertificate generateAttrStructure(AttributeCertificateInfo attributeCertificateInfo0, AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(attributeCertificateInfo0);
        aSN1EncodableVector0.add(algorithmIdentifier0);
        aSN1EncodableVector0.add(new DERBitString(arr_b));
        return AttributeCertificate.getInstance(new DERSequence(aSN1EncodableVector0));
    }

    private static CertificateList generateCRLStructure(TBSCertList tBSCertList0, AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
    }

    static X509AttributeCertificateHolder generateFullAttrCert(ContentSigner contentSigner0, AttributeCertificateInfo attributeCertificateInfo0) {
    }

    static X509CRLHolder generateFullCRL(ContentSigner contentSigner0, TBSCertList tBSCertList0) {
    }

    static X509CertificateHolder generateFullCert(ContentSigner contentSigner0, TBSCertificate tBSCertificate0) {
    }

    private static byte[] generateSig(ContentSigner contentSigner0, ASN1Encodable aSN1Encodable0) throws IOException {
    }

    private static Certificate generateStructure(TBSCertificate tBSCertificate0, AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
    }

    static Set getCriticalExtensionOIDs(Extensions extensions0) {
    }

    static List getExtensionOIDs(Extensions extensions0) {
    }

    static Set getNonCriticalExtensionOIDs(Extensions extensions0) {
    }

    static boolean isAlgIdEqual(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) {
    }

    static ASN1Primitive parseNonEmptyASN1(byte[] arr_b) throws IOException {
    }

    static Date recoverDate(ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }
}

