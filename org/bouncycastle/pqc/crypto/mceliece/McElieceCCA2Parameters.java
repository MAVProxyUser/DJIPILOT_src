package org.bouncycastle.pqc.crypto.mceliece;

public class McElieceCCA2Parameters extends McElieceParameters {
    private final String digest;

    public McElieceCCA2Parameters() {
        this(11, 50, "SHA-256");
    }

    public McElieceCCA2Parameters(int v) {
    }

    public McElieceCCA2Parameters(int v, int v1) {
        this(v, v1, "SHA-256");
    }

    public McElieceCCA2Parameters(int v, int v1, int v2) {
    }

    public McElieceCCA2Parameters(int v, int v1, int v2, String s) {
    }

    public McElieceCCA2Parameters(int v, int v1, String s) {
    }

    public McElieceCCA2Parameters(int v, String s) {
    }

    public McElieceCCA2Parameters(String s) {
    }

    public String getDigest() {
    }
}

