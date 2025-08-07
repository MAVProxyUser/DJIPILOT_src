package com.dji.industry.pilot.homepage.setting.clearcache;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class ClearCachePercentWidget extends LinearLayout {
    private static final long GB;
    private long cTa;
    private static final long eLA;
    private ColorPercentView eLy;
    private TextView eLz;

    public ClearCachePercentWidget(Context context0) {
        this(context0, null);
    }

    public ClearCachePercentWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ClearCachePercentWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.cTa = -1L;
        this.OO000000000(context0);
    }

    private String Kkkkkkkkkkk(long v) {
    }

    private void OO000000000(Context context0) {
    }

    public void Ssssssssss(List list0) {
        ArrayList arrayList0 = new ArrayList();
        long v = 0L;
        for(Object object0: list0) {
            ColorPercentModel colorPercentView$ColorPercentModel0 = new ColorPercentModel();
            colorPercentView$ColorPercentModel0.color = ((ClearCacheTypeMode)object0).aUr().aUp();
            long v1 = ((ClearCacheTypeMode)object0).aUq();
            v += v1;
            colorPercentView$ColorPercentModel0.percent = this.cTa >= 0L ? ((int)(v1 / this.cTa)) : 1;
            arrayList0.add(colorPercentView$ColorPercentModel0);
        }
        this.eLy.Ssssssssss(arrayList0);
        this.eLz.setText(this.Kkkkkkkkkkk(v));
    }

    private long getTotalExternalMemorySize() {
    }
}

