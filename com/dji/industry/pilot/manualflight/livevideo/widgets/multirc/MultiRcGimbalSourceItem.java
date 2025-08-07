package com.dji.industry.pilot.manualflight.livevideo.widgets.multirc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.utils.GimbalSourceItemState;

public class MultiRcGimbalSourceItem extends FrameLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    private CompoundButton.OnCheckedChangeListener flC;
    CheckBox mSourceCheckBox;
    TextView mSourceTitleIv;
    TextView mSourceUsedIv;

    public MultiRcGimbalSourceItem(Context context0) {
    }

    public MultiRcGimbalSourceItem(Context context0, AttributeSet attributeSet0) {
    }

    public MultiRcGimbalSourceItem(Context context0, AttributeSet attributeSet0, int v) {
    }

    private int O(CameraIndex cameraIndex0) {
    }

    public static String P(CameraIndex cameraIndex0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalSourceItemState gimbalSourceItemState0) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalSourceItemState gimbalSourceItemState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s, GimbalSourceItemState gimbalSourceItemState0) {
    }

    private void biX() {
    }

    public boolean isChecked() {
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public void setCanChecked(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceItem.1 {
        static final int[] dfs;

        static {
        }
    }

}

