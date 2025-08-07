package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;

public class DefaultItemAnimator extends SimpleItemAnimator {
    static class ChangeInfo {
        public ViewHolder aBA;
        public ViewHolder aBB;
        public int aBC;
        public int aBD;
        public int aBE;
        public int aBF;

        private ChangeInfo(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1) {
        }

        ChangeInfo(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1, int v, int v1, int v2, int v3) {
            this(recyclerView$ViewHolder0, recyclerView$ViewHolder1);
            this.aBC = v;
            this.aBD = v1;
            this.aBE = v2;
            this.aBF = v3;
        }

        @Override
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.aBA + ", newHolder=" + this.aBB + ", fromX=" + this.aBC + ", fromY=" + this.aBD + ", toX=" + this.aBE + ", toY=" + this.aBF + '}';
        }
    }

    static class MoveInfo {
        public int aBC;
        public int aBD;
        public int aBE;
        public int aBF;
        public ViewHolder aBG;

        MoveInfo(ViewHolder recyclerView$ViewHolder0, int v, int v1, int v2, int v3) {
        }
    }

    private static final boolean DEBUG;
    private static TimeInterpolator aBc;
    private ArrayList aBd;
    private ArrayList aBe;
    private ArrayList aBf;
    private ArrayList aBg;
    ArrayList aBh;
    ArrayList aBi;
    ArrayList aBj;
    ArrayList aBk;
    ArrayList aBl;
    ArrayList aBm;
    ArrayList aBn;

    public DefaultItemAnimator() {
        this.aBd = new ArrayList();
        this.aBe = new ArrayList();
        this.aBf = new ArrayList();
        this.aBg = new ArrayList();
        this.aBh = new ArrayList();
        this.aBi = new ArrayList();
        this.aBj = new ArrayList();
        this.aBk = new ArrayList();
        this.aBl = new ArrayList();
        this.aBm = new ArrayList();
        this.aBn = new ArrayList();
    }

    void Wwwwwwwwwwwwwwww(List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        if(DefaultItemAnimator.aBc == null) {
            DefaultItemAnimator.aBc = new ValueAnimator().getInterpolator();
        }
        recyclerView$ViewHolder0.itemView.animate().setInterpolator(DefaultItemAnimator.aBc);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {

        class androidx.recyclerview.widget.DefaultItemAnimator.5 extends AnimatorListenerAdapter {
            final View YQ;
            final DefaultItemAnimator aBp;
            final ViewHolder aBs;
            final ViewPropertyAnimator aBt;

            androidx.recyclerview.widget.DefaultItemAnimator.5(DefaultItemAnimator defaultItemAnimator0, ViewHolder recyclerView$ViewHolder0, View view0, ViewPropertyAnimator viewPropertyAnimator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    @Override  // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0);
        recyclerView$ViewHolder0.itemView.setAlpha(0.0f);
        this.aBe.add(recyclerView$ViewHolder0);
        return true;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChangeInfo defaultItemAnimator$ChangeInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {

        class androidx.recyclerview.widget.DefaultItemAnimator.4 extends AnimatorListenerAdapter {
            final View YQ;
            final DefaultItemAnimator aBp;
            final ViewHolder aBs;
            final ViewPropertyAnimator aBt;

            androidx.recyclerview.widget.DefaultItemAnimator.4(DefaultItemAnimator defaultItemAnimator0, ViewHolder recyclerView$ViewHolder0, ViewPropertyAnimator viewPropertyAnimator0, View view0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                this.aBt.setListener(null);
                this.YQ.setAlpha(1.0f);
                this.aBp.Wwwwwwwww(this.aBs);
                this.aBp.aBm.remove(this.aBs);
                this.aBp.mR();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v, int v1, int v2, int v3) {

        class androidx.recyclerview.widget.DefaultItemAnimator.6 extends AnimatorListenerAdapter {
            final View YQ;
            final DefaultItemAnimator aBp;
            final ViewHolder aBs;
            final ViewPropertyAnimator aBt;
            final int aBu;
            final int aBv;

            androidx.recyclerview.widget.DefaultItemAnimator.6(DefaultItemAnimator defaultItemAnimator0, ViewHolder recyclerView$ViewHolder0, int v, View view0, int v1, ViewPropertyAnimator viewPropertyAnimator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                this.aBt.setListener(null);
                this.aBp.Wwwwwwww(this.aBs);
                this.aBp.aBl.remove(this.aBs);
                this.aBp.mR();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ViewHolder recyclerView$ViewHolder0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChangeInfo defaultItemAnimator$ChangeInfo0, ViewHolder recyclerView$ViewHolder0) {
        boolean z = false;
        if(defaultItemAnimator$ChangeInfo0.aBB == recyclerView$ViewHolder0) {
            defaultItemAnimator$ChangeInfo0.aBB = null;
            goto label_7;
        }
        if(defaultItemAnimator$ChangeInfo0.aBA == recyclerView$ViewHolder0) {
            defaultItemAnimator$ChangeInfo0.aBA = null;
            z = true;
        label_7:
            recyclerView$ViewHolder0.itemView.setAlpha(1.0f);
            recyclerView$ViewHolder0.itemView.setTranslationX(0.0f);
            recyclerView$ViewHolder0.itemView.setTranslationY(0.0f);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$ViewHolder0, z);
            return true;
        }
        return false;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChangeInfo defaultItemAnimator$ChangeInfo0) {

        class androidx.recyclerview.widget.DefaultItemAnimator.7 extends AnimatorListenerAdapter {
            final View YQ;
            final DefaultItemAnimator aBp;
            final ChangeInfo aBw;
            final ViewPropertyAnimator aBx;

            androidx.recyclerview.widget.DefaultItemAnimator.7(DefaultItemAnimator defaultItemAnimator0, ChangeInfo defaultItemAnimator$ChangeInfo0, ViewPropertyAnimator viewPropertyAnimator0, View view0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }


        class androidx.recyclerview.widget.DefaultItemAnimator.8 extends AnimatorListenerAdapter {
            final DefaultItemAnimator aBp;
            final ChangeInfo aBw;
            final ViewPropertyAnimator aBy;
            final View aBz;

            androidx.recyclerview.widget.DefaultItemAnimator.8(DefaultItemAnimator defaultItemAnimator0, ChangeInfo defaultItemAnimator$ChangeInfo0, ViewPropertyAnimator viewPropertyAnimator0, View view0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    @Override  // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0) {
    }

    @Override  // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, ViewHolder recyclerView$ViewHolder1, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerView$ViewHolder0, List list0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public boolean isRunning() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public void mQ() {

        class androidx.recyclerview.widget.DefaultItemAnimator.1 implements Runnable {
            final ArrayList aBo;
            final DefaultItemAnimator aBp;

            androidx.recyclerview.widget.DefaultItemAnimator.1(DefaultItemAnimator defaultItemAnimator0, ArrayList arrayList0) {
            }

            @Override
            public void run() {
            }
        }


        class androidx.recyclerview.widget.DefaultItemAnimator.2 implements Runnable {
            final DefaultItemAnimator aBp;
            final ArrayList aBq;

            androidx.recyclerview.widget.DefaultItemAnimator.2(DefaultItemAnimator defaultItemAnimator0, ArrayList arrayList0) {
            }

            @Override
            public void run() {
                for(Object object0: this.aBq) {
                    this.aBp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ChangeInfo)object0));
                }
                this.aBq.clear();
                this.aBp.aBj.remove(this.aBq);
            }
        }


        class androidx.recyclerview.widget.DefaultItemAnimator.3 implements Runnable {
            final DefaultItemAnimator aBp;
            final ArrayList aBr;

            androidx.recyclerview.widget.DefaultItemAnimator.3(DefaultItemAnimator defaultItemAnimator0, ArrayList arrayList0) {
            }

            @Override
            public void run() {
            }
        }

    }

    void mR() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemAnimator
    public void mS() {
        for(int v = this.aBf.size() - 1; v >= 0; --v) {
            MoveInfo defaultItemAnimator$MoveInfo0 = (MoveInfo)this.aBf.get(v);
            View view0 = defaultItemAnimator$MoveInfo0.aBG.itemView;
            view0.setTranslationY(0.0f);
            view0.setTranslationX(0.0f);
            this.Wwwwwwww(defaultItemAnimator$MoveInfo0.aBG);
            this.aBf.remove(v);
        }
        for(int v1 = this.aBd.size() - 1; v1 >= 0; --v1) {
            this.Wwwwwwwww(((ViewHolder)this.aBd.get(v1)));
            this.aBd.remove(v1);
        }
        for(int v2 = this.aBe.size() - 1; v2 >= 0; --v2) {
            ViewHolder recyclerView$ViewHolder0 = (ViewHolder)this.aBe.get(v2);
            recyclerView$ViewHolder0.itemView.setAlpha(1.0f);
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
                MoveInfo defaultItemAnimator$MoveInfo1 = (MoveInfo)arrayList0.get(v5);
                View view1 = defaultItemAnimator$MoveInfo1.aBG.itemView;
                view1.setTranslationY(0.0f);
                view1.setTranslationX(0.0f);
                this.Wwwwwwww(defaultItemAnimator$MoveInfo1.aBG);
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
                recyclerView$ViewHolder1.itemView.setAlpha(1.0f);
                this.Wwwwwww(recyclerView$ViewHolder1);
                arrayList1.remove(v7);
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
}

