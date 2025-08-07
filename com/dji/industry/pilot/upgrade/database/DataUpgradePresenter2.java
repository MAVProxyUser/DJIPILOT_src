package com.dji.industry.pilot.upgrade.database;

import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class DataUpgradePresenter2 implements Presenter {
    private static final String TAG;
    private AircraftRepository dJo;
    private DatabaseUpgradeManager dSN;
    private DJIDataUpgradeListener eFX;
    private View gtO;
    private boolean guG;
    private CompositeDisposable mCompositeDisposable;

    static {
        DataUpgradePresenter2.TAG = "DataUpgradePresenter2";
    }

    public DataUpgradePresenter2(View dataUpgradeContract$View0, DatabaseUpgradeManager databaseUpgradeManager0, AircraftRepository aircraftRepository0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public void Wwwwww(boolean z, boolean z1) {
    }

    static DatabaseUpgradeManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradePresenter2 dataUpgradePresenter20) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradePresenter2 dataUpgradePresenter20) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradePresenter2 dataUpgradePresenter20, boolean z) {
        dataUpgradePresenter20.guG = z;
        return z;
    }

    private void bHH() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public void bHh() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public boolean isRemoteOK() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public boolean isUpgrading() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {

        class com.dji.industry.pilot.upgrade.database.DataUpgradePresenter2.1 implements DJIDataUpgradeListener {
            final DataUpgradePresenter2 guJ;

            com.dji.industry.pilot.upgrade.database.DataUpgradePresenter2.1() {
                DataUpgradePresenter2.this = dataUpgradePresenter20;
                super();
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason dJIDataUpgradeListener$DataFailReason0) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSv() {
                DJIUpConstants.Uuuuuuu(DataUpgradePresenter2.TAG, "toConnectMC");
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSw() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSx() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void gS(boolean z) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onStart() {
                DJIUpConstants.Uuuuuuu("DataUpgradePresenter2", "onStart");
                DataUpgradePresenter2.this.gtO.bHv();
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onSuccess() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qd(int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qe(int v) {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

