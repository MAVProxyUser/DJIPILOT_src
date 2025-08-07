package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import java.util.List;

public class TabSelectCell extends DividerConstraintLayout {
    public interface OnTabChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell arg1, int arg2, int arg3);
    }

    TextView cpJ;
    TextView cpv;
    TabModeWidget cqq;
    private OnTabChangeListener cqr;
    TextView mTitle;

    public TabSelectCell(Context context0) {
    }

    public TabSelectCell(Context context0, AttributeSet attributeSet0) {
    }

    public TabSelectCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Xx(int v, int v1) {
        OnTabChangeListener tabSelectCell$OnTabChangeListener0 = this.cqr;
        if(tabSelectCell$OnTabChangeListener0 != null) {
            tabSelectCell$OnTabChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v, v1);
        }
    }

    public int getCurrentTab() {
        return this.cqq.getCurrentTab();
    }

    public int getTabSize() {
    }

    public static void lambda$Flo11Cm7Z7uIORkO5CyHhbtaqBw(TabSelectCell tabSelectCell0, int v, int v1) {
    }

    public void setCurrentTab(int v) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setOnTabChangeListener(OnTabChangeListener tabSelectCell$OnTabChangeListener0) {
    }
}

