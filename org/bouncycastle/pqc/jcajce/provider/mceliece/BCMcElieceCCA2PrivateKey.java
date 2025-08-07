package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.asn1.McElieceCCA2PrivateKey;
import org.bouncycastle.pqc.asn1.PQCObjectIdentifiers;
import org.bouncycastle.pqc.crypto.mceliece.McElieceCCA2PrivateKeyParameters;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;
import org.bouncycastle.pqc.math.linearalgebra.GF2mField;
import org.bouncycastle.pqc.math.linearalgebra.Permutation;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialGF2mSmallM;

public class BCMcElieceCCA2PrivateKey implements PrivateKey {
    private McElieceCCA2PrivateKeyParameters params;
    private static final long serialVersionUID;

    public BCMcElieceCCA2PrivateKey(McElieceCCA2PrivateKeyParameters mcElieceCCA2PrivateKeyParameters0) {
    }

    @Override
    public boolean equals(Object object0) {
        return object0 != null && ((object0 instanceof BCMcElieceCCA2PrivateKey)) && this.getN() == ((BCMcElieceCCA2PrivateKey)object0).getN() && this.getK() == ((BCMcElieceCCA2PrivateKey)object0).getK() && (this.getField().equals(((BCMcElieceCCA2PrivateKey)object0).getField())) && (this.getGoppaPoly().equals(((BCMcElieceCCA2PrivateKey)object0).getGoppaPoly())) && (this.getP().equals(((BCMcElieceCCA2PrivateKey)object0).getP())) && (this.getH().equals(((BCMcElieceCCA2PrivateKey)object0).getH()));
    }

    @Override
    public String getAlgorithm() {
    }

    @Override
    public byte[] getEncoded() {
        try {
            McElieceCCA2PrivateKey mcElieceCCA2PrivateKey0 = new McElieceCCA2PrivateKey(this.getN(), this.getK(), this.getField(), this.getGoppaPoly(), this.getP(), Utils.getDigAlgId(this.params.getDigest()));
            return new PrivateKeyInfo(new AlgorithmIdentifier(PQCObjectIdentifiers.mcElieceCca2), mcElieceCCA2PrivateKey0).getEncoded();
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    public GF2mField getField() {
    }

    @Override
    public String getFormat() {
    }

    public PolynomialGF2mSmallM getGoppaPoly() {
    }

    public GF2Matrix getH() {
    }

    public int getK() {
    }

    AsymmetricKeyParameter getKeyParams() {
    }

    public int getN() {
        return this.params.getN();
    }

    public Permutation getP() {
    }

    public PolynomialGF2mSmallM[] getQInv() {
        return this.params.getQInv();
    }

    public int getT() {
    }

    @Override
    public int hashCode() {
        int v = this.params.getField().hashCode();
        int v1 = this.params.getGoppaPoly().hashCode();
        int v2 = this.params.getP().hashCode();
        int v3 = this.params.getH().hashCode();
        return ((((this.params.getK() * 37 + this.params.getN()) * 37 + v) * 37 + v1) * 37 + v2) * 37 + v3;
    }

    @Override
    public String toString() {
    }
}

