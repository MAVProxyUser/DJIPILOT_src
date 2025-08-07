package com.dji.industry.pilot.flightbase;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.location.Location;
import android.widget.CompoundButton.OnCheckedChangeListener;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.repository.UserDataRepository;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.event.ActiveEvent;
import com.dji.industry.pilot.flightbase.map.location.LocationClient;
import com.dji.industry.pilot.flightbase.map.location.OnLocationChangedListener;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import com.dji.industry.pilot.upgrade.check.widget.UpgradeTipBannerView.UpgradeViewStatus;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.utils.Navigator;
import com.hwangjr.rxbus.RxBus;
import dji.common.product.Model;
import dji.keysdk.GimbalKey;
import dji.keysdk.KeyManager;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataRcSetControlMode.ControlMode;
import dji.midware.data.model.P3.DataRcSetCustomFuction.DJICustomType;

public class ActiveProvider implements IActiveInject {
    private volatile Model dqS;
    private OnLocationChangedListener dqT;

    @Override  // com.dji.active.IActiveInject
    public String FY() {
    }

    @Override  // com.dji.active.IActiveInject
    public String FZ() {
        if(KeyManager.getInstance() != null) {
            GimbalKey gimbalKey0 = GimbalKey.create("SerialNumber", 0);
            return (String)KeyManager.getInstance().getValue(gimbalKey0);
        }
        return null;
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GA() {
        return false;
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GB() {
    }

    @Override  // com.dji.active.IActiveInject
    public Context GC() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GD() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GE() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GF() {
        return PrivacyAuthManager.getInstance().aQW();
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GG() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GH() {
        return PrivacyAuthManager.getInstance().aQJ();
    }

    @Override  // com.dji.active.IActiveInject
    public String GI() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GJ() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GK() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GL() {
    }

    @Override  // com.dji.active.IActiveInject
    public String GM() {
    }

    @Override  // com.dji.active.IActiveInject
    public int GN() {
    }

    @Override  // com.dji.active.IActiveInject
    public int GO() {
    }

    @Override  // com.dji.active.IActiveInject
    public String GP() {
    }

    @Override  // com.dji.active.IActiveInject
    public void GQ() {
        if(this.dqT == null) {
            this.dqT = -..Lambda.ActiveProvider.sZ2L-nvMB33rVw0sbpevPAnGca8.INSTANCE;
            LocationClient.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dqT);
        }
    }

    @Override  // com.dji.active.IActiveInject
    public void GR() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean GS() {
    }

    @Override  // com.dji.active.IActiveInject
    public long Ga() {
        return UserDataRepository.getInstance().ahv().ZX();
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gb() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gc() {
    }

    @Override  // com.dji.active.IActiveInject
    public String Gd() {
    }

    @Override  // com.dji.active.IActiveInject
    public int Ge() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gf() {
        return this.Ge() == 0;
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gg() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gh() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gi() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gj() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gk() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gl() {
        return false;
    }

    @Override  // com.dji.active.IActiveInject
    public int[] Gm() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gn() {
    }

    @Override  // com.dji.active.IActiveInject
    public String Go() {
    }

    @Override  // com.dji.active.IActiveInject
    public int Gp() {
        return 2;
    }

    @Override  // com.dji.active.IActiveInject
    public int Gq() {
    }

    @Override  // com.dji.active.IActiveInject
    public int Gr() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gs() {
    }

    @Override  // com.dji.active.IActiveInject
    public String Gt() {
        return UserDataRepository.getInstance().ahv() == null ? String.valueOf(0L) : String.valueOf(UserDataRepository.getInstance().ahv().ZX());
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gu() {
    }

    @Override  // com.dji.active.IActiveInject
    public void Gv() {
    }

    @Override  // com.dji.active.IActiveInject
    public String Gw() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gx() {
        return false;
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gy() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Gz() {
        return MultiRcManager.getInstance().Gz();
    }

    @Override  // com.dji.active.IActiveInject
    public Context Illlllll(Context context0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Illllllll(Context context0) {
    }

    @Override  // com.dji.active.IActiveInject
    public void Illlllllll(Context context0) {
    }

    @Override  // com.dji.active.IActiveInject
    public void Illllllllll(Context context0) {
    }

    @Override  // com.dji.active.IActiveInject
    public void Illlllllllll(Context context0) {
        Navigator.Kkkkkkk(context0, UpgradeViewStatus.CollectVersionComplete.ordinal());
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Illlllllllll(Object object0) {
    }

    @Override  // com.dji.active.IActiveInject
    public void Illllllllllll(Context context0) {
    }

    private static void Kkk(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.active.IActiveInject
    public void Wwwwww(Activity activity0) {
    }

    @Override  // com.dji.active.IActiveInject
    public String Wwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Wwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public int Wwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    @Override  // com.dji.active.IActiveInject
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.active.IActiveInject
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    @Override  // com.dji.active.IActiveInject
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location location0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
        return productType0 == ProductType.WM245 || productType0 == ProductType.WM240;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnClickListener dialogInterface$OnClickListener0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.active.IActiveInject
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, DJISnModel dJIActiveSnModel$DJISnModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnClickListener dialogInterface$OnClickListener0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        ActivateUtils.log("click OK button.");
        if(dialogInterface$OnClickListener0 != null) {
            dialogInterface$OnClickListener0.onClick(materialDialog0, (dialogAction0.ordinal() + 1) * -1);
        }
    }

    @Override  // com.dji.active.IActiveInject
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0, int v) {
    }

    @Override  // com.dji.active.IActiveInject
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICustomType dataRcSetCustomFuction$DJICustomType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public Dialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, String s, String s1, String s2, DialogInterface.OnClickListener dialogInterface$OnClickListener0, String s3, DialogInterface.OnClickListener dialogInterface$OnClickListener1, String s4, boolean z, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
    }

    @Override  // com.dji.active.IActiveInject
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlMode dataRcSetControlMode$ControlMode0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public DJICustomType[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Context context0) {
        return new DJICustomType[0];
    }

    @Override  // com.dji.active.IActiveInject
    public ProductType ae(String s) {
    }

    @Override  // com.dji.active.IActiveInject
    public void ex(int v) {
        SharedPreferencesUtil.putInt("pref_key_unit", v, false);
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_unit_changed", Integer.valueOf(v));
    }

    @Override  // com.dji.active.IActiveInject
    public void f(boolean z) {
    }

    @Override  // com.dji.active.IActiveInject
    public String getAppVersion() {
    }

    @Override  // com.dji.active.IActiveInject
    public String getCc() {
    }

    @Override  // com.dji.active.IActiveInject
    public String getEmail() {
    }

    public Model getModel() {
    }

    @Override  // com.dji.active.IActiveInject
    public String getNickName() {
    }

    @Override  // com.dji.active.IActiveInject
    public String getPhone() {
    }

    @Override  // com.dji.active.IActiveInject
    public String getProductName() {
    }

    @Override  // com.dji.active.IActiveInject
    public String getToken() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean isDebug() {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean isKumquatSeries(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean isM200Product(ProductType productType0) {
    }

    @Override  // com.dji.active.IActiveInject
    public boolean isProductM600Series(ProductType productType0) {
    }

    public static void lambda$4SH2dnW8yHmoyfgVmiDT5rrO_4I(DialogInterface.OnClickListener dialogInterface$OnClickListener0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        ActiveProvider.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dialogInterface$OnClickListener0, materialDialog0, dialogAction0);
    }

    public static void lambda$Ave47o-q7A9XOCw1JHuicPe6Qlc(DialogInterface dialogInterface0) {
    }

    public static void lambda$QvaJo863TsmXtVgu6VG1m_TFSd8(DialogInterface dialogInterface0) {
    }

    public static void lambda$f0d2FU5a-PMvgISRpYq0_os1pPU(Boolean boolean0) {
    }

    public static void lambda$sZ2L-nvMB33rVw0sbpevPAnGca8(Location location0) {
    }

    @Override  // com.dji.active.IActiveInject
    public void sometimesNaive(boolean z) {
        RxBus.aWN().post(new ActiveEvent((z ? 1 : 2)));
    }

    @Override  // com.dji.active.IActiveInject
    public void tooSimple(boolean z) {
    }

    @Override  // com.dji.active.IActiveInject
    public void tooYoung(boolean z) {
    }
}

