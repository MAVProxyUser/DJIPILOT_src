package org.bouncycastle.jcajce.spec;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.Arrays;

public class MQVParameterSpec implements AlgorithmParameterSpec {
    private final PrivateKey ephemeralPrivateKey;
    private final PublicKey ephemeralPublicKey;
    private final PublicKey otherPartyEphemeralKey;
    private final byte[] userKeyingMaterial;

    public MQVParameterSpec(KeyPair keyPair0, PublicKey publicKey0) {
    }

    public MQVParameterSpec(KeyPair keyPair0, PublicKey publicKey0, byte[] arr_b) {
    }

    public MQVParameterSpec(PrivateKey privateKey0, PublicKey publicKey0) {
    }

    public MQVParameterSpec(PrivateKey privateKey0, PublicKey publicKey0, byte[] arr_b) {
    }

    public MQVParameterSpec(PublicKey publicKey0, PrivateKey privateKey0, PublicKey publicKey1) {
    }

    public MQVParameterSpec(PublicKey publicKey0, PrivateKey privateKey0, PublicKey publicKey1, byte[] arr_b) {
        this.ephemeralPublicKey = publicKey0;
        this.ephemeralPrivateKey = privateKey0;
        this.otherPartyEphemeralKey = publicKey1;
        this.userKeyingMaterial = Arrays.clone(arr_b);
    }

    public PrivateKey getEphemeralPrivateKey() {
        return this.ephemeralPrivateKey;
    }

    public PublicKey getEphemeralPublicKey() {
    }

    public PublicKey getOtherPartyEphemeralKey() {
    }

    public byte[] getUserKeyingMaterial() {
    }
}

