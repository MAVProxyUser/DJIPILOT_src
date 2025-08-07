package androidx.recyclerview.widget;

import java.util.List;

class OpReorderer {
    interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateOp arg1);

        UpdateOp Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, int arg3, Object arg4);
    }

    final Callback aFX;

    OpReorderer(Callback opReorderer$Callback0) {
    }

    private int Wwwwwwwwwwwwww(List list0) {
    }

    void Wwwwwwwwwwwwwww(List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1) {
        UpdateOp adapterHelper$UpdateOp0 = (UpdateOp)list0.get(v);
        UpdateOp adapterHelper$UpdateOp1 = (UpdateOp)list0.get(v1);
        switch(adapterHelper$UpdateOp1.cmd) {
            case 1: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, v, adapterHelper$UpdateOp0, v1, adapterHelper$UpdateOp1);
                return;
            }
            case 2: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, v, adapterHelper$UpdateOp0, v1, adapterHelper$UpdateOp1);
                return;
            }
            case 4: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, v, adapterHelper$UpdateOp0, v1, adapterHelper$UpdateOp1);
                return;
            }
            default: {
                return;
            }
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, UpdateOp adapterHelper$UpdateOp0, int v1, UpdateOp adapterHelper$UpdateOp1) {
        UpdateOp adapterHelper$UpdateOp3;
        UpdateOp adapterHelper$UpdateOp2 = null;
        if(adapterHelper$UpdateOp0.aAe < adapterHelper$UpdateOp1.aAd) {
            --adapterHelper$UpdateOp1.aAd;
            adapterHelper$UpdateOp3 = null;
        }
        else if(adapterHelper$UpdateOp0.aAe < adapterHelper$UpdateOp1.aAd + adapterHelper$UpdateOp1.aAe) {
            --adapterHelper$UpdateOp1.aAe;
            adapterHelper$UpdateOp3 = this.aFX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(4, adapterHelper$UpdateOp0.aAd, 1, adapterHelper$UpdateOp1.payload);
        }
        else {
            adapterHelper$UpdateOp3 = null;
        }
        if(adapterHelper$UpdateOp0.aAd <= adapterHelper$UpdateOp1.aAd) {
            ++adapterHelper$UpdateOp1.aAd;
        }
        else if(adapterHelper$UpdateOp0.aAd < adapterHelper$UpdateOp1.aAd + adapterHelper$UpdateOp1.aAe) {
            int v2 = adapterHelper$UpdateOp1.aAd + adapterHelper$UpdateOp1.aAe - adapterHelper$UpdateOp0.aAd;
            adapterHelper$UpdateOp2 = this.aFX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(4, adapterHelper$UpdateOp0.aAd + 1, v2, adapterHelper$UpdateOp1.payload);
            adapterHelper$UpdateOp1.aAe -= v2;
        }
        list0.set(v1, adapterHelper$UpdateOp0);
        if(adapterHelper$UpdateOp1.aAe > 0) {
            list0.set(v, adapterHelper$UpdateOp1);
        }
        else {
            list0.remove(v);
            this.aFX.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(adapterHelper$UpdateOp1);
        }
        if(adapterHelper$UpdateOp3 != null) {
            list0.add(v, adapterHelper$UpdateOp3);
        }
        if(adapterHelper$UpdateOp2 != null) {
            list0.add(v, adapterHelper$UpdateOp2);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, UpdateOp adapterHelper$UpdateOp0, int v1, UpdateOp adapterHelper$UpdateOp1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, UpdateOp adapterHelper$UpdateOp0, int v1, UpdateOp adapterHelper$UpdateOp1) {
    }
}

