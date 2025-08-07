package com.dji.industry.pilot.flightbase.setting.hd.items.sdr;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;

public class SdrChannelSelectCell extends SpinnerCell implements OnItemSelectedListener, KeyView {
    private KeyPresenter drg;
    private DJIKey eaG;
    private static final int eaO;
    private static final int eaP;
    private static final int eaQ;

    public SdrChannelSelectCell(Context context0) {
    }

    public SdrChannelSelectCell(Context context0, AttributeSet attributeSet0) {
    }

    public SdrChannelSelectCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void init() {
    }

    private int oK(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {

        class com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrChannelSelectCell.1 implements DJIDataCallBack {
            final SdrChannelSelectCell eaR;

            com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrChannelSelectCell.1(SdrChannelSelectCell sdrChannelSelectCell0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

