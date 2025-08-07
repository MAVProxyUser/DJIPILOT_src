package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.content.Context;
import android.os.Bundle;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class PreciseImagePreviewDialog extends BaseDialog {
    public interface ActionListener {
        void onEditPhoto();
    }

    private String bLi;
    private ActionListener fSk;
    PreciseZoomImageView imageView;

    public PreciseImagePreviewDialog(Context context0, String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
        return -1;
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionListener preciseImagePreviewDialog$ActionListener0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @OnClick({0x7F0A0AA2})  // id:precise_preview_edit_btn
    public void onEdit() {
        this.dismiss();
        ActionListener preciseImagePreviewDialog$ActionListener0 = this.fSk;
        if(preciseImagePreviewDialog$ActionListener0 != null) {
            preciseImagePreviewDialog$ActionListener0.onEditPhoto();
        }
    }

    @OnClick({0x7F0A0AA7})  // id:precise_preview_zoom_btn
    public void onZoomIn() {
        this.dismiss();
    }
}

