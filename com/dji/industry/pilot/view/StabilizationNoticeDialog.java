package com.dji.industry.pilot.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class StabilizationNoticeDialog extends BaseDialog {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Size extends Enum {
        public static final enum Size Big;
        public static final enum Size Small;
        private static final Size[] gJs;

        static {
            Size.Small = new Size("Small", 0);
            Size.Big = new Size("Big", 1);
            Size.gJs = new Size[]{Size.Small, Size.Big};
        }

        private Size(String s, int v) {
        }

        public static Size valueOf(String s) {
        }

        public static Size[] values() {
        }
    }

    public interface StabilizationNoticeDialogStateListener {
        void onClick(boolean arg1);
    }

    protected View dtP;
    private StabilizationNoticeDialogStateListener gJq;
    private Size gJr;
    CheckBox mCheckBox;

    public StabilizationNoticeDialog(Context context0) {
    }

    public StabilizationNoticeDialog(Context context0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QE() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StabilizationNoticeDialogStateListener stabilizationNoticeDialog$StabilizationNoticeDialogStateListener0) {
    }

    private void initialize(Context context0) {
    }

    @OnClick({0x7F0A0E77})  // id:stabilization_right_btn
    public void onClick(View view0) {
        StabilizationNoticeDialogStateListener stabilizationNoticeDialog$StabilizationNoticeDialogStateListener0 = this.gJq;
        if(stabilizationNoticeDialog$StabilizationNoticeDialogStateListener0 != null) {
            stabilizationNoticeDialog$StabilizationNoticeDialogStateListener0.onClick(this.mCheckBox.isChecked());
        }
        this.dismiss();
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }
}

