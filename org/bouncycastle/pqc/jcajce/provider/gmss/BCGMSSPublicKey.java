package org.bouncycastle.pqc.jcajce.provider.gmss;

import java.security.PublicKey;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.crypto.gmss.GMSSParameters;
import org.bouncycastle.pqc.crypto.gmss.GMSSPublicKeyParameters;
import org.bouncycastle.util.encoders.Hex;

public class BCGMSSPublicKey implements PublicKey, CipherParameters {
    private GMSSParameters gmssParameterSet;
    private GMSSParameters gmssParams;
    private byte[] publicKeyBytes;
    private static final long serialVersionUID;

    public BCGMSSPublicKey(GMSSPublicKeyParameters gMSSPublicKeyParameters0) {
    }

    public BCGMSSPublicKey(byte[] arr_b, GMSSParameters gMSSParameters0) {
    }

    @Override
    public String getAlgorithm() {
        return "GMSS";
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
        return "X.509";
    }

    public GMSSParameters getParameterSet() {
    }

    public byte[] getPublicKeyBytes() {
    }

    @Override
    public String toString() {
        String s = "GMSS public key : " + new String(Hex.encode(this.publicKeyBytes)) + "\n" + "Height of Trees: \n";
        for(int v = 0; v < this.gmssParameterSet.getHeightOfTrees().length; ++v) {
            s = s + "Layer " + v + " : " + this.gmssParameterSet.getHeightOfTrees()[v] + " WinternitzParameter: " + this.gmssParameterSet.getWinternitzParameter()[v] + " K: " + this.gmssParameterSet.getK()[v] + "\n";
        }
        return s;
    }
}

