package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.mikepenz.iconics.view.IconicsImageView;

public class SwitcherTextCell extends DividerConstraintLayout {
    public interface OnCheckedChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherTextCell arg1, boolean arg2);
    }

    protected TextView cpJ;
    protected TextView cpv;
    protected ToggleButton cqh;
    protected IconicsImageView cqj;
    private OnCheckedChangedListener cqk;
    protected TextView mTitle;

    public SwitcherTextCell(Context context0) {
    }

    public SwitcherTextCell(Context context0, AttributeSet attributeSet0) {
    }

    public SwitcherTextCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
        OnCheckedChangedListener switcherTextCell$OnCheckedChangedListener0 = this.cqk;
        if(switcherTextCell$OnCheckedChangedListener0 != null) {
            switcherTextCell$OnCheckedChangedListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, z);
        }
    }

    public void az(boolean z) {
    }

    public void dm(String s) {
    }

    public void dn(String s) {
    }

    public boolean isChecked() {
    }

    public static void lambda$cbwaCzHZqBsjpFjWQ32tghOr3rE(SwitcherTextCell switcherTextCell0, CompoundButton compoundButton0, boolean z) {
    }

    public void setArrowVisibility(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setOnCheckedChangedListener(OnCheckedChangedListener switcherTextCell$OnCheckedChangedListener0) {
    }

    public void setToggleEnabled(boolean z) {
    }
}

