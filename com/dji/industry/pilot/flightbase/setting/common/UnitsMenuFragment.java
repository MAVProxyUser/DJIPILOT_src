package com.dji.industry.pilot.flightbase.setting.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.utils.UnitUtils;
import com.hwangjr.rxbus.RxBus;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;

public class UnitsMenuFragment extends MenuFragment implements OnItemSelectedListener {
    SpinnerCell areaFormatSpinner;
    private Presenter dQd;
    private DJIKey dyP;
    SpinnerCell gpsFormatSpinner;
    SpinnerCell temperatureUnitSpinner;
    SpinnerCell unitSpinner;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter commonMenuContract$Presenter0) {
    }

    private void aBS() {
    }

    private void aBT() {
    }

    public Presenter aBn() {
        return this.dQd;
    }

    private void amQ() {
    }

    private void asD() {
    }

    private void atF() {
        if(KeyManager.getInstance() != null) {
            KeyManager.getInstance().setValue(this.dyP, Integer.valueOf((UnitUtils.bOR() == 0 ? 1 : 0)), null);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D02B2;  // layout:setting_menu_units
    }

    public static void lambda$8cj5QwqcZ50XxTsXIWB8G1efX7o(UnitsMenuFragment unitsMenuFragment0) {
    }

    private int nM(int v) {
    }

    private int nN(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        if(this.dQd != null) {
            this.amQ();
            this.asD();
        }
        return this.ceR;
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
        if(spinnerCell0 == this.unitSpinner) {
            this.dQd.nG(v1);
            this.aBS();
            this.atF();
            if(v != v1) {
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_unit_changed", Integer.valueOf(v1));
                return;
            }
        }
        else if(spinnerCell0 == this.temperatureUnitSpinner) {
            this.dQd.nI(v1);
            if(v != v1) {
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_temperature_changed", Integer.valueOf(v1));
                return;
            }
        }
        else if(spinnerCell0 == this.gpsFormatSpinner) {
            int v2 = this.nN(v1);
            this.dQd.nJ(v2);
            if(v != v1) {
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_gps_format_pattern_changed", Integer.valueOf(v2));
                return;
            }
        }
        else if(spinnerCell0 == this.areaFormatSpinner) {
            this.dQd.nH(v1);
            if(v != v1) {
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_area_unit_changed", Integer.valueOf(v1));
            }
        }
    }
}

