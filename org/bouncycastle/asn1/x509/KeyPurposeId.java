package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;

public class KeyPurposeId extends ASN1Object {
    public static final KeyPurposeId anyExtendedKeyUsage;
    private ASN1ObjectIdentifier id;
    private static final ASN1ObjectIdentifier id_kp;
    public static final KeyPurposeId id_kp_OCSPSigning;
    public static final KeyPurposeId id_kp_capwapAC;
    public static final KeyPurposeId id_kp_capwapWTP;
    public static final KeyPurposeId id_kp_clientAuth;
    public static final KeyPurposeId id_kp_codeSigning;
    public static final KeyPurposeId id_kp_dvcs;
    public static final KeyPurposeId id_kp_eapOverLAN;
    public static final KeyPurposeId id_kp_eapOverPPP;
    public static final KeyPurposeId id_kp_emailProtection;
    public static final KeyPurposeId id_kp_ipsecEndSystem;
    public static final KeyPurposeId id_kp_ipsecIKE;
    public static final KeyPurposeId id_kp_ipsecTunnel;
    public static final KeyPurposeId id_kp_ipsecUser;
    public static final KeyPurposeId id_kp_macAddress;
    public static final KeyPurposeId id_kp_msSGC;
    public static final KeyPurposeId id_kp_nsSGC;
    public static final KeyPurposeId id_kp_sbgpCertAAServerAuth;
    public static final KeyPurposeId id_kp_scvpClient;
    public static final KeyPurposeId id_kp_scvpServer;
    public static final KeyPurposeId id_kp_scvp_responder;
    public static final KeyPurposeId id_kp_serverAuth;
    public static final KeyPurposeId id_kp_smartcardlogon;
    public static final KeyPurposeId id_kp_timeStamping;

    static {
        KeyPurposeId.id_kp = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.3");
        KeyPurposeId.anyExtendedKeyUsage = new KeyPurposeId(Extension.extendedKeyUsage.branch("0"));
        KeyPurposeId.id_kp_serverAuth = new KeyPurposeId(KeyPurposeId.id_kp.branch("1"));
        KeyPurposeId.id_kp_clientAuth = new KeyPurposeId(KeyPurposeId.id_kp.branch("2"));
        KeyPurposeId.id_kp_codeSigning = new KeyPurposeId(KeyPurposeId.id_kp.branch("3"));
        KeyPurposeId.id_kp_emailProtection = new KeyPurposeId(KeyPurposeId.id_kp.branch("4"));
        KeyPurposeId.id_kp_ipsecEndSystem = new KeyPurposeId(KeyPurposeId.id_kp.branch("5"));
        KeyPurposeId.id_kp_ipsecTunnel = new KeyPurposeId(KeyPurposeId.id_kp.branch("6"));
        KeyPurposeId.id_kp_ipsecUser = new KeyPurposeId(KeyPurposeId.id_kp.branch("7"));
        KeyPurposeId.id_kp_timeStamping = new KeyPurposeId(KeyPurposeId.id_kp.branch("8"));
        KeyPurposeId.id_kp_OCSPSigning = new KeyPurposeId(KeyPurposeId.id_kp.branch("9"));
        KeyPurposeId.id_kp_dvcs = new KeyPurposeId(KeyPurposeId.id_kp.branch("10"));
        KeyPurposeId.id_kp_sbgpCertAAServerAuth = new KeyPurposeId(KeyPurposeId.id_kp.branch("11"));
        KeyPurposeId.id_kp_scvp_responder = new KeyPurposeId(KeyPurposeId.id_kp.branch("12"));
        KeyPurposeId.id_kp_eapOverPPP = new KeyPurposeId(KeyPurposeId.id_kp.branch("13"));
        KeyPurposeId.id_kp_eapOverLAN = new KeyPurposeId(KeyPurposeId.id_kp.branch("14"));
        KeyPurposeId.id_kp_scvpServer = new KeyPurposeId(KeyPurposeId.id_kp.branch("15"));
        KeyPurposeId.id_kp_scvpClient = new KeyPurposeId(KeyPurposeId.id_kp.branch("16"));
        KeyPurposeId.id_kp_ipsecIKE = new KeyPurposeId(KeyPurposeId.id_kp.branch("17"));
        KeyPurposeId.id_kp_capwapAC = new KeyPurposeId(KeyPurposeId.id_kp.branch("18"));
        KeyPurposeId.id_kp_capwapWTP = new KeyPurposeId(KeyPurposeId.id_kp.branch("19"));
        KeyPurposeId.id_kp_smartcardlogon = new KeyPurposeId(new ASN1ObjectIdentifier("1.3.6.1.4.1.311.20.2.2"));
        KeyPurposeId.id_kp_macAddress = new KeyPurposeId(new ASN1ObjectIdentifier("1.3.6.1.1.1.1.22"));
        KeyPurposeId.id_kp_msSGC = new KeyPurposeId(new ASN1ObjectIdentifier("1.3.6.1.4.1.311.10.3.3"));
        KeyPurposeId.id_kp_nsSGC = new KeyPurposeId(new ASN1ObjectIdentifier("2.16.840.1.113730.4.1"));
    }

    public KeyPurposeId(String s) {
    }

    private KeyPurposeId(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        this.id = aSN1ObjectIdentifier0;
    }

    public String getId() {
    }

    public static KeyPurposeId getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    public ASN1ObjectIdentifier toOID() {
    }

    @Override
    public String toString() {
    }
}

