package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.guide;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.guide.IGuideProguard;
import com.dji.industry.pilot.playback.ThemedActivity;

public class PfdGuideActivity extends ThemedActivity implements View.OnClickListener, IGuideProguard {
    static class BubbleModel extends TextModel {
        int fpi;

        public BubbleModel(int v, float f, float f1, float f2, float f3, int v1, float f4, float f5, int v2) {
            super(v, f, f1, f2, f3, v1, f4, f5);
            this.fpi = v2;
        }

        public BubbleModel(int v, float f, float f1, float f2, float f3, int v1, int v2) {
            this(v, f, f1, f2, f3, v1, 0.0f, 0.0f, v2);
        }

        int bjq() {
        }
    }

    static class GuideModel {
        final int fpj;

        public GuideModel(int v) {
        }
    }

    static class ProgrammaticallyGuideModel extends GuideModel {
        final BubbleModel[] fpk;
        final TextModel[] fpl;

        public ProgrammaticallyGuideModel(int v, BubbleModel[] arr_pfdGuideActivity$BubbleModel, TextModel[] arr_pfdGuideActivity$TextModel) {
            super(v);
            this.fpk = arr_pfdGuideActivity$BubbleModel;
            this.fpl = arr_pfdGuideActivity$TextModel;
        }
    }

    static class TextModel {
        static final int BOTTOM;
        int HJ;
        static final int LEFT;
        static final int RIGHT;
        static final int TOP;
        float fpm;
        float fpn;
        float fpo;
        float fpp;
        int fpq;
        float fpr;
        float fpt;

        public TextModel(int v, float f, float f1, float f2, float f3, int v1) {
        }

        public TextModel(int v, float f, float f1, float f2, float f3, int v1, float f4, float f5) {
            this.HJ = v;
            this.fpm = f;
            this.fpn = f1;
            this.fpo = f2;
            this.fpp = f3;
            this.fpq = v1;
            this.fpr = f4;
            this.fpt = f5;
        }
    }

    static class XmlGuideModel extends GuideModel {
        final int fpu;

        public XmlGuideModel(int v, int v1) {
        }
    }

    private static final String KEY;
    private static final float fpd;
    private static final String fpe;
    private static final String fpf;
    private static final GuideModel[] fpg;
    ConstraintLayout mContainer;
    private int mCurrentIndex;
    private Dialog mDialog;
    TextView mTvNext;
    TextView mTvPre;
    TextView mTvSkip;

    static {
    }

    private void Illlllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void Lll(Context context0) {
        if(SharedPreferencesUtil.getBoolean("pfd_user_guide", true, true)) {
            SharedPreferencesUtil.putBoolean("pfd_user_guide", false, true);
            PfdGuideActivity.route(context0, null);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, int v1) {
    }

    private TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextModel pfdGuideActivity$TextModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BubbleModel pfdGuideActivity$BubbleModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GuideModel pfdGuideActivity$GuideModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BubbleModel[] arr_pfdGuideActivity$BubbleModel) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextModel[] arr_pfdGuideActivity$TextModel) {
        if(arr_pfdGuideActivity$TextModel != null && arr_pfdGuideActivity$TextModel.length > 0) {
            for(int v = 0; v < arr_pfdGuideActivity$TextModel.length; ++v) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_pfdGuideActivity$TextModel[v]);
            }
        }
    }

    private void ame() {
    }

    private void bjp() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D0067;  // layout:activity_pfd_guide
    }

    public static void lambda$dStSZuGLWNfgzyopmVUGZt5mJnI(PfdGuideActivity pfdGuideActivity0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A0A13: {  // id:pfd_guide_next
                ++this.mCurrentIndex;
                if(this.mCurrentIndex >= PfdGuideActivity.fpg.length) {
                    this.finish();
                    ToastBox.showToast("Beginner tutorial complete，Go to Home > Help Documentation for Beginner Tutorial");
                    return;
                }
                this.ame();
                return;
            }
            case 0x7F0A0A14: {  // id:pfd_guide_pre
                int v = this.mCurrentIndex;
                if(v > 0) {
                    this.mCurrentIndex = v - 1;
                    this.ame();
                    return;
                }
                return;
            }
            case 0x7F0A0A15: {  // id:pfd_guide_skip
                this.bjp();
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.guide.PfdGuideActivity.1 implements ViewTreeObserver.OnGlobalLayoutListener {
            final PfdGuideActivity fph;

            com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.guide.PfdGuideActivity.1(PfdGuideActivity pfdGuideActivity0) {
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    private void rf(int v) {
    }

    private void rg(int v) {
    }

    public static void route(Context context0, String s) {
    }
}

