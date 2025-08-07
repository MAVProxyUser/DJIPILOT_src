package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.Mac;

public class OldIESEngine extends IESEngine {
    public OldIESEngine(BasicAgreement basicAgreement0, DerivationFunction derivationFunction0, Mac mac0) {
    }

    public OldIESEngine(BasicAgreement basicAgreement0, DerivationFunction derivationFunction0, Mac mac0, BufferedBlockCipher bufferedBlockCipher0) {
    }

    @Override  // org.bouncycastle.crypto.engines.IESEngine
    protected byte[] getLengthTag(byte[] arr_b) {
    }
}

