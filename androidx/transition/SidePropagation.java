package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

public class SidePropagation extends VisibilityPropagation {
    private float aNn;
    private int aOb;

    public SidePropagation() {
        this.aNn = 3.0f;
        this.aOb = 80;
    }

    private int Wwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        int v8 = this.aOb;
        int v9 = 1;
        if(v8 == 0x800003) {
            if(ViewCompat.Kkkkkkkkkkkkkkkkkkkk(view0) != 1) {
                v9 = 0;
            }
            v8 = v9 == 0 ? 3 : 5;
        }
        else if(v8 == 0x800005) {
            if(ViewCompat.Kkkkkkkkkkkkkkkkkkkk(view0) != 1) {
                v9 = 0;
            }
            v8 = v9 == 0 ? 5 : 3;
        }
        switch(v8) {
            case 3: {
                return v6 - v + Math.abs(v3 - v1);
            }
            case 5: {
                return v - v4 + Math.abs(v3 - v1);
            }
            case 0x30: {
                return v7 - v1 + Math.abs(v2 - v);
            }
            case 80: {
                return v1 - v5 + Math.abs(v2 - v);
            }
            default: {
                return 0;
            }
        }
    }

    @Override  // androidx.transition.TransitionPropagation
    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Transition transition0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    public void setPropagationSpeed(float f) {
    }

    public void setSide(int v) {
        this.aOb = v;
    }
}

