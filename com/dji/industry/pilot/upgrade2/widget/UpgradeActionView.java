package com.dji.industry.pilot.upgrade2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;

public class UpgradeActionView extends ConstraintLayout {
    private static final int gxu;
    TextView mCancelDownloadBtn;
    ProgressBar mProgressBar;
    Button mStartUpgradeBtn;
    TextView mUpgradePercentView;
    Group mUpgradeProgressGroup;
    TextView mUpgradeProgressStateView;

    public UpgradeActionView(Context context0) {
    }

    public UpgradeActionView(Context context0, AttributeSet attributeSet0) {
    }

    public UpgradeActionView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel upgradeViewModel0) {
    }

    public void setCancelDownloadButtonOnClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setUpgradeButtonEnable(boolean z) {
        this.mStartUpgradeBtn.setEnabled(z);
    }

    public void setUpgradeButtonOnClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setUpgradeButtonText(int v) {
    }

    class com.dji.industry.pilot.upgrade2.widget.UpgradeActionView.1 {
        static final int[] gxJ;

        static {
        }
    }

}

