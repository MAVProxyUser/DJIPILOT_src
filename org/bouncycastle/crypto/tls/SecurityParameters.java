package org.bouncycastle.crypto.tls;

public class SecurityParameters {
    int cipherSuite;
    byte[] clientRandom;
    short compressionAlgorithm;
    boolean encryptThenMAC;
    int entity;
    boolean extendedMasterSecret;
    byte[] masterSecret;
    short maxFragmentLength;
    int prfAlgorithm;
    byte[] pskIdentity;
    byte[] serverRandom;
    byte[] sessionHash;
    byte[] srpIdentity;
    boolean truncatedHMac;
    int verifyDataLength;

    void clear() {
    }

    public int getCipherSuite() {
    }

    public byte[] getClientRandom() {
        return this.clientRandom;
    }

    public short getCompressionAlgorithm() {
    }

    public int getEntity() {
    }

    public byte[] getMasterSecret() {
    }

    public byte[] getPSKIdentity() {
    }

    public int getPrfAlgorithm() {
    }

    public byte[] getPskIdentity() {
    }

    public byte[] getSRPIdentity() {
    }

    public byte[] getServerRandom() {
    }

    public byte[] getSessionHash() {
    }

    public int getVerifyDataLength() {
    }
}

