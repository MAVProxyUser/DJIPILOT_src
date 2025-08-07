package org.bouncycastle.dvcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.dvcs.DVCSRequestInformationBuilder;
import org.bouncycastle.asn1.dvcs.Data;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.cms.CMSSignedDataGenerator;

public abstract class DVCSRequestBuilder {
    private final ExtensionsGenerator extGenerator;
    protected final DVCSRequestInformationBuilder requestInformationBuilder;
    private final CMSSignedDataGenerator signedDataGen;

    protected DVCSRequestBuilder(DVCSRequestInformationBuilder dVCSRequestInformationBuilder0) {
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws DVCSException {
    }

    protected DVCSRequest createDVCRequest(Data data0) throws DVCSException {
    }

    public void setDVCS(GeneralName generalName0) {
    }

    public void setDVCS(GeneralNames generalNames0) {
        this.requestInformationBuilder.setDVCS(generalNames0);
    }

    public void setDataLocations(GeneralName generalName0) {
    }

    public void setDataLocations(GeneralNames generalNames0) {
    }

    public void setNonce(BigInteger bigInteger0) {
        this.requestInformationBuilder.setNonce(bigInteger0);
    }

    public void setRequester(GeneralName generalName0) {
    }
}

