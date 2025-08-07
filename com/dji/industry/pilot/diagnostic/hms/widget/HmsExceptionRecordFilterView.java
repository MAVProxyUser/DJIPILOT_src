package com.dji.industry.pilot.diagnostic.hms.widget;

import android.app.DatePickerDialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TextView;
import com.dji.industry.pandora.utils.DateUtil;
import java.util.Calendar;
import java.util.Date;

public class HmsExceptionRecordFilterView extends HmsRealTimeExceptionFilterView {
    private DatePickerDialog deZ;
    TextView mTvFilterAllDate;
    TextView mTvFilterSpecifyDate;

    public HmsExceptionRecordFilterView(Context context0) {
    }

    public HmsExceptionRecordFilterView(Context context0, AttributeSet attributeSet0) {
    }

    public HmsExceptionRecordFilterView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Calendar calendar0, DatePicker datePicker0, int v, int v1, int v2) {
    }

    private void amh() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView
    protected int getLayoutId() {
    }

    public static void lambda$xcHW2xvEOd0mDLrzylt-TKuaTWw(HmsExceptionRecordFilterView hmsExceptionRecordFilterView0, Calendar calendar0, DatePicker datePicker0, int v, int v1, int v2) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTvFilterSpecifyDate.setText(DateUtil.formatDate(new Date()));
        this.mTvFilterAllDate.setSelected(true);
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.HmsRealTimeExceptionFilterView
    protected void onDetachedFromWindow() {
    }
}

