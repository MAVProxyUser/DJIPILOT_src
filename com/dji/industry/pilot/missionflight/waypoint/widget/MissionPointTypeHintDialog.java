package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import java.util.ArrayList;
import java.util.List;

public class MissionPointTypeHintDialog extends BaseDialog {
    class DataModel {
        int desc;
        final MissionPointTypeHintDialog fXI;
        int image;
        int title;

        public DataModel(MissionPointTypeHintDialog missionPointTypeHintDialog0, int v, int v1, int v2) {
        }
    }

    class GridAdapter extends BaseAdapter {
        final MissionPointTypeHintDialog fXI;
        List mData;

        private GridAdapter(MissionPointTypeHintDialog missionPointTypeHintDialog0) {
        }

        GridAdapter(MissionPointTypeHintDialog missionPointTypeHintDialog0, com.dji.industry.pilot.missionflight.waypoint.widget.MissionPointTypeHintDialog.1 missionPointTypeHintDialog$10) {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
            return this.mData.size();
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
            return (long)v;
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }

        public void setData(List list0) {
        }
    }

    View closeBtn;
    private View dtP;
    GridView gridView;

    public MissionPointTypeHintDialog(Context context0) {
    }

    public MissionPointTypeHintDialog(Context context0, int v) {
        super(context0, v);
        this.initialize(context0);
    }

    private void E(View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    public void initView() {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(new DataModel(this, 0x7F112131, 0x7F112132, 0x7F080131));  // string:waypoint_point_type_curve_no_stop "Curved route. Aircraft continues"
        arrayList0.add(new DataModel(this, 0x7F112133, 0x7F112134, 0x7F080132));  // string:waypoint_point_type_curve_stop "Curved route. Aircraft stops"
        arrayList0.add(new DataModel(this, 0x7F112135, 0x7F112136, 0x7F080133));  // string:waypoint_point_type_line_stop "Straight route. Aircraft stops"
        arrayList0.add(new DataModel(this, 0x7F112137, 0x7F112138, 0x7F080134));  // string:waypoint_point_type_turn "Coordinated turn. Skips waypoint"
        GridAdapter missionPointTypeHintDialog$GridAdapter0 = new GridAdapter(this, null);
        missionPointTypeHintDialog$GridAdapter0.setData(arrayList0);
        this.gridView.setAdapter(missionPointTypeHintDialog$GridAdapter0);
        this.closeBtn.setOnClickListener(new -..Lambda.MissionPointTypeHintDialog.cLHauQsyjRFLzN6c2pjJuPQHTq8(this));
    }

    private void initialize(Context context0) {
    }

    public static void lambda$cLHauQsyjRFLzN6c2pjJuPQHTq8(MissionPointTypeHintDialog missionPointTypeHintDialog0, View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.widget.MissionPointTypeHintDialog.1 {
    }

}

