package org.bouncycastle.crypto;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class AsymmetricCipherKeyPair {
    private AsymmetricKeyParameter privateParam;
    private AsymmetricKeyParameter publicParam;

    public AsymmetricCipherKeyPair(CipherParameters cipherParameters0, CipherParameters cipherParameters1) {
        this.publicParam = (AsymmetricKeyParameter)cipherParameters0;
        this.privateParam = (AsymmetricKeyParameter)cipherParameters1;
    }

    public AsymmetricCipherKeyPair(AsymmetricKeyParameter asymmetricKeyParameter0, AsymmetricKeyParameter asymmetricKeyParameter1) {
        this.publicParam = asymmetricKeyParameter0;
        this.privateParam = asymmetricKeyParameter1;
    }

    public AsymmetricKeyParameter getPrivate() {
        return this.privateParam;
    }

    public AsymmetricKeyParameter getPublic() {
    }
}

