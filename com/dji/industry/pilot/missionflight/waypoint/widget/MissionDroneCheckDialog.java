package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.manualflight.livevideo.widgets.MultiGimbalView;
import dji.common.camera.SettingsDefinitions.CameraType;
import java.util.List;

public class MissionDroneCheckDialog extends BaseDialog {
    public interface CheckListener {
        void onCancel();

        void onConfirm();
    }

    class DataAdapter extends BaseAdapter {
        final MissionDroneCheckDialog fWJ;
        List mData;

        private DataAdapter(MissionDroneCheckDialog missionDroneCheckDialog0) {
        }

        DataAdapter(MissionDroneCheckDialog missionDroneCheckDialog0, com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog.1 missionDroneCheckDialog$10) {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }

        public void setData(List list0) {
        }
    }

    public static class ItemModel {
        private int cameraIndex;
        private CameraType fWK;
        private CameraType fWL;
        private int fWM;
        private int fWN;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
        }

        public boolean bwa() {
        }

        public CameraType bwb() {
        }

        public CameraType bwc() {
        }

        public int bwd() {
        }

        public int bwe() {
        }

        public int getCameraIndex() {
        }

        public void setCameraIndex(int v) {
        }

        public void uq(int v) {
        }

        public void ur(int v) {
        }
    }

    public static class Model {
        List fWO;
        List fWP;

        public void bi(List list0) {
        }

        public void bj(List list0) {
        }

        public List bwf() {
        }

        public List bwg() {
        }
    }

    MultiGimbalView camera1;
    MultiGimbalView camera2;
    MultiGimbalView camera3;
    View continueBtn;
    ListView droneCameraCheckInfo;
    private View dtP;
    private DataAdapter fWH;
    private CheckListener fWI;
    TextView missionCheckCancel;

    public MissionDroneCheckDialog(Context context0) {
        super(context0, 0x7F12028D);  // style:mission_drone_check_dialog
        this.initialize(context0);
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiGimbalView multiGimbalView0, CameraType settingsDefinitions$CameraType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model missionDroneCheckDialog$Model0, CheckListener missionDroneCheckDialog$CheckListener0) {
    }

    private void bl(View view0) {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$XeBCudL3_Ds976_RUBWFvUfdWHQ(MissionDroneCheckDialog missionDroneCheckDialog0, View view0) {
    }

    public static void lambda$fUWnqn04sgxtf97cJmu_8orJh4Q(MissionDroneCheckDialog missionDroneCheckDialog0, View view0) {
        missionDroneCheckDialog0.bl(view0);
    }

    private void onCancel(View view0) {
        this.dismiss();
        CheckListener missionDroneCheckDialog$CheckListener0 = this.fWI;
        if(missionDroneCheckDialog$CheckListener0 != null) {
            missionDroneCheckDialog$CheckListener0.onCancel();
        }
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(this.dtP);
        this.setCanceledOnTouchOutside(false);
    }

    class com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog.1 {
    }

}

