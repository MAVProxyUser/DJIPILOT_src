package com.dji.industry.pilot.flightbase.setting.onboard;

import android.content.Context;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dji.common.flightcontroller.GPIOWorkModeOnBoard;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;

public class OnBoardSettingPresenter implements Presenter {
    FlightControllerDataRepository dBu;
    private View efh;
    FlightControllerInteractor efi;
    private Context mContext;
    RemoteControllerInteractor mRcInteractor;

    public OnBoardSettingPresenter(View onBoardSettingContract$View0, Context context0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
        return this.dBu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingContract$Presenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPIOWorkModeOnBoard gPIOWorkModeOnBoard0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingContract$Presenter
    public boolean aIj() {
    }

    private static ButtonConfiguration aM(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingContract$Presenter
    public Observable agR() {
    }

    public static ObservableSource lambda$LLqEYWNnxS_zMM46X4N2F2XySmo(OnBoardSettingPresenter onBoardSettingPresenter0, IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) {
    }

    public static ButtonConfiguration lambda$LMLuu0b_AthlfKlU6E40ztp7_9I(Object object0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

