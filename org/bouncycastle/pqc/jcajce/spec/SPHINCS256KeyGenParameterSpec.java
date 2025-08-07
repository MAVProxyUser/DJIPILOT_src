package org.bouncycastle.pqc.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;

public class SPHINCS256KeyGenParameterSpec implements AlgorithmParameterSpec {
    public static final String SHA3_256;
    public static final String SHA512_256;
    private final String treeHash;

    public SPHINCS256KeyGenParameterSpec() {
    }

    public SPHINCS256KeyGenParameterSpec(String s) {
    }

    public String getTreeDigest() {
    }
}

