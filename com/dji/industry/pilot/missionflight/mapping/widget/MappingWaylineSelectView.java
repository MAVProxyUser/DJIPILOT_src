package com.dji.industry.pilot.missionflight.mapping.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MappingWaylineSelectView extends ConstraintLayout {
    public interface WaylineSelectListener {
        void onWaylineSelected(int arg1);
    }

    private WaylineSelectListener fGC;
    private int fGs;
    RadioButton mFifthRadioButton;
    RadioButton mFirstRadioButton;
    RadioButton mForthRadioButton;
    RadioButton mSecondRadioButton;
    RadioButton mThirdRadioButton;
    RadioGroup mWaylineGroupRg;

    public MappingWaylineSelectView(Context context0) {
    }

    public MappingWaylineSelectView(Context context0, AttributeSet attributeSet0) {
    }

    public MappingWaylineSelectView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioGroup radioGroup0, int v) {
    }

    private void bms() {
    }

    public static void lambda$69-VF0LMDCYSuTr5_ilRIEX5o54(MappingWaylineSelectView mappingWaylineSelectView0, RadioGroup radioGroup0, int v) {
    }

    public void setWaylineSelectListener(WaylineSelectListener mappingWaylineSelectView$WaylineSelectListener0) {
        this.fGC = mappingWaylineSelectView$WaylineSelectListener0;
    }

    public void th(int v) {
        RadioButton radioButton0;
        switch(v) {
            case 0: {
                radioButton0 = this.mFirstRadioButton;
                break;
            }
            case 1: {
                radioButton0 = this.mSecondRadioButton;
                break;
            }
            case 2: {
                radioButton0 = this.mThirdRadioButton;
                break;
            }
            case 3: {
                radioButton0 = this.mForthRadioButton;
                break;
            }
            case 4: {
                radioButton0 = this.mFifthRadioButton;
                break;
            }
            default: {
                radioButton0 = null;
            }
        }
        if(radioButton0 != null) {
            this.mWaylineGroupRg.check(radioButton0.getId());
        }
    }
}

