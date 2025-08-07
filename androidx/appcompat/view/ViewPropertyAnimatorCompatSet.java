package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.util.ArrayList;

public class ViewPropertyAnimatorCompatSet {
    ViewPropertyAnimatorListener gH;
    private boolean gI;
    private final ViewPropertyAnimatorListenerAdapter gJ;
    final ArrayList mAnimators;
    private long mDuration;
    private Interpolator mInterpolator;

    void QQOOOOOOOO() {
    }

    public ViewPropertyAnimatorCompatSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public ViewPropertyAnimatorCompatSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator interpolator0) {
    }

    public ViewPropertyAnimatorCompatSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0) {
        if(!this.gI) {
            this.mAnimators.add(viewPropertyAnimatorCompat0);
        }
        return this;
    }

    public ViewPropertyAnimatorCompatSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat1) {
    }

    public ViewPropertyAnimatorCompatSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorListener viewPropertyAnimatorListener0) {
    }

    public void cancel() {
        if(!this.gI) {
            return;
        }
        for(Object object0: this.mAnimators) {
            ((ViewPropertyAnimatorCompat)object0).cancel();
        }
        this.gI = false;
    }

    public void start() {
    }

    class androidx.appcompat.view.ViewPropertyAnimatorCompatSet.1 extends ViewPropertyAnimatorListenerAdapter {
        private boolean gK;
        private int gL;
        final ViewPropertyAnimatorCompatSet gM;

        androidx.appcompat.view.ViewPropertyAnimatorCompatSet.1(ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            int v = this.gL + 1;
            this.gL = v;
            if(v == this.gM.mAnimators.size()) {
                if(this.gM.gH != null) {
                    this.gM.gH.Wwwwwwwwwwwwwwwwwwwwwwwwwww(null);
                }
                this.onEnd();
            }
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            if(this.gK) {
                return;
            }
            this.gK = true;
            if(this.gM.gH != null) {
                this.gM.gH.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            }
        }

        void onEnd() {
            this.gL = 0;
            this.gK = false;
            this.gM.QQOOOOOOOO();
        }
    }

}

