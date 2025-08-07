package com.dji.industry.pilot.view;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.view.View;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class ReadyToGoHomeDialog extends CommonAlertDialog {
    KeyManagerDataRepository edR;
    private static ReadyToGoHomeDialog gJb;
    private DJIKey gJc;
    private DJIKey gJd;
    protected List gJe;
    protected CompositeDisposable mCompositeDisposable;

    public ReadyToGoHomeDialog(Context context0) {
    }

    public ReadyToGoHomeDialog(Context context0, int v) {
    }

    public ReadyToGoHomeDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    private static void IIlllll(Boolean boolean0) throws Exception {
        LogUtil.e(("开始返航  " + boolean0), new Object[0]);
    }

    private static void Llllllll(Boolean boolean0) throws Exception {
        LogUtil.e(("取消返航  " + boolean0), new Object[0]);
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) throws Exception {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    protected void aGF() {
    }

    private static Object ab(Throwable throwable0) throws Exception {
    }

    private void asD() {
    }

    protected void atQ() {
    }

    protected void bPH() {
    }

    public static void bf(Context context0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void dismiss() {
        super.dismiss();
        ReadyToGoHomeDialog.gJb = null;
    }

    public static Object lambda$0n9u9SWzpXOU9eIKPITEr3_mzK0(Throwable throwable0) {
    }

    public static void lambda$8_IzE8nXHEMocjTJu0Aj4agRm7U(Boolean boolean0) {
    }

    public static void lambda$8i_EscowIlmDdR7JPMFc65FmpwM(ReadyToGoHomeDialog readyToGoHomeDialog0, DJIKey dJIKey0, Object object0) {
    }

    public static void lambda$BNGlug86dVLnsZh_44Ac4zSDFvM(Boolean boolean0) {
        ReadyToGoHomeDialog.Llllllll(boolean0);
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.view.CommonAlertDialog
    public void onClick(View view0) {
        if(view0 == this.mCommonAlertRightBtn) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gJd, new Object[]{Boolean.valueOf(true)}).subscribe(-..Lambda.ReadyToGoHomeDialog.8_IzE8nXHEMocjTJu0Aj4agRm7U.INSTANCE));
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gJd, new Object[]{Boolean.valueOf(false)}).subscribe(-..Lambda.ReadyToGoHomeDialog.BNGlug86dVLnsZh_44Ac4zSDFvM.INSTANCE));
    }

    @Override  // com.dji.industry.pilot.view.CommonAlertDialog
    public void onDetachedFromWindow() {
    }
}

