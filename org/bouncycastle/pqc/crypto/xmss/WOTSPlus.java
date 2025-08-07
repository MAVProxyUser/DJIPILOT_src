package org.bouncycastle.pqc.crypto.xmss;

import java.util.ArrayList;
import java.util.List;

public final class WOTSPlus {
    private final KeyedHashFunctions khf;
    private final WOTSPlusParameters params;
    private byte[] publicSeed;
    private byte[] secretKeySeed;

    protected WOTSPlus(WOTSPlusParameters wOTSPlusParameters0) {
        if(wOTSPlusParameters0 != null) {
            this.params = wOTSPlusParameters0;
            int v = wOTSPlusParameters0.getDigestSize();
            this.khf = new KeyedHashFunctions(wOTSPlusParameters0.getDigest(), v);
            this.secretKeySeed = new byte[v];
            this.publicSeed = new byte[v];
            return;
        }
        throw new NullPointerException("params == null");
    }

    private byte[] chain(byte[] arr_b, int v, int v1, OTSHashAddress oTSHashAddress0) {
        int v2 = this.params.getDigestSize();
        if(arr_b != null) {
            if(arr_b.length == v2) {
                if(oTSHashAddress0 != null) {
                    if(oTSHashAddress0.toByteArray() != null) {
                        int v3 = v + v1;
                        if(v3 <= this.params.getWinternitzParameter() - 1) {
                            if(v1 == 0) {
                                return arr_b;
                            }
                            byte[] arr_b1 = this.chain(arr_b, v, v1 - 1, oTSHashAddress0);
                            OTSHashAddress oTSHashAddress1 = (OTSHashAddress)((Builder)((Builder)((Builder)new Builder().withLayerAddress(oTSHashAddress0.getLayerAddress())).withTreeAddress(oTSHashAddress0.getTreeAddress())).withOTSAddress(oTSHashAddress0.getOTSAddress()).withChainAddress(oTSHashAddress0.getChainAddress()).withHashAddress(v3 - 1).withKeyAndMask(0)).build();
                            byte[] arr_b2 = this.publicSeed;
                            byte[] arr_b3 = oTSHashAddress1.toByteArray();
                            byte[] arr_b4 = this.khf.PRF(arr_b2, arr_b3);
                            OTSHashAddress oTSHashAddress2 = (OTSHashAddress)((Builder)((Builder)((Builder)new Builder().withLayerAddress(oTSHashAddress1.getLayerAddress())).withTreeAddress(oTSHashAddress1.getTreeAddress())).withOTSAddress(oTSHashAddress1.getOTSAddress()).withChainAddress(oTSHashAddress1.getChainAddress()).withHashAddress(oTSHashAddress1.getHashAddress()).withKeyAndMask(1)).build();
                            byte[] arr_b5 = this.publicSeed;
                            byte[] arr_b6 = oTSHashAddress2.toByteArray();
                            byte[] arr_b7 = this.khf.PRF(arr_b5, arr_b6);
                            byte[] arr_b8 = new byte[v2];
                            for(int v4 = 0; v4 < v2; ++v4) {
                                arr_b8[v4] = (byte)(arr_b1[v4] ^ arr_b7[v4]);
                            }
                            return this.khf.F(arr_b4, arr_b8);
                        }
                        throw new IllegalArgumentException("max chain length must not be greater than w");
                    }
                    throw new NullPointerException("otsHashAddress byte array == null");
                }
                throw new NullPointerException("otsHashAddress == null");
            }
            throw new IllegalArgumentException("startHash needs to be " + v2 + "bytes");
        }
        throw new NullPointerException("startHash == null");
    }

    private List convertToBaseW(byte[] arr_b, int v, int v1) {
        if(arr_b != null) {
            switch(v) {
                case 4: 
                case 16: {
                    break;
                }
                default: {
                    throw new IllegalArgumentException("w needs to be 4 or 16");
                }
            }
            int v2 = XMSSUtil.log2(v);
            if(v1 <= arr_b.length * 8 / v2) {
                List list0 = new ArrayList();
                for(int v3 = 0; v3 < arr_b.length; ++v3) {
                    for(int v4 = 8 - v2; v4 >= 0; v4 -= v2) {
                        ((ArrayList)list0).add(Integer.valueOf(arr_b[v3] >> v4 & v - 1));
                        if(((ArrayList)list0).size() == v1) {
                            return list0;
                        }
                    }
                }
                return list0;
            }
            throw new IllegalArgumentException("outLength too big");
        }
        throw new NullPointerException("msg == null");
    }

    private byte[] expandSecretKeySeed(int v) {
    }

    protected KeyedHashFunctions getKhf() {
    }

    protected WOTSPlusParameters getParams() {
        return this.params;
    }

    protected WOTSPlusPrivateKeyParameters getPrivateKey() {
    }

    protected WOTSPlusPublicKeyParameters getPublicKey(OTSHashAddress oTSHashAddress0) {
        if(oTSHashAddress0 != null) {
            byte[][] arr2_b = new byte[this.params.getLen()][];
            OTSHashAddress oTSHashAddress1 = oTSHashAddress0;
            for(int v = 0; v < this.params.getLen(); ++v) {
                oTSHashAddress1 = (OTSHashAddress)((Builder)((Builder)((Builder)new Builder().withLayerAddress(oTSHashAddress1.getLayerAddress())).withTreeAddress(oTSHashAddress1.getTreeAddress())).withOTSAddress(oTSHashAddress1.getOTSAddress()).withChainAddress(v).withHashAddress(oTSHashAddress1.getHashAddress()).withKeyAndMask(oTSHashAddress1.getKeyAndMask())).build();
                arr2_b[v] = this.chain(this.expandSecretKeySeed(v), 0, this.params.getWinternitzParameter() - 1, oTSHashAddress1);
            }
            return new WOTSPlusPublicKeyParameters(this.params, arr2_b);
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    protected WOTSPlusPublicKeyParameters getPublicKeyFromSignature(byte[] arr_b, WOTSPlusSignature wOTSPlusSignature0, OTSHashAddress oTSHashAddress0) {
    }

    protected byte[] getPublicSeed() {
        return XMSSUtil.cloneArray(this.publicSeed);
    }

    protected byte[] getSecretKeySeed() {
        return XMSSUtil.cloneArray(this.getSecretKeySeed());
    }

    protected void importKeys(byte[] arr_b, byte[] arr_b1) {
        if(arr_b != null) {
            if(arr_b.length == this.params.getDigestSize()) {
                if(arr_b1 != null) {
                    if(arr_b1.length == this.params.getDigestSize()) {
                        this.secretKeySeed = arr_b;
                        this.publicSeed = arr_b1;
                        return;
                    }
                    throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
                }
                throw new NullPointerException("publicSeed == null");
            }
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        throw new NullPointerException("secretKeySeed == null");
    }

    protected WOTSPlusSignature sign(byte[] arr_b, OTSHashAddress oTSHashAddress0) {
    }

    protected boolean verifySignature(byte[] arr_b, WOTSPlusSignature wOTSPlusSignature0, OTSHashAddress oTSHashAddress0) {
    }
}

