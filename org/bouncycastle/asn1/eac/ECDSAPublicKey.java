package org.bouncycastle.asn1.eac;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class ECDSAPublicKey extends PublicKeyDataObject {
    private static final int A;
    private static final int B;
    private static final int F;
    private static final int G;
    private static final int P;
    private static final int R;
    private static final int Y;
    private byte[] basePointG;
    private BigInteger cofactorF;
    private BigInteger firstCoefA;
    private int options;
    private BigInteger orderOfBasePointR;
    private BigInteger primeModulusP;
    private byte[] publicPointY;
    private BigInteger secondCoefB;
    private ASN1ObjectIdentifier usage;

    public ECDSAPublicKey(ASN1ObjectIdentifier aSN1ObjectIdentifier0, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, byte[] arr_b, BigInteger bigInteger3, byte[] arr_b1, int v) {
    }

    public ECDSAPublicKey(ASN1ObjectIdentifier aSN1ObjectIdentifier0, byte[] arr_b) throws IllegalArgumentException {
    }

    ECDSAPublicKey(ASN1Sequence aSN1Sequence0) throws IllegalArgumentException {
    }

    public ASN1EncodableVector getASN1EncodableVector(ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z) {
    }

    public byte[] getBasePointG() {
    }

    public BigInteger getCofactorF() {
        return (this.options & 0x40) == 0 ? null : this.cofactorF;
    }

    public BigInteger getFirstCoefA() {
    }

    public BigInteger getOrderOfBasePointR() {
    }

    public BigInteger getPrimeModulusP() {
    }

    public byte[] getPublicPointY() {
    }

    public BigInteger getSecondCoefB() {
    }

    @Override  // org.bouncycastle.asn1.eac.PublicKeyDataObject
    public ASN1ObjectIdentifier getUsage() {
    }

    public boolean hasParameters() {
    }

    private void setBasePointG(ASN1OctetString aSN1OctetString0) throws IllegalArgumentException {
    }

    private void setCofactorF(BigInteger bigInteger0) throws IllegalArgumentException {
    }

    private void setFirstCoefA(BigInteger bigInteger0) throws IllegalArgumentException {
    }

    private void setOrderOfBasePointR(BigInteger bigInteger0) throws IllegalArgumentException {
    }

    private void setPrimeModulusP(BigInteger bigInteger0) {
    }

    private void setPublicPointY(ASN1OctetString aSN1OctetString0) throws IllegalArgumentException {
    }

    private void setSecondCoefB(BigInteger bigInteger0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

