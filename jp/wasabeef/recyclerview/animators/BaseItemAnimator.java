package jp.wasabeef.recyclerview.animators;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.SimpleItemAnimator;
import java.util.ArrayList;
import java.util.List;
import jp.wasabeef.recyclerview.internal.ViewHelper;

public abstract class BaseItemAnimator extends SimpleItemAnimator {
    static class ChangeInfo {
        public ViewHolder aBA;
        public ViewHolder aBB;
        public int aBC;
        public int aBD;
        public int aBE;
        public int aBF;

        private ChangeInfo(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1) {
        }

        private ChangeInfo(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1, int v, int v1, int v2, int v3) {
        }

        ChangeInfo(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1, int v, int v1, int v2, int v3, jp.wasabeef.recyclerview.animators.BaseItemAnimator.1 baseItemAnimator$10) {
        }

        @Override
        public String toString() {
        }
    }

    public class DefaultAddVpaListener extends VpaListenerAdapter {
        ViewHolder aEj;
        final BaseItemAnimator nvp;

        public DefaultAddVpaListener(BaseItemAnimator baseItemAnimator0, ViewHolder recyclerView$ViewHolder0) {
        }

        @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }
    }

    public class DefaultRemoveVpaListener extends VpaListenerAdapter {
        ViewHolder aEj;
        final BaseItemAnimator nvp;

        public DefaultRemoveVpaListener(BaseItemAnimator baseItemAnimator0, ViewHolder recyclerView$ViewHolder0) {
        }

        @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            ViewHelper.t(view0);
            this.nvp.Wwwwwwwww(this.aEj);
            this.nvp.aBm.remove(this.aEj);
            this.nvp.mR();
        }

        @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }
    }

    static class MoveInfo {
        public int aBC;
        public int aBD;
        public int aBE;
        public int aBF;
        public ViewHolder aBG;

        private MoveInfo(ViewHolder recyclerView$ViewHolder0, int v, int v1, int v2, int v3) {
        }

        MoveInfo(ViewHolder recyclerView$ViewHolder0, int v, int v1, int v2, int v3, jp.wasabeef.recyclerview.animators.BaseItemAnimator.1 baseItemAnimator$10) {
        }
    }

    static class VpaListenerAdapter implements ViewPropertyAnimatorListener {
        private VpaListenerAdapter() {
        }

        VpaListenerAdapter(jp.wasabeef.recyclerview.animators.BaseItemAnimator.1 baseItemAnimator$10) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }
    }

    private static final boolean DEBUG;
    private ArrayList aBd;
    private ArrayList aBe;
    private ArrayList aBf;
    private ArrayList aBg;
    private ArrayList aBh;
    private ArrayList aBi;
    private ArrayList aBj;
    protected ArrayList aBk;
    private ArrayList aBl;
    protected ArrayList aBm;
    private ArrayList aBn;
    protected Interpolator mInterpolator;

    protected long Kkk(ViewHolder recyclerView$ViewHolder0) {
        return Math.abs(((long)recyclerView$ViewHolder0.getAdapterPosition()) * this.oj() / 4L);
    }

    protected long Kkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    private void Kkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    private void Kkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    private void Kkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    private void Kkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    protected void Kkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    protected void Kkkkkkkkkk(ViewHolder recyclerView$ViewHolder0) {
    }

    void Wwwwwwwwwwwwwwww(List list0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator baseItemAnimator0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator baseItemAnimator0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1);

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator baseItemAnimator0) {
    }

    @Override  // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0);
        this.Kkkkkkk(recyclerView$ViewHolder0);
        this.aBe.add(recyclerView$ViewHolder0);
        return true;
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator baseItemAnimator0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v, int v1, int v2, int v3) {
        View view0 = recyclerView$ViewHolder0.itemView;
        int v4 = v2 - v;
        int v5 = v3 - v1;
        if(v4 != 0) {
            ViewCompat.Kkkk(view0).Wwwwwwwwwwwwwwwww(0.0f);
        }
        if(v5 != 0) {
            ViewCompat.Kkkk(view0).Wwwwwwwwwwwwwwww(0.0f);
        }
        this.aBl.add(recyclerView$ViewHolder0);
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0 = ViewCompat.Kkkk(view0);
        viewPropertyAnimatorCompat0.Wwwwwwwwwwwwwwwwww(this.oi()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VpaListenerAdapter(recyclerView$ViewHolder0, v4, v5, viewPropertyAnimatorCompat0) {
            final ViewHolder aBs;
            final int aBu;
            final int aBv;
            final BaseItemAnimator nvp;
            final ViewPropertyAnimatorCompat nvq;

            @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwww(View view0) {
            }

            @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }

            @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }
        }).start();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChangeInfo baseItemAnimator$ChangeInfo0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder arg1);

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator baseItemAnimator0) {
        return baseItemAnimator0.aBi;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ViewHolder recyclerView$ViewHolder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChangeInfo baseItemAnimator$ChangeInfo0) {

        class jp.wasabeef.recyclerview.animators.BaseItemAnimator.5 extends VpaListenerAdapter {
            final BaseItemAnimator nvp;
            final ChangeInfo nvr;
            final ViewPropertyAnimatorCompat nvs;

            jp.wasabeef.recyclerview.animators.BaseItemAnimator.5(ChangeInfo baseItemAnimator$ChangeInfo0, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0) {
                BaseItemAnimator.this = baseItemAnimator0;
                this.nvr = baseItemAnimator$ChangeInfo0;
                this.nvs = viewPropertyAnimatorCompat0;
                super(null);
            }

            @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
                this.nvs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
                ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, 1.0f);
                ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, 0.0f);
                ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, 0.0f);
                BaseItemAnimator.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nvr.aBA, true);
                BaseItemAnimator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator.this).remove(this.nvr.aBA);
                BaseItemAnimator.this.mR();
            }

            @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }
        }


        class jp.wasabeef.recyclerview.animators.BaseItemAnimator.6 extends VpaListenerAdapter {
            final View aBz;
            final BaseItemAnimator nvp;
            final ChangeInfo nvr;
            final ViewPropertyAnimatorCompat nvt;

            jp.wasabeef.recyclerview.animators.BaseItemAnimator.6(ChangeInfo baseItemAnimator$ChangeInfo0, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0, View view0) {
                BaseItemAnimator.this = baseItemAnimator0;
                this.nvr = baseItemAnimator$ChangeInfo0;
                this.nvt = viewPropertyAnimatorCompat0;
                this.aBz = view0;
                super(null);
            }

            @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }

            @Override  // jp.wasabeef.recyclerview.animators.BaseItemAnimator$VpaListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator baseItemAnimator0, ViewHolder recyclerView$ViewHolder0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator baseItemAnimator0, ViewHolder recyclerView$ViewHolder0, int v, int v1, int v2, int v3) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseItemAnimator baseItemAnimator0, ChangeInfo baseItemAnimator$ChangeInfo0) {
        baseItemAnimator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseItemAnimator$ChangeInfo0);
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChangeInfo baseItemAnimator$ChangeInfo0, ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v, int v1, int v2, int v3) {
        View view0 = recyclerView$ViewHolder0.itemView;
        int v4 = (int)(((float)v) + ViewCompat.Kkkkkkkkk(recyclerView$ViewHolder0.itemView));
        int v5 = (int)(((float)v1) + ViewCompat.Kkkkkkkk(recyclerView$ViewHolder0.itemView));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0);
        int v6 = v2 - v4;
        int v7 = v3 - v5;
        if(v6 == 0 && v7 == 0) {
            this.Wwwwwwww(recyclerView$ViewHolder0);
            return false;
        }
        if(v6 != 0) {
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, ((float)(-v6)));
        }
        if(v7 != 0) {
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, ((float)(-v7)));
        }
        this.aBf.add(new MoveInfo(recyclerView$ViewHolder0, v4, v5, v2, v3, null));
        return true;
    }

    @Override  // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public boolean isRunning() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public void mQ() {

        class jp.wasabeef.recyclerview.animators.BaseItemAnimator.1 implements Runnable {
            final ArrayList aBo;
            final BaseItemAnimator nvp;

            jp.wasabeef.recyclerview.animators.BaseItemAnimator.1(BaseItemAnimator baseItemAnimator0, ArrayList arrayList0) {
            }

            @Override
            public void run() {
            }
        }


        class jp.wasabeef.recyclerview.animators.BaseItemAnimator.2 implements Runnable {
            final ArrayList aBq;
            final BaseItemAnimator nvp;

            jp.wasabeef.recyclerview.animators.BaseItemAnimator.2(BaseItemAnimator baseItemAnimator0, ArrayList arrayList0) {
            }

            @Override
            public void run() {
            }
        }


        class jp.wasabeef.recyclerview.animators.BaseItemAnimator.3 implements Runnable {
            final ArrayList aBr;
            final BaseItemAnimator nvp;

            jp.wasabeef.recyclerview.animators.BaseItemAnimator.3(ArrayList arrayList0) {
                BaseItemAnimator.this = baseItemAnimator0;
                this.aBr = arrayList0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void mR() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public void mS() {
        for(int v = this.aBf.size() - 1; v >= 0; --v) {
            MoveInfo baseItemAnimator$MoveInfo0 = (MoveInfo)this.aBf.get(v);
            View view0 = baseItemAnimator$MoveInfo0.aBG.itemView;
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, 0.0f);
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, 0.0f);
            this.Wwwwwwww(baseItemAnimator$MoveInfo0.aBG);
            this.aBf.remove(v);
        }
        for(int v1 = this.aBd.size() - 1; v1 >= 0; --v1) {
            this.Wwwwwwwww(((ViewHolder)this.aBd.get(v1)));
            this.aBd.remove(v1);
        }
        for(int v2 = this.aBe.size() - 1; v2 >= 0; --v2) {
            ViewHolder recyclerView$ViewHolder0 = (ViewHolder)this.aBe.get(v2);
            ViewHelper.t(recyclerView$ViewHolder0.itemView);
            this.Wwwwwww(recyclerView$ViewHolder0);
            this.aBe.remove(v2);
        }
        for(int v3 = this.aBg.size() - 1; v3 >= 0; --v3) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ChangeInfo)this.aBg.get(v3)));
        }
        this.aBg.clear();
        if(!this.isRunning()) {
            return;
        }
        for(int v4 = this.aBi.size() - 1; v4 >= 0; --v4) {
            ArrayList arrayList0 = (ArrayList)this.aBi.get(v4);
            for(int v5 = arrayList0.size() - 1; v5 >= 0; --v5) {
                MoveInfo baseItemAnimator$MoveInfo1 = (MoveInfo)arrayList0.get(v5);
                View view1 = baseItemAnimator$MoveInfo1.aBG.itemView;
                ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, 0.0f);
                ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, 0.0f);
                this.Wwwwwwww(baseItemAnimator$MoveInfo1.aBG);
                arrayList0.remove(v5);
                if(arrayList0.isEmpty()) {
                    this.aBi.remove(arrayList0);
                }
            }
        }
        for(int v6 = this.aBh.size() - 1; v6 >= 0; --v6) {
            ArrayList arrayList1 = (ArrayList)this.aBh.get(v6);
            for(int v7 = arrayList1.size() - 1; v7 >= 0; --v7) {
                ViewHolder recyclerView$ViewHolder1 = (ViewHolder)arrayList1.get(v7);
                ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder1.itemView, 1.0f);
                this.Wwwwwww(recyclerView$ViewHolder1);
                if(v7 < arrayList1.size()) {
                    arrayList1.remove(v7);
                }
                if(arrayList1.isEmpty()) {
                    this.aBh.remove(arrayList1);
                }
            }
        }
        for(int v8 = this.aBj.size() - 1; v8 >= 0; --v8) {
            ArrayList arrayList2 = (ArrayList)this.aBj.get(v8);
            for(int v9 = arrayList2.size() - 1; v9 >= 0; --v9) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ChangeInfo)arrayList2.get(v9)));
                if(arrayList2.isEmpty()) {
                    this.aBj.remove(arrayList2);
                }
            }
        }
        this.Wwwwwwwwwwwwwwww(this.aBm);
        this.Wwwwwwwwwwwwwwww(this.aBl);
        this.Wwwwwwwwwwwwwwww(this.aBk);
        this.Wwwwwwwwwwwwwwww(this.aBn);
        this.om();
    }

    public void setInterpolator(Interpolator interpolator0) {
    }
}

