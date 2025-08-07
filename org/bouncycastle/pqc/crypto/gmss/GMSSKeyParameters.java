package org.bouncycastle.pqc.crypto.gmss;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class GMSSKeyParameters extends AsymmetricKeyParameter {
    private GMSSParameters params;

    public GMSSKeyParameters(boolean z, GMSSParameters gMSSParameters0) {
        super(z);
        this.params = gMSSParameters0;
    }

    public GMSSParameters getParameters() {
        return this.params;
    }
}

