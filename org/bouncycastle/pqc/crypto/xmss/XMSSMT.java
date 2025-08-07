package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.security.SecureRandom;
import java.text.ParseException;
import java.util.Map;

public final class XMSSMT {
    private KeyedHashFunctions khf;
    private XMSSMTParameters params;
    private XMSSMTPrivateKeyParameters privateKey;
    private SecureRandom prng;
    private XMSSMTPublicKeyParameters publicKey;
    private XMSS xmss;

    public XMSSMT(XMSSMTParameters xMSSMTParameters0) {
    }

    public byte[] exportPrivateKey() {
        return this.privateKey.toByteArray();
    }

    public byte[] exportPublicKey() {
    }

    public void generateKeys() {
    }

    private XMSSMTPrivateKeyParameters generatePrivateKey() {
    }

    protected Map getBDSState() {
    }

    public long getIndex() {
    }

    public XMSSMTParameters getParams() {
    }

    public byte[] getPublicSeed() {
    }

    protected XMSS getXMSS() {
        return this.xmss;
    }

    public void importState(byte[] arr_b, byte[] arr_b1) throws ParseException, ClassNotFoundException, IOException {
    }

    public byte[] sign(byte[] arr_b) {
        XMSSReducedSignature xMSSReducedSignature2;
        XMSSReducedSignature xMSSReducedSignature1;
        XMSSReducedSignature xMSSReducedSignature0;
        XMSSMTSignature xMSSMTSignature1;
        XMSSMTSignature xMSSMTSignature0;
        if(arr_b != null) {
            if(!this.getBDSState().isEmpty()) {
                long v = this.getIndex();
                int v1 = this.xmss.getParams().getHeight();
                if(XMSSUtil.isIndexValid(this.params.getHeight(), v)) {
                    byte[] arr_b1 = this.khf.PRF(this.privateKey.getSecretKeyPRF(), XMSSUtil.toBytesBigEndian(v, 0x20));
                    byte[][] arr2_b = new byte[3][];
                    arr2_b[0] = arr_b1;
                    int v2 = 1;
                    arr2_b[1] = this.privateKey.getRoot();
                    arr2_b[2] = XMSSUtil.toBytesBigEndian(v, this.params.getDigestSize());
                    byte[] arr_b2 = XMSSUtil.concat(arr2_b);
                    byte[] arr_b3 = this.khf.HMsg(arr_b2, arr_b);
                    try {
                        xMSSMTSignature0 = new Builder(this.params).withIndex(v).withRandom(arr_b1).build();
                    }
                    catch(ParseException parseException0) {
                        parseException0.printStackTrace();
                        xMSSMTSignature1 = null;
                        goto label_21;
                    }
                    xMSSMTSignature1 = xMSSMTSignature0;
                label_21:
                    long v3 = v >> v1;
                    int v4 = XMSSUtil.getLeafIndex(v, v1);
                    this.xmss.setIndex(v4);
                    this.xmss.setPublicSeed(this.getPublicSeed());
                    OTSHashAddress oTSHashAddress0 = (OTSHashAddress)((org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder)new org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder().withTreeAddress(v3)).withOTSAddress(v4).build();
                    WOTSPlusSignature wOTSPlusSignature0 = this.xmss.wotsSign(arr_b3, oTSHashAddress0);
                    if(this.getBDSState().get(Integer.valueOf(0)) == null || v4 == 0) {
                        this.getBDSState().put(Integer.valueOf(0), new BDS(this.xmss));
                        ((BDS)this.getBDSState().get(Integer.valueOf(0))).initialize(oTSHashAddress0);
                    }
                    try {
                        xMSSReducedSignature0 = new org.bouncycastle.pqc.crypto.xmss.XMSSReducedSignature.Builder(this.xmss.getParams()).withWOTSPlusSignature(wOTSPlusSignature0).withAuthPath(((BDS)this.getBDSState().get(Integer.valueOf(0))).getAuthenticationPath()).build();
                    }
                    catch(ParseException parseException1) {
                        parseException1.printStackTrace();
                        xMSSReducedSignature0 = null;
                    }
                    xMSSMTSignature1.getReducedSignatures().add(xMSSReducedSignature0);
                    int v5 = (1 << v1) - 1;
                    if(v4 < v5) {
                        ((BDS)this.getBDSState().get(Integer.valueOf(0))).nextAuthenticationPath(oTSHashAddress0);
                    }
                    while(v2 < this.params.getLayers()) {
                        int v6 = XMSSUtil.getLeafIndex(v3, v1);
                        v3 >>= v1;
                        this.xmss.setIndex(v6);
                        OTSHashAddress oTSHashAddress1 = (OTSHashAddress)((org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder)((org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder)new org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder().withLayerAddress(v2)).withTreeAddress(v3)).withOTSAddress(v6).build();
                        WOTSPlusSignature wOTSPlusSignature1 = this.xmss.wotsSign(((BDS)this.getBDSState().get(Integer.valueOf(v2 - 1))).getRoot().getValue(), oTSHashAddress1);
                        if(this.getBDSState().get(Integer.valueOf(v2)) != null && !XMSSUtil.isNewBDSInitNeeded(v, v1, v2)) {
                            xMSSReducedSignature1 = xMSSReducedSignature0;
                        }
                        else {
                            xMSSReducedSignature1 = xMSSReducedSignature0;
                            this.getBDSState().put(Integer.valueOf(v2), new BDS(this.xmss));
                            ((BDS)this.getBDSState().get(Integer.valueOf(v2))).initialize(oTSHashAddress1);
                        }
                        try {
                            xMSSReducedSignature2 = new org.bouncycastle.pqc.crypto.xmss.XMSSReducedSignature.Builder(this.xmss.getParams()).withWOTSPlusSignature(wOTSPlusSignature1).withAuthPath(((BDS)this.getBDSState().get(Integer.valueOf(v2))).getAuthenticationPath()).build();
                        }
                        catch(ParseException parseException2) {
                            parseException2.printStackTrace();
                            xMSSReducedSignature0 = xMSSReducedSignature1;
                            goto label_61;
                        }
                        xMSSReducedSignature0 = xMSSReducedSignature2;
                    label_61:
                        xMSSMTSignature1.getReducedSignatures().add(xMSSReducedSignature0);
                        if(v6 < v5 && (XMSSUtil.isNewAuthenticationPathNeeded(v, v1, v2))) {
                            ((BDS)this.getBDSState().get(Integer.valueOf(v2))).nextAuthenticationPath(oTSHashAddress1);
                        }
                        ++v2;
                    }
                    try {
                        this.privateKey = new org.bouncycastle.pqc.crypto.xmss.XMSSMTPrivateKeyParameters.Builder(this.params).withIndex(v + 1L).withSecretKeySeed(this.privateKey.getSecretKeySeed()).withSecretKeyPRF(this.privateKey.getSecretKeyPRF()).withPublicSeed(this.privateKey.getPublicSeed()).withRoot(this.privateKey.getRoot()).withBDSState(this.privateKey.getBDSState()).build();
                        return xMSSMTSignature1.toByteArray();
                    }
                    catch(ParseException parseException3) {
                        parseException3.printStackTrace();
                        return xMSSMTSignature1.toByteArray();
                    }
                    catch(ClassNotFoundException classNotFoundException0) {
                        classNotFoundException0.printStackTrace();
                        return xMSSMTSignature1.toByteArray();
                    }
                    catch(IOException iOException0) {
                        iOException0.printStackTrace();
                        return xMSSMTSignature1.toByteArray();
                    }
                }
                throw new IllegalArgumentException("index out of bounds");
            }
            throw new IllegalStateException("not initialized");
        }
        throw new NullPointerException("message == null");
    }

    public boolean verifySignature(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) throws ParseException {
    }
}

