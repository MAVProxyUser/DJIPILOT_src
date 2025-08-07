package dji.publics.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import dji.frame.widget.R.dimen;

public class FpvPopWarnView extends RelativeLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class POPTIME extends Enum {
        public static final enum POPTIME LENGTH_LONG;
        public static final enum POPTIME LENGTH_SHORT;
        private static final POPTIME[] lBw;

        static {
        }

        private POPTIME(String s, int v) {
        }

        public static POPTIME valueOf(String s) {
            return (POPTIME)Enum.valueOf(POPTIME.class, s);
        }

        public static POPTIME[] values() {
        }
    }

    boolean jWB;
    ImageView lBk;
    TextView lBl;
    LinearLayout lBm;
    ObjectAnimator lBn;
    ObjectAnimator lBo;
    AnimatorSet lBp;
    AnimatorSet lBq;
    int lBr;
    int lBs;
    int lBt;
    private static FpvPopWarnView lBu;

    static {
    }

    private FpvPopWarnView(Context context0) {
        super(context0);
        this.jWB = false;
        this.lBr = 1000;
        this.lBs = 150;
        this.lBt = 2000;
        this.init();
    }

    protected void Kkkkkkkkkkkkkkkkkkk(int v, String s) {
        if(this.jWB) {
            this.lBq.cancel();
        }
        this.lBk.setImageResource(v);
        this.lBl.setText(s);
        if(v == 0) {
            this.lBk.setVisibility(8);
            this.lBm.setMinimumWidth(this.getResources().getDimensionPixelOffset(dimen.dp_50_in_sw320dp));
        }
        else {
            this.lBk.setVisibility(0);
            this.lBm.setMinimumWidth(this.getResources().getDimensionPixelOffset(dimen.dp_170_in_sw320dp));
        }
        this.lBq.start();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, POPTIME fpvPopWarnView$POPTIME0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, POPTIME fpvPopWarnView$POPTIME0) {
    }

    private void dMD() {

        class dji.publics.widget.FpvPopWarnView.1 extends AnimatorListenerAdapter {
            final FpvPopWarnView lBv;

            dji.publics.widget.FpvPopWarnView.1(FpvPopWarnView fpvPopWarnView0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }


        class dji.publics.widget.FpvPopWarnView.2 extends AnimatorListenerAdapter {
            final FpvPopWarnView lBv;

            dji.publics.widget.FpvPopWarnView.2(FpvPopWarnView fpvPopWarnView0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                super.onAnimationEnd(animator0);
                this.lBv.jWB = false;
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    public static void dME() {
    }

    protected void de(int v, int v1) {
        this.Kkkkkkkkkkkkkkkkkkk(v, this.getContext().getString(v1));
    }

    public static FpvPopWarnView getInstance(Context context0) {
    }

    private void init() {
    }

    public boolean isPlaying() {
    }
}

