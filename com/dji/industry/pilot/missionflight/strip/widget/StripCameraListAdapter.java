package com.dji.industry.pilot.missionflight.strip.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import java.util.List;

public class StripCameraListAdapter extends BaseQuickAdapter {
    public interface ClickItemListener {
        void onClickItem(int arg1);
    }

    private final ClickItemListener fLm;
    private int mPosition;

    public StripCameraListAdapter(List list0, ClickItemListener stripCameraListAdapter$ClickItemListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, View view0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, MappingCameraModel mappingCameraModel0) {
        baseViewHolder0.setText(0x7F0A0EB2, mappingCameraModel0.getName());  // id:strip_camera_name
        if(baseViewHolder0.getLayoutPosition() == this.mPosition) {
            baseViewHolder0.setTextColor(0x7F0A0EB2, AndUtil.jb(0x7F06007D));  // id:strip_camera_name
        }
        else {
            baseViewHolder0.setTextColor(0x7F0A0EB2, AndUtil.jb(0x7F060389));  // id:strip_camera_name
        }
        baseViewHolder0.getView(0x7F0A0EBA).setOnClickListener(new -..Lambda.StripCameraListAdapter.IdRyAlfeBAsZBl1o5IUVt_YVKZA(this, baseViewHolder0));  // id:strip_edit_camera_name_btn
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
    }

    public static void lambda$IdRyAlfeBAsZBl1o5IUVt_YVKZA(StripCameraListAdapter stripCameraListAdapter0, BaseViewHolder baseViewHolder0, View view0) {
    }

    public void setSelectedIndex(int v) {
    }
}

