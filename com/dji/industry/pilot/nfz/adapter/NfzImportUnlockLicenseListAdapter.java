package com.dji.industry.pilot.nfz.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pilot.nfz.NfzUtils;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import java.text.SimpleDateFormat;
import java.util.List;

public class NfzImportUnlockLicenseListAdapter extends BaseQuickAdapter {
    private SimpleDateFormat dRh;
    private Context mContext;

    public NfzImportUnlockLicenseListAdapter(Context context0, int v) {
    }

    private String Ll(String s, String s1) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        baseViewHolder0.setText(0x7F0A090A, NfzUtils.cg(object0));  // id:nfz_unlock_license_from_me_distance
        if((object0 instanceof FlyZoneInformation)) {
            baseViewHolder0.setText(0x7F0A090B, ((FlyZoneInformation)object0).getName());  // id:nfz_unlock_license_name
            baseViewHolder0.setText(0x7F0A0909, this.Ll(((FlyZoneInformation)object0).getUnlockStartTime(), ((FlyZoneInformation)object0).getUnlockEndTime()));  // id:nfz_unlock_license_date_range
            baseViewHolder0.setText(0x7F0A090C, "Authorization Unlock");  // id:nfz_unlock_license_type
            return;
        }
        if((object0 instanceof CustomUnlockZone)) {
            baseViewHolder0.setText(0x7F0A090B, ((CustomUnlockZone)object0).getName());  // id:nfz_unlock_license_name
            baseViewHolder0.setText(0x7F0A0909, this.Ll(((CustomUnlockZone)object0).getStartTime(), ((CustomUnlockZone)object0).getEndTime()));  // id:nfz_unlock_license_date_range
            baseViewHolder0.setText(0x7F0A090C, "Custom Unlock");  // id:nfz_unlock_license_type
        }
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void setNewData(List list0) {
        super.setNewData(list0);
    }
}

