package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;

public class WaypointEditBtnHintDialog extends BaseDialog {
    public interface EditListener {
        void onEdit(EditType arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EditType extends Enum {
        public static final enum EditType CANCEL;
        public static final enum EditType FLY;
        public static final enum EditType MAP;
        public static final enum EditType PRECISE;
        private static final EditType[] fZf;

        static {
        }

        private EditType(String s, int v) {
            super(s, v);
        }

        public static EditType valueOf(String s) {
            return (EditType)Enum.valueOf(EditType.class, s);
        }

        public static EditType[] values() {
            return (EditType[])EditType.fZf.clone();
        }
    }

    private ViewGroup fZd;
    private EditListener fZe;
    View flyEditHint;
    View mapEditHint;
    View preciseEditHint;
    ImageView waypointEditCancelBtn;
    ImageView waypointEditFlyBtn;
    ImageView waypointEditMapBtn;
    ImageView waypointEditPreciseBtn;

    public WaypointEditBtnHintDialog(Context context0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
        return -1;
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditListener waypointEditBtnHintDialog$EditListener0) {
    }

    private void ad(View view0) {
        this.dismiss();
        EditListener waypointEditBtnHintDialog$EditListener0 = this.fZe;
        if(waypointEditBtnHintDialog$EditListener0 != null) {
            waypointEditBtnHintDialog$EditListener0.onEdit(EditType.CANCEL);
        }
    }

    private void bwJ() {
    }

    private void bwK() {
    }

    private void bwL() {
    }

    private boolean bwM() {
        return SharedPreferencesUtil.getBoolean("mission_waypoint_edit_btn_guide", false, false) ^ 1;
    }

    private void bwN() {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$xexA4y9s9UnpkW9njCqU5VH-Omg(WaypointEditBtnHintDialog waypointEditBtnHintDialog0, View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    public void onEditClick(View view0) {
    }
}

