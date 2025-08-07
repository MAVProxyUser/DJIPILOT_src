package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import java.util.List;

public class PreciseMapPreviewDialog extends BaseDialog {
    private SelectItemListener fSv;
    private PreciseMapPreview fSy;

    public PreciseMapPreviewDialog(Context context0, SelectItemListener preciseMapPreview$SelectItemListener0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    private void aa(View view0) {
    }

    private void init() {
    }

    public static void lambda$w6XcNKK8mwwO7ttg44k24WHOlec(PreciseMapPreviewDialog preciseMapPreviewDialog0, View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(this.fSy);
        Window window0 = this.getWindow();
        window0.addFlags(0x20);
        WindowManager.LayoutParams windowManager$LayoutParams0 = window0.getAttributes();
        windowManager$LayoutParams0.gravity = 0x800005;
        window0.setAttributes(windowManager$LayoutParams0);
        this.setCanceledOnTouchOutside(false);
    }
}

