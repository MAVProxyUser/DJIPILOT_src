package com.dji.industry.pilot.flightbase.setting.hd.sdr;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.domain.model.HDInterference;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.hd.items.HDInterferenceWidget;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.product.Model;
import dji.keysdk.ProductKey;
import dji.log.DJILog;
import dji.log.DJILogUtils;
import java.util.List;

public class SdrChannelSelectFragment extends MenuFragment implements OnItemSelectedListener, OnTabChangeListener, View {
    private static final String TAG;
    private boolean dYt;
    private boolean dYu;
    private boolean dYv;
    private static final int dYw;
    private static final String edB;
    Presenter edC;
    private boolean edD;
    private Integer[] edE;
    TabSelectCell mChannelModeTabCell;
    SpinnerCell mChannelSpinner;
    SpinnerCell mDataRateSpinner;
    HDInterferenceWidget mHDInterferencesWidget;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDInterference[] arr_hDInterference) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) throws Exception {
        DJILog.logWriteD("SdrChannelSelectFragment", DJILogUtils.exceptionToString(throwable0), "SdrChannelSelectFragment");
        if(throwable0.getMessage().equals("set param failed")) {
            this.oO(v);
        }
        this.aHe();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSelectCell$OnTabChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell tabSelectCell0, int v, int v1) {
        this.aHd();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.edC.aX(v1 == 0).subscribe(new -..Lambda.SdrChannelSelectFragment.RZK9nGibQPK6_Z3pUIT9FUDcLh0(this, v1, v), new -..Lambda.SdrChannelSelectFragment.07jfgmw0fhy6xtu2BnotP06azkI(this, v)));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$View
    public void Xxxxxx(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$View
    public void aFX() {
        int v = 0;
        HDInterferenceWidget hDInterferenceWidget0 = this.mHDInterferencesWidget;
        if(!this.edC.aFW()) {
            v = 8;
        }
        hDInterferenceWidget0.setVisibility(v);
        this.mChannelModeTabCell.setVisibility(8);
        this.mChannelSpinner.setVisibility(8);
        this.mDataRateSpinner.setVisibility(8);
    }

    public static SdrChannelSelectFragment aHc() {
    }

    private void aHd() {
    }

    private void aHe() {
    }

    private void aHf() {
    }

    private void aHg() {
        this.dYv = false;
        this.aHf();
    }

    private void ajs() {
        this.dYt = ProductTypeUtils.Kkkkkk(((Model)new Builder().UP().UN().getValue(ProductKey.create("ModelName"))));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$View
    public void eB(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$View
    public void eF(boolean z) {
    }

    private void eJ(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$View
    public void eQ(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$07jfgmw0fhy6xtu2BnotP06azkI(SdrChannelSelectFragment sdrChannelSelectFragment0, int v, Throwable throwable0) {
        sdrChannelSelectFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, throwable0);
    }

    public static void lambda$MlVcV0aIJpVbJywSFZx4aswXcBU(SdrChannelSelectFragment sdrChannelSelectFragment0, SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) {
        sdrChannelSelectFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerCell0, v, v1, boolean0);
    }

    public static void lambda$RZK9nGibQPK6_Z3pUIT9FUDcLh0(SdrChannelSelectFragment sdrChannelSelectFragment0, int v, int v1, Boolean boolean0) {
    }

    public static void lambda$iXIF8wYMIsRQPXEjC1E4vggOd6s(SdrChannelSelectFragment sdrChannelSelectFragment0, SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) {
    }

    public static void lambda$rKma-P3nWJLv-okiwKsGrIAfVVU(SdrChannelSelectFragment sdrChannelSelectFragment0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.sdr.SdrChannelContract$View
    public void oN(int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mDataRateSpinner, v);
    }

    private void oO(int v) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        DaggerSdrChannelComponent.aGU().Wwwwwww(this.UI().getAppComponent()).Wwwwwwwwwwwwwwwwwwww(this.UI().getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SdrChannelModule(this)).aGV().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }
}

