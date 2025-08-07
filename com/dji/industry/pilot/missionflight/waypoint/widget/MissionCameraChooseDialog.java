package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.view.CommonAlertDialog.Size;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

public class MissionCameraChooseDialog extends BaseDialog {
    class DataAdapter extends BaseAdapter {
        private int fWq;
        final MissionCameraChooseDialog fWr;
        private List mData;

        private DataAdapter(MissionCameraChooseDialog missionCameraChooseDialog0) {
        }

        DataAdapter(MissionCameraChooseDialog missionCameraChooseDialog0, com.dji.industry.pilot.missionflight.waypoint.widget.MissionCameraChooseDialog.1 missionCameraChooseDialog$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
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

        public void ul(int v) {
        }
    }

    ListView cameraList;
    ImageView closeBtn;
    private View dtP;
    private Size fWn;
    private DataAdapter fWo;
    private PublishSubject fWp;

    public MissionCameraChooseDialog(Context context0) {
    }

    public MissionCameraChooseDialog(Context context0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, View view0, int v, long v1) {
    }

    private void ad(View view0) {
    }

    public Observable bvX() {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$SK5185A8zzussrrHPmOkEYWnC7Y(MissionCameraChooseDialog missionCameraChooseDialog0, AdapterView adapterView0, View view0, int v, long v1) {
        missionCameraChooseDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(adapterView0, view0, v, v1);
    }

    public static void lambda$UClR6y6VyWrbew0oWOKd0aBN5Ig(MissionCameraChooseDialog missionCameraChooseDialog0, View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.widget.MissionCameraChooseDialog.1 {
    }

}

