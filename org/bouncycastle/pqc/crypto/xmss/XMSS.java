package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.security.SecureRandom;
import java.text.ParseException;

public class XMSS {
    private KeyedHashFunctions khf;
    private XMSSParameters params;
    private XMSSPrivateKeyParameters privateKey;
    private SecureRandom prng;
    private XMSSPublicKeyParameters publicKey;
    private WOTSPlus wotsPlus;

    public XMSS(XMSSParameters xMSSParameters0) {
    }

    public byte[] exportPrivateKey() {
    }

    public byte[] exportPublicKey() {
    }

    public void generateKeys() {
    }

    private XMSSPrivateKeyParameters generatePrivateKey() {
    }

    protected BDS getBDSState() {
    }

    public int getIndex() {
        return this.privateKey.getIndex();
    }

    protected KeyedHashFunctions getKhf() {
    }

    public XMSSParameters getParams() {
    }

    public byte[] getPublicSeed() {
    }

    public byte[] getRoot() {
        return this.privateKey.getRoot();
    }

    protected XMSSNode getRootNodeFromSignature(byte[] arr_b, XMSSReducedSignature xMSSReducedSignature0, OTSHashAddress oTSHashAddress0) {
    }

    protected WOTSPlus getWOTSPlus() {
    }

    protected byte[] getWOTSPlusSecretKey(OTSHashAddress oTSHashAddress0) {
    }

    public void importState(byte[] arr_b, byte[] arr_b1) throws ParseException, ClassNotFoundException, IOException {
    }

    protected XMSSNode lTree(WOTSPlusPublicKeyParameters wOTSPlusPublicKeyParameters0, LTreeAddress lTreeAddress0) {
    }

    protected XMSSNode randomizeHash(XMSSNode xMSSNode0, XMSSNode xMSSNode1, XMSSAddress xMSSAddress0) {
    }

    protected void setIndex(int v) {
        try {
            this.privateKey = new Builder(this.params).withIndex(v).withSecretKeySeed(this.privateKey.getSecretKeySeed()).withSecretKeyPRF(this.privateKey.getSecretKeyPRF()).withPublicSeed(this.privateKey.getPublicSeed()).withRoot(this.privateKey.getRoot()).withBDSState(this.privateKey.getBDSState()).build();
        }
        catch(ParseException parseException0) {
            parseException0.printStackTrace();
        }
        catch(ClassNotFoundException classNotFoundException0) {
            classNotFoundException0.printStackTrace();
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
        }
    }

    protected void setPublicSeed(byte[] arr_b) {
    }

    protected void setRoot(byte[] arr_b) {
    }

    public byte[] sign(byte[] arr_b) {
    }

    public boolean verifySignature(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws ParseException {
    }

    protected WOTSPlusSignature wotsSign(byte[] arr_b, OTSHashAddress oTSHashAddress0) {
    }
}

