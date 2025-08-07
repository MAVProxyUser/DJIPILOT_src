package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.cms.OtherRevocationInfoFormat;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.util.Store;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.io.TeeOutputStream;

class CMSUtils {
    private static final Set des;

    static {
    }

    static InputStream attachDigestsToInputStream(Collection collection0, InputStream inputStream0) {
    }

    static OutputStream attachSignersToOutputStream(Collection collection0, OutputStream outputStream0) {
    }

    static OutputStream createBEROctetOutputStream(OutputStream outputStream0, int v, boolean z, int v1) throws IOException {
    }

    static ASN1Set createBerSetFromList(List list0) {
    }

    static ASN1Set createDerSetFromList(List list0) {
    }

    static List getAttributeCertificatesFromStore(Store store0) throws CMSException {
        List list0 = new ArrayList();
        try {
            for(Object object0: store0.getMatches(null)) {
                list0.add(new DERTaggedObject(false, 2, ((X509AttributeCertificateHolder)object0).toASN1Structure()));
            }
        }
        catch(ClassCastException classCastException0) {
            throw new CMSException("error processing certs", classCastException0);
        }
        return list0;
    }

    static List getCRLsFromStore(Store store0) throws CMSException {
    }

    static List getCertificatesFromStore(Store store0) throws CMSException {
    }

    static Collection getOthersFromStore(ASN1ObjectIdentifier aSN1ObjectIdentifier0, Store store0) {
    }

    static OutputStream getSafeOutputStream(OutputStream outputStream0) {
    }

    static OutputStream getSafeTeeOutputStream(OutputStream outputStream0, OutputStream outputStream1) {
        if(outputStream0 == null) {
            return CMSUtils.getSafeOutputStream(outputStream1);
        }
        return outputStream1 == null ? CMSUtils.getSafeOutputStream(outputStream0) : new TeeOutputStream(outputStream0, outputStream1);
    }

    static boolean isDES(String s) {
        String s1 = Strings.toUpperCase(s);
        return CMSUtils.des.contains(s1);
    }

    static boolean isEquivalent(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) {
        if(algorithmIdentifier0 != null && algorithmIdentifier1 != null) {
            if(!algorithmIdentifier0.getAlgorithm().equals(algorithmIdentifier1.getAlgorithm())) {
                return false;
            }
            ASN1Encodable aSN1Encodable0 = algorithmIdentifier0.getParameters();
            ASN1Encodable aSN1Encodable1 = algorithmIdentifier1.getParameters();
            return aSN1Encodable0 != null ? (aSN1Encodable0.equals(aSN1Encodable1)) || (aSN1Encodable0.equals(DERNull.INSTANCE)) && aSN1Encodable1 == null : aSN1Encodable1 == null || (aSN1Encodable1.equals(DERNull.INSTANCE));
        }
        return false;
    }

    static ContentInfo readContentInfo(InputStream inputStream0) throws CMSException {
    }

    private static ContentInfo readContentInfo(ASN1InputStream aSN1InputStream0) throws CMSException {
    }

    static ContentInfo readContentInfo(byte[] arr_b) throws CMSException {
    }

    public static byte[] streamToByteArray(InputStream inputStream0) throws IOException {
    }

    public static byte[] streamToByteArray(InputStream inputStream0, int v) throws IOException {
    }

    private static void validateInfoFormat(OtherRevocationInfoFormat otherRevocationInfoFormat0) {
    }
}

