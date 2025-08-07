package org.bouncycastle.pqc.crypto.gmss;

import java.security.SecureRandom;
import java.util.Vector;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;

public class GMSSKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private int[] K;
    public static final String OID;
    private byte[][] currentRootSigs;
    private byte[][] currentSeeds;
    private GMSSDigestProvider digestProvider;
    private GMSSParameters gmssPS;
    private GMSSKeyGenerationParameters gmssParams;
    private GMSSRandom gmssRandom;
    private int[] heightOfTrees;
    private boolean initialized;
    private int mdLength;
    private Digest messDigestTree;
    private byte[][] nextNextSeeds;
    private int numLayer;
    private int[] otsIndex;

    public GMSSKeyPairGenerator(GMSSDigestProvider gMSSDigestProvider0) {
    }

    private AsymmetricCipherKeyPair genKeyPair() {
    }

    private GMSSRootCalc generateCurrentAuthpathAndRoot(byte[] arr_b, Vector vector0, byte[] arr_b1, int v) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
    }

    private GMSSRootCalc generateNextAuthpathAndRoot(Vector vector0, byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters0) {
    }

    public void initialize(int v, SecureRandom secureRandom0) {
    }

    public void initialize(KeyGenerationParameters keyGenerationParameters0) {
    }

    private void initializeDefault() {
    }
}

