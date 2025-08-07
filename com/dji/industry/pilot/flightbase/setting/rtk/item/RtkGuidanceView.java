package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

public class RtkGuidanceView extends ConstraintLayout {
    @interface GuidanceMode {
        public static final int STEP_FIRST;
        public static final int STEP_RESET;
        public static final int STEP_SECOND;
        public static final int STEP_THIRD;

    }

    private static final String TAG;
    private PopupWindow cns;
    private int euL;
    private String[] euM;
    private String[] euN;
    private int[] euO;
    private String[] euP;
    private boolean euQ;
    private Runnable euR;
    TextView mContentTv;
    TextView mImageDescTv;
    View mImageView;
    LottieAnimationView mLottieAnimationView;
    TextView mLottieTip;
    View mNavigationLayout;
    Button mNextBtn;
    Button mPreviousBtn;
    Button mReplayBtn;
    View mReplayView;
    View mStepEndDivider;
    ImageView mStepFirstIv;
    TextView mStepFirstTv;
    ImageView mStepSecondIv;
    TextView mStepSecondTv;
    View mStepStartDivider;
    TextView mStepThirdTv;
    TextView mTitleTv;

    static {
    }

    public RtkGuidanceView(Context context0) {
    }

    public RtkGuidanceView(Context context0, AttributeSet attributeSet0) {
    }

    public RtkGuidanceView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Kkkkkkkkk(View view0, int v) {
    }

    private void Kkkkkkkkkkkkkkkk(int v, int v1, int v2) {
    }

    private void Ooo(Context context0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Context context0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, boolean z) {
    }

    private void aNe() {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkGuidanceView.1 implements Animator.AnimatorListener {
            final RtkGuidanceView euS;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkGuidanceView.1(RtkGuidanceView rtkGuidanceView0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
                this.euS.mReplayView.setVisibility(8);
                this.euS.mReplayBtn.setVisibility(8);
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    private void aNf() {
    }

    private void aNg() {
    }

    public void at(View view0) {
    }

    private void atd() {
    }

    private void f(int v, int v1) {
    }

    private void init(Context context0) {
    }

    public static void lambda$JTgZ0bMW445B4mu-yBJ_RuT1ecc(RtkGuidanceView rtkGuidanceView0, int v, int v1) {
    }

    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void updateView() {
    }
}

