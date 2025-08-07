package com.dji.industry.pilot.missionflight.mapping.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.ButterKnife;
import com.dji.industry.pandora.utils.AndUtil;

public class MappingExecuteWaylineSelectView extends ConstraintLayout {
    public interface SelectListener {
        void onSelectFinished(int arg1);
    }

    private int fIF;
    private SelectListener fIG;
    View mBottomPreview;
    View mCenterPreview;
    Button mExecuteBtn;
    View mLeftPreview;
    View mRightPreview;
    View mTopPreview;

    public MappingExecuteWaylineSelectView(Context context0) {
    }

    public MappingExecuteWaylineSelectView(Context context0, AttributeSet attributeSet0) {
    }

    public MappingExecuteWaylineSelectView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.fIF = 0x1F;
        MappingExecuteWaylineSelectView.inflate(context0, 0x7F0D01B8, this);  // layout:mapping_exe_wayline_preview
        ButterKnife.bind(this);
        this.bqT();
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    private void bqT() {
        boolean z = true;
        this.mExecuteBtn.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1111BA, new Object[]{Integer.bitCount(this.fIF)}));  // string:mapping_exe_btn_notice "Execute %d Flight Route(s)"
        Button button0 = this.mExecuteBtn;
        if(this.fIF == 0) {
            z = false;
        }
        button0.setEnabled(z);
    }

    void onCheckChanged(CompoundButton compoundButton0, boolean z) {
    }

    void onExecuteBtnClick() {
    }

    public void setExecuteListener(SelectListener mappingExecuteWaylineSelectView$SelectListener0) {
    }
}

