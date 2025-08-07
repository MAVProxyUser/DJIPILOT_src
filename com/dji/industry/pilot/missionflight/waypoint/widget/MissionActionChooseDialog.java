package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.data.model.DroneCameraModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionCamera;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionConfig;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionSettingModel;
import java.util.List;

public class MissionActionChooseDialog extends BaseDialog {
    public interface ChooseListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionConfig arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionConfig arg1, ActionCamera arg2);
    }

    MissionActionBlockView cameraActionList;
    MissionActionBlockView cameraList;
    ImageView closeBtn;
    MissionActionBlockView droneActionList;
    private View dtP;
    private static final int fVT;
    private List fVU;
    private List fVV;
    private ActionCamera fVW;
    private ChooseListener fVX;

    public MissionActionChooseDialog(Context context0) {
        this(context0, 0x7F12028C);  // style:mission_choose_camera_dialog
        this.initialize(context0);
    }

    public MissionActionChooseDialog(Context context0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void Qz() {
    }

    private BlockData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneCameraModel droneCameraModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionSettingModel actionSettingModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChooseListener missionActionChooseDialog$ChooseListener0) {
    }

    private List acA() {
    }

    private void ad(View view0) {
    }

    private List bh(List list0) {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$4mOnLZJlAAZBKyLpA40qmg_Wf-Q(MissionActionChooseDialog missionActionChooseDialog0, int v) {
    }

    public static void lambda$H0pSNeTg38UYQfShT3mbyzHJ83w(MissionActionChooseDialog missionActionChooseDialog0, View view0) {
        missionActionChooseDialog0.ad(view0);
    }

    public static void lambda$Oxv0oJVLP0YhMHWGuNbhmBU7ANE(MissionActionChooseDialog missionActionChooseDialog0, int v) {
    }

    public static void lambda$rXDNSmZh19MDwqw1Lug8Rx5DqnI(MissionActionChooseDialog missionActionChooseDialog0, int v) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    private void ui(int v) {
        if(this.fVU.size() == 0) {
            return;
        }
        this.fVW = (ActionCamera)this.fVU.get(v);
        this.cameraActionList.setData(this.bh(this.fVW.buV()));
        this.cameraActionList.setSelect(-1);
    }

    private void uj(int v) {
    }

    private void uk(int v) {
    }
}

