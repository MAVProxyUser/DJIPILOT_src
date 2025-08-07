package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.dji.industry.pandora.R.styleable;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class RtkTextCell extends TextCell implements KeyView {
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey duy;
    private DJIKey dwd;
    private DJIKey dwe;
    private DJIKey dwf;
    private DJIKey dwg;
    private DJIKey dxT;
    private ReferenceStationSource ewf;
    private boolean ewg;

    public RtkTextCell(Context context0) {
        this(context0, null, 0);
    }

    public RtkTextCell(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public RtkTextCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RtkTextCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void ED() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.TextCell, v, 0);
        if(typedArray0.hasValue(7)) {
            this.cqA.setTextColor(typedArray0.getColor(7, this.getResources().getColor(0x7F0600D8)));  // color:dic_color_c24_white_Transparent6
        }
    }

    private void asD() {
    }

    private void initParams() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setSubTitleColor(int v) {
    }

    public void setTitleColor(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

