package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public final class BDS implements Serializable {
    final class TreeHash implements Serializable {
        private boolean finished;
        private int height;
        private final int initialHeight;
        private boolean initialized;
        private int nextIndex;
        private static final long serialVersionUID;
        private XMSSNode tailNode;

        private TreeHash(BDS bDS0, int v) {
        }

        TreeHash(BDS bDS0, int v, org.bouncycastle.pqc.crypto.xmss.BDS.1 bDS$10) {
        }

        static int access$1000(TreeHash bDS$TreeHash0) {
        }

        static int access$1100(TreeHash bDS$TreeHash0) {
        }

        static void access$400(TreeHash bDS$TreeHash0, XMSSNode xMSSNode0) {
        }

        static XMSSNode access$500(TreeHash bDS$TreeHash0) {
        }

        static void access$600(TreeHash bDS$TreeHash0, int v) {
        }

        static void access$700(TreeHash bDS$TreeHash0, OTSHashAddress oTSHashAddress0) {
        }

        static boolean access$800(TreeHash bDS$TreeHash0) {
        }

        static boolean access$900(TreeHash bDS$TreeHash0) {
        }

        private int getHeight() {
        }

        private int getIndexLeaf() {
            return this.nextIndex;
        }

        private void initialize(int v) {
        }

        private boolean isFinished() {
        }

        private boolean isInitialized() {
        }

        private void setNode(XMSSNode xMSSNode0) {
        }

        private void update(OTSHashAddress oTSHashAddress0) {
        }
    }

    private List authenticationPath;
    private int index;
    private int k;
    private Map keep;
    private Map retain;
    private XMSSNode root;
    private static final long serialVersionUID;
    private Stack stack;
    private List treeHashInstances;
    private final int treeHeight;
    private transient WOTSPlus wotsPlus;
    private transient XMSS xmss;

    protected BDS(XMSS xMSS0) {
    }

    static XMSS access$000(BDS bDS0) {
    }

    static WOTSPlus access$100(BDS bDS0) {
    }

    static Stack access$200(BDS bDS0) {
    }

    protected List getAuthenticationPath() {
    }

    protected int getIndex() {
    }

    protected XMSSNode getRoot() {
        return this.root.clone();
    }

    private TreeHash getTreeHashInstanceForUpdate() {
    }

    protected int getTreeHeight() {
    }

    protected XMSSNode initialize(OTSHashAddress oTSHashAddress0) {
    }

    private void initializeTreeHashInstances() {
    }

    protected void nextAuthenticationPath(OTSHashAddress oTSHashAddress0) {
        Object object0;
        List list0;
        if(oTSHashAddress0 != null) {
            if(this.index <= (1 << this.treeHeight) - 2) {
                LTreeAddress lTreeAddress0 = (LTreeAddress)((Builder)((Builder)new Builder().withLayerAddress(oTSHashAddress0.getLayerAddress())).withTreeAddress(oTSHashAddress0.getTreeAddress())).build();
                HashTreeAddress hashTreeAddress0 = (HashTreeAddress)((org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.Builder)((org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.Builder)new org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.Builder().withLayerAddress(oTSHashAddress0.getLayerAddress())).withTreeAddress(oTSHashAddress0.getTreeAddress())).build();
                int v = XMSSUtil.calculateTau(this.index, this.treeHeight);
                if((this.index >> v + 1 & 1) == 0 && v < this.treeHeight - 1) {
                    this.keep.put(Integer.valueOf(v), ((XMSSNode)this.authenticationPath.get(v)).clone());
                }
                if(v == 0) {
                    oTSHashAddress0 = (OTSHashAddress)((org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder)((org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder)((org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder)new org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder().withLayerAddress(oTSHashAddress0.getLayerAddress())).withTreeAddress(oTSHashAddress0.getTreeAddress())).withOTSAddress(this.index).withChainAddress(oTSHashAddress0.getChainAddress()).withHashAddress(oTSHashAddress0.getHashAddress()).withKeyAndMask(oTSHashAddress0.getKeyAndMask())).build();
                    this.wotsPlus.importKeys(this.xmss.getWOTSPlusSecretKey(oTSHashAddress0), this.xmss.getPublicSeed());
                    WOTSPlusPublicKeyParameters wOTSPlusPublicKeyParameters0 = this.wotsPlus.getPublicKey(oTSHashAddress0);
                    LTreeAddress lTreeAddress1 = (LTreeAddress)((Builder)((Builder)((Builder)new Builder().withLayerAddress(lTreeAddress0.getLayerAddress())).withTreeAddress(lTreeAddress0.getTreeAddress())).withLTreeAddress(this.index).withTreeHeight(lTreeAddress0.getTreeHeight()).withTreeIndex(lTreeAddress0.getTreeIndex()).withKeyAndMask(lTreeAddress0.getKeyAndMask())).build();
                    XMSSNode xMSSNode0 = this.xmss.lTree(wOTSPlusPublicKeyParameters0, lTreeAddress1);
                    this.authenticationPath.set(0, xMSSNode0);
                }
                else {
                    HashTreeAddress hashTreeAddress1 = (HashTreeAddress)((org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.Builder)((org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.Builder)((org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.Builder)new org.bouncycastle.pqc.crypto.xmss.HashTreeAddress.Builder().withLayerAddress(hashTreeAddress0.getLayerAddress())).withTreeAddress(hashTreeAddress0.getTreeAddress())).withTreeHeight(v - 1).withTreeIndex(this.index >> v).withKeyAndMask(hashTreeAddress0.getKeyAndMask())).build();
                    XMSSNode xMSSNode1 = this.xmss.randomizeHash(((XMSSNode)this.authenticationPath.get(v - 1)), ((XMSSNode)this.keep.get(Integer.valueOf(v - 1))), hashTreeAddress1);
                    this.authenticationPath.set(v, new XMSSNode(xMSSNode1.getHeight() + 1, xMSSNode1.getValue()));
                    this.keep.remove(Integer.valueOf(v - 1));
                    for(int v2 = 0; v2 < v; ++v2) {
                        if(v2 < this.treeHeight - this.k) {
                            list0 = this.authenticationPath;
                            object0 = TreeHash.access$500(((TreeHash)this.treeHashInstances.get(v2))).clone();
                        }
                        else {
                            list0 = this.authenticationPath;
                            object0 = ((LinkedList)this.retain.get(Integer.valueOf(v2))).removeFirst();
                        }
                        list0.set(v2, object0);
                    }
                    int v3 = Math.min(v, this.treeHeight - this.k);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        int v5 = this.index + 1 + (1 << v4) * 3;
                        if(v5 < 1 << this.treeHeight) {
                            TreeHash.access$600(((TreeHash)this.treeHashInstances.get(v4)), v5);
                        }
                    }
                }
                for(int v1 = 0; v1 < this.treeHeight - this.k >> 1; ++v1) {
                    TreeHash bDS$TreeHash0 = this.getTreeHashInstanceForUpdate();
                    if(bDS$TreeHash0 != null) {
                        TreeHash.access$700(bDS$TreeHash0, oTSHashAddress0);
                    }
                }
                ++this.index;
                return;
            }
            throw new IllegalStateException("index out of bounds");
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    protected void setXMSS(XMSS xMSS0) {
        this.xmss = xMSS0;
        this.wotsPlus = xMSS0.getWOTSPlus();
    }

    protected void validate() {
    }

    class org.bouncycastle.pqc.crypto.xmss.BDS.1 {
    }

}

