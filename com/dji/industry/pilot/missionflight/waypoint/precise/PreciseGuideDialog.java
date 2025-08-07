package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class PreciseGuideDialog extends BaseDialog {
    public interface ActionListener {
        void jt(boolean arg1);

        void ju(boolean arg1);

        void onCancel();
    }

    ImageView animImage;
    private boolean fSc;
    private ActionListener fSd;
    CheckBox notNotifyCheckbox;
    TextView saveBtn;
    TextView startBtn;

    public PreciseGuideDialog(Context context0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
        return -1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
        this.fSc = z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionListener preciseGuideDialog$ActionListener0) {
    }

    private void btJ() {
    }

    public static void lambda$iGOBr2eVcLIMxuhBiHQRBXDKajw(PreciseGuideDialog preciseGuideDialog0, CompoundButton compoundButton0, boolean z) {
    }

    public void onBack(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(0x7F0D036E);  // layout:view_precise_guide
        ButterKnife.bind(this);
        this.notNotifyCheckbox.setOnCheckedChangeListener(new -..Lambda.PreciseGuideDialog.iGOBr2eVcLIMxuhBiHQRBXDKajw(this));
        this.btJ();
        ((AnimationDrawable)this.animImage.getDrawable()).start();
    }

    public void onSave(View view0) {
    }

    public void onSubmit(View view0) {
    }
}

