package org.bouncycastle.eac;

import org.bouncycastle.asn1.eac.CertificateBody;
import org.bouncycastle.asn1.eac.CertificateHolderAuthorization;
import org.bouncycastle.asn1.eac.CertificateHolderReference;
import org.bouncycastle.asn1.eac.CertificationAuthorityReference;
import org.bouncycastle.asn1.eac.PackedDate;
import org.bouncycastle.asn1.eac.PublicKeyDataObject;
import org.bouncycastle.eac.operator.EACSigner;

public class EACCertificateBuilder {
    private static final byte[] ZeroArray;
    private PackedDate certificateEffectiveDate;
    private PackedDate certificateExpirationDate;
    private CertificateHolderAuthorization certificateHolderAuthorization;
    private CertificateHolderReference certificateHolderReference;
    private CertificationAuthorityReference certificationAuthorityReference;
    private PublicKeyDataObject publicKey;

    static {
    }

    public EACCertificateBuilder(CertificationAuthorityReference certificationAuthorityReference0, PublicKeyDataObject publicKeyDataObject0, CertificateHolderReference certificateHolderReference0, CertificateHolderAuthorization certificateHolderAuthorization0, PackedDate packedDate0, PackedDate packedDate1) {
    }

    public EACCertificateHolder build(EACSigner eACSigner0) throws EACException {
    }

    private CertificateBody buildBody() {
    }
}

