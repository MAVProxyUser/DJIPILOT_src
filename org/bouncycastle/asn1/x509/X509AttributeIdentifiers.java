package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface X509AttributeIdentifiers {
    public static final ASN1ObjectIdentifier RoleSyntax;
    public static final ASN1ObjectIdentifier id_aca;
    public static final ASN1ObjectIdentifier id_aca_accessIdentity;
    public static final ASN1ObjectIdentifier id_aca_authenticationInfo;
    public static final ASN1ObjectIdentifier id_aca_chargingIdentity;
    public static final ASN1ObjectIdentifier id_aca_encAttrs;
    public static final ASN1ObjectIdentifier id_aca_group;
    public static final ASN1ObjectIdentifier id_at_clearance;
    public static final ASN1ObjectIdentifier id_at_role;
    public static final ASN1ObjectIdentifier id_ce_targetInformation;
    public static final ASN1ObjectIdentifier id_pe_aaControls;
    public static final ASN1ObjectIdentifier id_pe_ac_auditIdentity;
    public static final ASN1ObjectIdentifier id_pe_ac_proxying;

    static {
        X509AttributeIdentifiers.RoleSyntax = new ASN1ObjectIdentifier("2.5.4.72");
        X509AttributeIdentifiers.id_pe_ac_auditIdentity = X509ObjectIdentifiers.id_pe.branch("4");
        X509AttributeIdentifiers.id_pe_aaControls = X509ObjectIdentifiers.id_pe.branch("6");
        X509AttributeIdentifiers.id_pe_ac_proxying = X509ObjectIdentifiers.id_pe.branch("10");
        X509AttributeIdentifiers.id_ce_targetInformation = X509ObjectIdentifiers.id_ce.branch("55");
        X509AttributeIdentifiers.id_aca = X509ObjectIdentifiers.id_pkix.branch("10");
        X509AttributeIdentifiers.id_aca_authenticationInfo = X509AttributeIdentifiers.id_aca.branch("1");
        X509AttributeIdentifiers.id_aca_accessIdentity = X509AttributeIdentifiers.id_aca.branch("2");
        X509AttributeIdentifiers.id_aca_chargingIdentity = X509AttributeIdentifiers.id_aca.branch("3");
        X509AttributeIdentifiers.id_aca_group = X509AttributeIdentifiers.id_aca.branch("4");
        X509AttributeIdentifiers.id_aca_encAttrs = X509AttributeIdentifiers.id_aca.branch("6");
        X509AttributeIdentifiers.id_at_role = new ASN1ObjectIdentifier("2.5.4.72");
        X509AttributeIdentifiers.id_at_clearance = new ASN1ObjectIdentifier("2.5.1.5.55");
    }
}

