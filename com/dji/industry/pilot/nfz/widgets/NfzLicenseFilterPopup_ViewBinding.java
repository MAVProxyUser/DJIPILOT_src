package com.dji.industry.pilot.nfz.widgets;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class NfzLicenseFilterPopup_ViewBinding implements Unbinder {
    private NfzLicenseFilterPopup gas;

    public NfzLicenseFilterPopup_ViewBinding(NfzLicenseFilterPopup nfzLicenseFilterPopup0, View view0) {
        this.gas = nfzLicenseFilterPopup0;
        nfzLicenseFilterPopup0.mFilterSortByStartTime = (RadioButton)Utils.findRequiredViewAsType(view0, 0x7F0A0914, "field \'mFilterSortByStartTime\'", RadioButton.class);  // id:nfz_zone_filter_by_start_time
        nfzLicenseFilterPopup0.mFilterSortByEndTime = (RadioButton)Utils.findRequiredViewAsType(view0, 0x7F0A0913, "field \'mFilterSortByEndTime\'", RadioButton.class);  // id:nfz_zone_filter_by_end_time
        nfzLicenseFilterPopup0.mFilterSortByDistance = (RadioButton)Utils.findRequiredViewAsType(view0, 0x7F0A0912, "field \'mFilterSortByDistance\'", RadioButton.class);  // id:nfz_zone_filter_by_distance
        nfzLicenseFilterPopup0.mFilterOrderByAsc = (RadioButton)Utils.findRequiredViewAsType(view0, 0x7F0A0910, "field \'mFilterOrderByAsc\'", RadioButton.class);  // id:nfz_zone_filter_by_asc
        nfzLicenseFilterPopup0.mFilterOrderByDesc = (RadioButton)Utils.findRequiredViewAsType(view0, 0x7F0A0911, "field \'mFilterOrderByDesc\'", RadioButton.class);  // id:nfz_zone_filter_by_desc
        nfzLicenseFilterPopup0.mFilterSortGroup = (RadioGroup)Utils.findRequiredViewAsType(view0, 0x7F0A0906, "field \'mFilterSortGroup\'", RadioGroup.class);  // id:nfz_sort_rg
        nfzLicenseFilterPopup0.mFilterOrderGroup = (RadioGroup)Utils.findRequiredViewAsType(view0, 0x7F0A0903, "field \'mFilterOrderGroup\'", RadioGroup.class);  // id:nfz_order_rg
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

