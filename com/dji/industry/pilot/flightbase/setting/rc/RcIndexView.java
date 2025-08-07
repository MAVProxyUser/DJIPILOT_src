package com.dji.industry.pilot.flightbase.setting.rc;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.rtk.item.DescSpinnerCell;
import dji.keysdk.DJIKey;
import dji.thirdparty.afinal.core.Arrays;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Objects;

public class RcIndexView extends DescSpinnerCell implements KeyView {
    private int coX;
    private boolean dYi;
    private KeyPresenter dtQ;
    private DJIKey egy;
    private boolean ejV;
    private boolean ejW;
    private DJIKey ejX;
    private DJIKey ejY;
    private DJIKey ejZ;
    protected CompositeDisposable mCompositeDisposable;

    public RcIndexView(Context context0) {
        super(context0);
        this.mCompositeDisposable = new CompositeDisposable();
        this.init();
    }

    public RcIndexView(Context context0, AttributeSet attributeSet0) {
    }

    private Boolean O000000(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DescSpinnerCell descSpinnerCell0, int v, int v1, String s) {
    }

    private void init() {
    }

    public static void lambda$eOcblMMqHMYhb9Hsve0gYmL3rsw(RcIndexView rcIndexView0, int v, Boolean boolean0) {
    }

    public static void lambda$s9bqDsCtDbRBWcsLHow7AQo8yD0(RcIndexView rcIndexView0, DescSpinnerCell descSpinnerCell0, int v, int v1, String s) {
    }

    public static Boolean lambda$xOoUMZIy5Sbe322FnA_DeqOJhpE(RcIndexView rcIndexView0, Throwable throwable0) {
        return rcIndexView0.O000000(throwable0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.setOnSpinnerItemSelectedListener(new -..Lambda.RcIndexView.s9bqDsCtDbRBWcsLHow7AQo8yD0(this));
        this.setEntries(Arrays.asList(new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"}));
        this.coX = 0;
    }

    private void setRcIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void update() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.egy)) {
            this.ejV = Objects.equals(object0, "Phantom 4 RTK Controller");
            this.update();
            return;
        }
        if(dJIKey0.equals(this.ejX)) {
            this.coX = (int)(((Integer)object0));
            this.update();
            return;
        }
        if(dJIKey0.equals(this.ejY)) {
            this.ejW = ((Boolean)object0).booleanValue();
            this.update();
            return;
        }
        if(dJIKey0.equals(this.ejZ)) {
            this.dYi = ((Boolean)object0).booleanValue();
        }
    }
}

