package com.dji.industry.pilot.missionflight.waypoint.goaround;

import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.guide.IGuideProguard;

public class GoAroundGuideDialog extends BaseDialog implements IGuideProguard {
    public interface ActionListener {
        void bsJ();

        void onCancel();
    }

    ImageView backBtn;
    private boolean fRs;
    private ActionListener fRt;
    LottieAnimationView lottieAnimationView;
    TextView startBtn;

    public GoAroundGuideDialog(Context context0) {
    }

    public GoAroundGuideDialog(Context context0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionListener goAroundGuideDialog$ActionListener0) {
        this.fRt = goAroundGuideDialog$ActionListener0;
    }

    public void onBack() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    public void onStartEdit() {
    }

    public static void route(Context context0, String s) {
        GoAroundGuideDialog goAroundGuideDialog0 = new GoAroundGuideDialog(context0);
        goAroundGuideDialog0.fRs = "faq".equals(s);
        goAroundGuideDialog0.show();
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }
}

