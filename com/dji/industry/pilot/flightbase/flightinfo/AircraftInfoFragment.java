package com.dji.industry.pilot.flightbase.flightinfo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.dji.active.util.ActiveTimeManager.Callback;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.DateUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.battery.BatteryOverview;
import dji.common.product.Model;
import dji.keysdk.BatteryKey;
import dji.keysdk.DJIKey;
import java.lang.ref.WeakReference;
import java.util.Objects;

public class AircraftInfoFragment extends Fragment implements KeyView {
    static class ActiveTimeCallback implements Callback {
        WeakReference dxY;

        ActiveTimeCallback(AircraftInfoFragment aircraftInfoFragment0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftInfoFragment aircraftInfoFragment0, String s) {
        }

        @Override  // com.dji.active.util.ActiveTimeManager$Callback
        public void aD(String s) {
            AircraftInfoFragment aircraftInfoFragment0 = (AircraftInfoFragment)this.dxY.get();
            if(aircraftInfoFragment0 != null && aircraftInfoFragment0.dxN != null) {
                aircraftInfoFragment0.dxN.post(new -..Lambda.AircraftInfoFragment.ActiveTimeCallback.Xn3uURspZSZYjVx1SaQLwAO5qv0(aircraftInfoFragment0, s));
            }
        }

        public static void lambda$Xn3uURspZSZYjVx1SaQLwAO5qv0(AircraftInfoFragment aircraftInfoFragment0, String s) {
        }
    }

    private View cX;
    private KeyPresenter drg;
    private static final float dxJ;
    private AircraftInfoWidget dxK;
    private AircraftInfoWidget dxL;
    private AircraftInfoWidget dxM;
    private AircraftInfoWidget dxN;
    private AircraftInfoWidget dxO;
    private AircraftInfoWidget dxP;
    private DJIKey dxQ;
    private DJIKey dxR;
    private DJIKey dxS;
    private DJIKey dxT;
    private DJIKey dxU;
    private DJIKey dxV;
    private BatteryKey dxW;
    private boolean[] dxX;

    private String Illlllllllll(Integer integer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryOverview[] arr_batteryOverview) {
    }

    private void Y(View view0) {
    }

    private void atp() {
    }

    private void init() {
    }

    private void initView() {
    }

    public static void lambda$jOfCWIJep9jSbmzFTumkPHIssiI(AircraftInfoFragment aircraftInfoFragment0, View view0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(this.dxQ.equals(dJIKey0)) {
            this.dxK.setValue(DateUtil.ji(((Number)object0).intValue()));
            return;
        }
        if(this.dxR.equals(dJIKey0)) {
            this.dxL.setValue(String.valueOf(object0));
            return;
        }
        if(this.dxS.equals(dJIKey0)) {
            this.dxM.setValue(this.Illlllllllll(Integer.valueOf(((Number)object0).intValue())));
            return;
        }
        if((this.dxT.equals(dJIKey0)) && !((Boolean)object0).booleanValue()) {
            ((FragmentActivity)Objects.requireNonNull(this.getActivity())).finish();
            return;
        }
        if(this.dxU.equals(dJIKey0)) {
            this.dxO.setValue(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1100A8, new Object[]{object0}));  // string:aircraft_battery_info_cycles_unit "%d"
            return;
        }
        if(this.dxV.equals(dJIKey0)) {
            this.dxP.setValue(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1100A8, new Object[]{object0}));  // string:aircraft_battery_info_cycles_unit "%d"
            return;
        }
        if(dJIKey0.equals(this.dxW)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BatteryOverview[])object0));
        }
    }
}

