package androidx.recyclerview.widget;

import androidx.core.util.Pools.Pool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class AdapterHelper implements Callback {
    interface androidx.recyclerview.widget.AdapterHelper.Callback {
        void IIl(int arg1, int arg2);

        void IIll(int arg1, int arg2);

        void IIlll(int arg1, int arg2);

        void O0000000000(int arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, Object arg3);

        ViewHolder aE(int arg1);
    }

    static class UpdateOp {
        static final int POOL_SIZE;
        static final int aAa;
        static final int aAb;
        static final int aAc;
        int aAd;
        int aAe;
        static final int azZ;
        int cmd;
        Object payload;

        UpdateOp(int v, int v1, int v2, Object object0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        String mz() {
        }

        @Override
        public String toString() {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    static final int azP;
    static final int azQ;
    private Pool azR;
    final ArrayList azS;
    final ArrayList azT;
    final androidx.recyclerview.widget.AdapterHelper.Callback azU;
    Runnable azV;
    final boolean azW;
    final OpReorderer azX;
    private int azY;

    AdapterHelper(androidx.recyclerview.widget.AdapterHelper.Callback adapterHelper$Callback0) {
        this(adapterHelper$Callback0, false);
    }

    AdapterHelper(androidx.recyclerview.widget.AdapterHelper.Callback adapterHelper$Callback0, boolean z) {
    }

    boolean IIllll(int v, int v1) {
    }

    boolean IIlllll(int v, int v1) {
    }

    int IIllllll(int v, int v1) {
        int v2 = this.azT.size();
        while(v1 < v2) {
            UpdateOp adapterHelper$UpdateOp0 = (UpdateOp)this.azT.get(v1);
            if(adapterHelper$UpdateOp0.cmd != 8) {
                if(adapterHelper$UpdateOp0.aAd <= v) {
                    switch(adapterHelper$UpdateOp0.cmd) {
                        case 1: {
                            v += adapterHelper$UpdateOp0.aAe;
                            break;
                        }
                        case 2: {
                            if(v < adapterHelper$UpdateOp0.aAd + adapterHelper$UpdateOp0.aAe) {
                                return -1;
                            }
                            v -= adapterHelper$UpdateOp0.aAe;
                        }
                    }
                }
            }
            else if(adapterHelper$UpdateOp0.aAd == v) {
                v = adapterHelper$UpdateOp0.aAe;
            }
            else {
                if(adapterHelper$UpdateOp0.aAd < v) {
                    --v;
                }
                if(adapterHelper$UpdateOp0.aAe <= v) {
                    ++v;
                }
            }
            ++v1;
        }
        return v;
    }

    private int IIlllllll(int v, int v1) {
    }

    boolean Wwwwwwwwwwwwww(int v, int v1, int v2) {
        if(v == v1) {
            return false;
        }
        if(v2 == 1) {
            UpdateOp adapterHelper$UpdateOp0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(8, v, v1, null);
            this.azS.add(adapterHelper$UpdateOp0);
            this.azY |= 8;
            return this.azS.size() == 1;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    void Wwwwwwwwwwwwwwwwww(List list0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(((UpdateOp)list0.get(v1)));
        }
        list0.clear();
    }

    @Override  // androidx.recyclerview.widget.OpReorderer$Callback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0) {
    }

    @Override  // androidx.recyclerview.widget.OpReorderer$Callback
    public UpdateOp Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, Object object0) {
        UpdateOp adapterHelper$UpdateOp0 = (UpdateOp)this.azR.acquire();
        if(adapterHelper$UpdateOp0 == null) {
            return new UpdateOp(v, v1, v2, object0);
        }
        adapterHelper$UpdateOp0.cmd = v;
        adapterHelper$UpdateOp0.aAd = v1;
        adapterHelper$UpdateOp0.aAe = v2;
        adapterHelper$UpdateOp0.payload = object0;
        return adapterHelper$UpdateOp0;
    }

    AdapterHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp[] arr_adapterHelper$UpdateOp) {
        Collections.addAll(this.azS, arr_adapterHelper$UpdateOp);
        return this;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp adapterHelper$UpdateOp0, int v) {
    }

    private boolean aA(int v) {
    }

    boolean aB(int v) {
    }

    int aC(int v) {
        return this.IIllllll(v, 0);
    }

    public int aD(int v) {
    }

    boolean hasUpdates() {
    }

    void mu() {
    }

    void mw() {
    }

    boolean mx() {
    }

    void my() {
    }

    void reset() {
    }
}

