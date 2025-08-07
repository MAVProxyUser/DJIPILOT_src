package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.data.repository.RtkRepository;
import dji.common.flightcontroller.rtk.CoordinateSystem;
import io.reactivex.disposables.CompositeDisposable;

public class RtkCoordinateSpinnerWidget extends SpinnerCell implements OnItemSelectedListener {
    private static final String TAG;
    private CoordinateSystem euC;
    private int euD;
    RtkRepository euE;
    private CompositeDisposable mCompositeDisposable;

    public RtkCoordinateSpinnerWidget(Context context0) {
        this(context0, null);
    }

    public RtkCoordinateSpinnerWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkCoordinateSpinnerWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RtkCoordinateSpinnerWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void OO00000(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0) throws Exception {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0) {
        return coordinateSystem0 == CoordinateSystem.WGS84 ? 1 : 0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0) {
    }

    private void aNd() {
        this.setOnItemSelectedListener(this);
    }

    public static void lambda$F9nUTJjUX3hyDnwyT9_wMu5cZKU(RtkCoordinateSpinnerWidget rtkCoordinateSpinnerWidget0, Throwable throwable0) {
    }

    public static void lambda$my0KKTp9ie9rwMXwg0SIPfdqR3M(RtkCoordinateSpinnerWidget rtkCoordinateSpinnerWidget0, CoordinateSystem coordinateSystem0) {
    }

    public static void lambda$w0NBzC7b1FRhDKstdmb5NpfGrVc(RtkCoordinateSpinnerWidget rtkCoordinateSpinnerWidget0, int v, Boolean boolean0) {
        rtkCoordinateSpinnerWidget0.Wwwwwwwwwwwwww(v, boolean0);
    }

    public static void lambda$xB0MJBQcQfw0g_n4LCpwq6pNK2A(RtkCoordinateSpinnerWidget rtkCoordinateSpinnerWidget0) {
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
        PilotApplication pilotApplication0 = (PilotApplication)this.getContext().getApplicationContext();
        DaggerRtkViewComponent.aMW().Kkkkkkkkkkkkkkkkkkk(pilotApplication0.getAppComponent()).aMX().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private CoordinateSystem pD(int v) {
        return v == 1 ? CoordinateSystem.WGS84 : CoordinateSystem.CGCS2000;
    }

    private void pE(int v) {
        this.setOnItemSelectedListener(null);
        this.tN.setSelection(v);
        this.postDelayed(new -..Lambda.RtkCoordinateSpinnerWidget.xB0MJBQcQfw0g_n4LCpwq6pNK2A(this), 100L);
    }
}

