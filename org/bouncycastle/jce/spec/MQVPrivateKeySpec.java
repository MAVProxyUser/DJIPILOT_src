package org.bouncycastle.jce.spec;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.KeySpec;
import org.bouncycastle.jce.interfaces.MQVPrivateKey;

public class MQVPrivateKeySpec implements KeySpec, MQVPrivateKey {
    private PrivateKey ephemeralPrivateKey;
    private PublicKey ephemeralPublicKey;
    private PrivateKey staticPrivateKey;

    public MQVPrivateKeySpec(PrivateKey privateKey0, PrivateKey privateKey1) {
    }

    public MQVPrivateKeySpec(PrivateKey privateKey0, PrivateKey privateKey1, PublicKey publicKey0) {
    }

    @Override
    public String getAlgorithm() {
        return "ECMQV";
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override  // org.bouncycastle.jce.interfaces.MQVPrivateKey
    public PrivateKey getEphemeralPrivateKey() {
    }

    @Override  // org.bouncycastle.jce.interfaces.MQVPrivateKey
    public PublicKey getEphemeralPublicKey() {
    }

    @Override
    public String getFormat() {
        return null;
    }

    @Override  // org.bouncycastle.jce.interfaces.MQVPrivateKey
    public PrivateKey getStaticPrivateKey() {
    }
}

