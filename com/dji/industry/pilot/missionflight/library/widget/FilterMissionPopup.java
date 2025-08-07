package com.dji.industry.pilot.missionflight.library.widget;

import android.content.Context;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;

public class FilterMissionPopup extends BasePopupWindow {
    public @interface FilterType {
    }

    public interface OnFilterStateChangedListener {
        void onFilterConditionChange(int arg1, int arg2);
    }

    public @interface SortedType {
    }

    private int fzq;
    private int fzr;
    private OnFilterStateChangedListener fzs;
    RadioButton mFilterAllBtn;
    RadioGroup mFilterGroup;
    RadioGroup mSortingGroup;
    RadioButton mTimeSortedBtn;

    public FilterMissionPopup(Context context0, OnFilterStateChangedListener filterMissionPopup$OnFilterStateChangedListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioGroup radioGroup0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioGroup radioGroup0, int v) {
        switch(v) {
            case 0x7F0A08DC: {  // id:name_sorted_rb
                this.fzr = 4;
                break;
            }
            case 0x7F0A0F7C: {  // id:time_sorted_rb
                this.fzr = 3;
            }
        }
        OnFilterStateChangedListener filterMissionPopup$OnFilterStateChangedListener0 = this.fzs;
        if(filterMissionPopup$OnFilterStateChangedListener0 != null) {
            filterMissionPopup$OnFilterStateChangedListener0.onFilterConditionChange(this.fzq, this.fzr);
        }
    }

    private void bms() {
        this.bmt();
        this.mFilterGroup.setOnCheckedChangeListener(new -..Lambda.FilterMissionPopup.lnLNx-S2e1y5hTEjb5mt61bUVAg(this));
        this.mSortingGroup.setOnCheckedChangeListener(new -..Lambda.FilterMissionPopup.-3hdSU7DlsmFM0l_uAuUodf4Ka8(this));
    }

    private void bmt() {
    }

    public static void lambda$-3hdSU7DlsmFM0l_uAuUodf4Ka8(FilterMissionPopup filterMissionPopup0, RadioGroup radioGroup0, int v) {
    }

    public static void lambda$lnLNx-S2e1y5hTEjb5mt61bUVAg(FilterMissionPopup filterMissionPopup0, RadioGroup radioGroup0, int v) {
    }

    public void reset() {
    }
}

