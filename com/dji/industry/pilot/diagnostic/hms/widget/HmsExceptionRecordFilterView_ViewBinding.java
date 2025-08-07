package com.dji.industry.pilot.diagnostic.hms.widget;

import android.view.View;
import android.widget.TextView;
import butterknife.internal.Utils;

public class HmsExceptionRecordFilterView_ViewBinding extends HmsRealTimeExceptionFilterView_ViewBinding {
    private HmsExceptionRecordFilterView dfa;

    public HmsExceptionRecordFilterView_ViewBinding(HmsExceptionRecordFilterView hmsExceptionRecordFilterView0) {
    }

    public HmsExceptionRecordFilterView_ViewBinding(HmsExceptionRecordFilterView hmsExceptionRecordFilterView0, View view0) {
        super(hmsExceptionRecordFilterView0, view0);
        this.dfa = hmsExceptionRecordFilterView0;
        hmsExceptionRecordFilterView0.mTvFilterAllDate = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0FF1, "field \'mTvFilterAllDate\'", TextView.class);  // id:tv_hms_exception_record_filter_all_date
        hmsExceptionRecordFilterView0.mTvFilterSpecifyDate = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0FF9, "field \'mTvFilterSpecifyDate\'", TextView.class);  // id:tv_hms_exception_record_filter_specify_date
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView_ViewBinding
    public void unbind() {
    }
}

