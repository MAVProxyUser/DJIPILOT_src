package com.dji.industry.pilot.flightbase.setting.flyc.masscenter;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;

public class MassCenterCell extends DividerLinearLayout implements KeyView {
    FlightControllerInteractor csP;
    private DJIKey dLx;
    private MassCaliProgressDialog dVA;
    private MassCaliCheckDialog dVy;
    private MassCaliResultDialog dVz;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;

    public MassCenterCell(Context context0) {
    }

    public MassCenterCell(Context context0, AttributeSet attributeSet0) {
    }

    public MassCenterCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MassCenterCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private static StartMassCaliResult Illllllllllllllll(Throwable throwable0) throws Exception {
    }

    private static Boolean Illlllllllllllllll(Throwable throwable0) throws Exception {
    }

    private static void Ooooooooo(Boolean boolean0) throws Exception {
    }

    private static StartMassCaliResult Oooooooooo(Boolean boolean0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCenterCell massCenterCell0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCenterCell massCenterCell0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StartMassCaliResult startMassCaliResult0) throws Exception {
    }

    private void aEa() {
    }

    private void aEb() {
    }

    private Observable aEc() {
    }

    private Observable aEd() {
    }

    private void aEe() {
        if(this.dVA == null) {
            this.dVA = new MassCaliProgressDialog(this.getContext());
            this.dVA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnCaliProgressListener() {
                final MassCenterCell dVB;

                @Override  // com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCaliProgressDialog$OnCaliProgressListener
                public void aDZ() {
                }

                @Override  // com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCaliProgressDialog$OnCaliProgressListener
                public void hy(String s) {
                }

                @Override  // com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCaliProgressDialog$OnCaliProgressListener
                public void onCancel() {
                }
            });
        }
        if(!this.dVA.isShowing()) {
            this.dVA.show();
        }
    }

    private void aEf() {
    }

    private void aEg() {
    }

    private void asD() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dLx = ProductKey.create("ModelName");
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLx);
    }

    private void atQ() {
    }

    private void hA(String s) {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$50jcEUIUQJICv2TXQfjPvGVC4Cw(Boolean boolean0) {
    }

    public static Boolean lambda$5C3Up5uYf_6HhIfGUAkoegdSsvU(Throwable throwable0) {
        return MassCenterCell.Illlllllllllllllll(throwable0);
    }

    public static void lambda$5sVYAK_U6JnmNJDcf0nWm1N5QR4(MassCenterCell massCenterCell0, StartMassCaliResult startMassCaliResult0) {
    }

    public static StartMassCaliResult lambda$Lah2CM9LP_E0rwEtRpqEx8nJHD8(Boolean boolean0) {
    }

    public static void lambda$YCkF5VoFxQKyr9TqyvqxRgXpopQ(MassCenterCell massCenterCell0) {
    }

    public static StartMassCaliResult lambda$_5BX5xehR4nRijE_noCUTwwT4-E(Throwable throwable0) {
    }

    public static void lambda$vzBxffQ_4mJzik9F6zcx2LrFFMo(MassCenterCell massCenterCell0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    public void onClick() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

