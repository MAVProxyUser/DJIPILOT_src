package org.bouncycastle.asn1.eac;

import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERApplicationSpecific;

public class CertificateHolderAuthorization extends ASN1Object {
    static BidirectionalMap AuthorizationRole;
    public static final int CVCA;
    public static final int DV_DOMESTIC;
    public static final int DV_FOREIGN;
    public static final int IS;
    public static final int RADG3;
    public static final int RADG4;
    static Hashtable ReverseMap;
    static Hashtable RightsDecodeMap;
    DERApplicationSpecific accessRights;
    public static final ASN1ObjectIdentifier id_role_EAC;
    ASN1ObjectIdentifier oid;

    static {
    }

    public CertificateHolderAuthorization(ASN1ObjectIdentifier aSN1ObjectIdentifier0, int v) throws IOException {
    }

    public CertificateHolderAuthorization(DERApplicationSpecific dERApplicationSpecific0) throws IOException {
    }

    public int getAccessRights() {
    }

    public static int getFlag(String s) {
    }

    public ASN1ObjectIdentifier getOid() {
    }

    public static String getRoleDescription(int v) {
    }

    private void setAccessRights(byte b) {
        this.accessRights = new DERApplicationSpecific(19, new byte[]{b});
    }

    private void setOid(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        this.oid = aSN1ObjectIdentifier0;
    }

    private void setPrivateData(ASN1InputStream aSN1InputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

