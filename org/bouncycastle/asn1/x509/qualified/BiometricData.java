package org.bouncycastle.asn1.x509.qualified;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class BiometricData extends ASN1Object {
    private ASN1OctetString biometricDataHash;
    private AlgorithmIdentifier hashAlgorithm;
    private DERIA5String sourceDataUri;
    private TypeOfBiometricData typeOfBiometricData;

    private BiometricData(ASN1Sequence aSN1Sequence0) {
    }

    public BiometricData(TypeOfBiometricData typeOfBiometricData0, AlgorithmIdentifier algorithmIdentifier0, ASN1OctetString aSN1OctetString0) {
        this.typeOfBiometricData = typeOfBiometricData0;
        this.hashAlgorithm = algorithmIdentifier0;
        this.biometricDataHash = aSN1OctetString0;
        this.sourceDataUri = null;
    }

    public BiometricData(TypeOfBiometricData typeOfBiometricData0, AlgorithmIdentifier algorithmIdentifier0, ASN1OctetString aSN1OctetString0, DERIA5String dERIA5String0) {
    }

    public ASN1OctetString getBiometricDataHash() {
    }

    public AlgorithmIdentifier getHashAlgorithm() {
    }

    public static BiometricData getInstance(Object object0) {
    }

    public DERIA5String getSourceDataUri() {
    }

    public TypeOfBiometricData getTypeOfBiometricData() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

