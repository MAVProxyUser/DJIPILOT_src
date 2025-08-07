package com.dji.industry.pilot.flightbase.setting.hd.mnet;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.common.mobilenetwork.MobileNetworkState;
import dji.keysdk.DJIKey;
import dji.keysdk.MobileNetworkKey;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class HD4GSignalFragment extends MenuFragment implements KeyView {
    private static final String TAG;
    public static final int TYPE_MOBILE;
    public static final int dZJ;
    private KeyPresenter drg;
    private DJIKey edr;
    private DJIKey eds;
    public static final String edt;
    private CompositeDisposable mCompositeDisposable;
    TextCell mDroneLevel;
    TextCell mDroneNetType;
    TextCell mDroneOperator;
    TextCell mRCLevel;
    TextCell mRCNetOperator;
    TextCell mRCNetType;

    static {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkState mobileNetworkState0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextCell textCell0, String s) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkState mobileNetworkState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MobileNetworkState mobileNetworkState0) {
        TextCell textCell0;
        if(mobileNetworkState0 == null) {
            return;
        }
        String s = NetworkUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkState0.getNetworkGeneration());
        if(v == 1) {
            textCell0 = this.mRCNetOperator;
            this.mRCNetType.setContent(s);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRCLevel, mobileNetworkState0.getSignalStrength());
        }
        else {
            textCell0 = this.mDroneOperator;
            this.mDroneNetType.setContent(s);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mDroneLevel, mobileNetworkState0.getSignalStrength());
        }
        if(TextUtils.isEmpty(s)) {
            textCell0.setContent("");
            return;
        }
        Disposable disposable0 = Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.HD4GSignalFragment.s2t4iiPGzQmXA2F37l_Ht75iCOg(mobileNetworkState0)).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HD4GSignalFragment.L3zAbhIjG4cIr4RxP5_bMeIEgpE(textCell0));
        CompositeDisposable compositeDisposable0 = this.mCompositeDisposable;
        if(compositeDisposable0 != null) {
            compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextCell textCell0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkState mobileNetworkState0, SingleEmitter singleEmitter0) throws Exception {
    }

    private void amQ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$3hPYNaq1dpDq69lscqLLEhioQNI(HD4GSignalFragment hD4GSignalFragment0, MobileNetworkState mobileNetworkState0) {
    }

    public static void lambda$L3zAbhIjG4cIr4RxP5_bMeIEgpE(TextCell textCell0, String s) {
        HD4GSignalFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(textCell0, s);
    }

    public static void lambda$XXPJC9eycI0AFlbQrC7YboM_PTQ(HD4GSignalFragment hD4GSignalFragment0, MobileNetworkState mobileNetworkState0) {
    }

    public static void lambda$s2t4iiPGzQmXA2F37l_Ht75iCOg(MobileNetworkState mobileNetworkState0, SingleEmitter singleEmitter0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.eds = MobileNetworkKey.create("AircraftNetworkState");
        this.edr = MobileNetworkKey.create("RemoteControllerNetworkState");
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

