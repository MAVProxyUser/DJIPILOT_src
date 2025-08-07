package com.dji.industry.pilot.injection.components;

import android.content.Context;
import com.dji.diagnostic.DiagnosticManager;
import com.dji.industry.pandora.media.MediaFetcher;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.BatteryRepository;
import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.data.repository.ClearCacheRepository;
import com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.data.repository.HealthManagerRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.MissionFlightRepository;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.data.repository.PerceptionDataRepository;
import com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository;
import com.dji.industry.pilot.data.repository.RtkRepository;
import com.dji.industry.pilot.data.repository.SettingRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.domain.repository.ActivationRepository;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.domain.repository.MissionRepository;
import com.dji.industry.pilot.domain.repository.PerceptionRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UpgradeRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.modules.AppModule;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.hwangjr.rxbus.Bus;
import dji.upgrade.UpgradeManager;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import javax.inject.Provider;

public final class DaggerAppComponent implements AppComponent {
    public static final class Builder {
        private AppModule eMx;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.injection.components.DaggerAppComponent.1 daggerAppComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0) {
        }

        public AppComponent aVw() {
        }
    }

    private Provider dQS;
    private Provider eMA;
    private Provider eMB;
    private Provider eMC;
    private Provider eMD;
    private Provider eME;
    private Provider eMF;
    private Provider eMG;
    private Provider eMH;
    private Provider eMI;
    private Provider eMJ;
    private Provider eMK;
    private Provider eML;
    private Provider eMM;
    private Provider eMN;
    private Provider eMO;
    private Provider eMP;
    private Provider eMQ;
    private Provider eMR;
    private Provider eMS;
    private Provider eMT;
    private Provider eMU;
    private Provider eMV;
    private Provider eMW;
    private Provider eMX;
    private Provider eMY;
    private Provider eMZ;
    private final AppModule eMx;
    private Provider eMy;
    private Provider eMz;
    private Provider eNa;
    private Provider eNb;
    private Provider eNc;
    private Provider eNd;
    private Provider eNe;
    private Provider eNf;
    private Provider eNg;
    private Provider eNh;
    private Provider eNi;
    private Provider eNj;
    private Provider eNk;
    private Provider eNl;
    private Provider eNm;

    private DaggerAppComponent(AppModule appModule0) {
    }

    DaggerAppComponent(AppModule appModule0, com.dji.industry.pilot.injection.components.DaggerAppComponent.1 daggerAppComponent$10) {
        this(appModule0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppModule appModule0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public Context aUD() {
        return (Context)this.eMy.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public Bus aUE() {
        return (Bus)this.eMz.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public UpgradeRepository aUF() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public UpgradeSelfRepository aUG() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public UserRepository aUH() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public BindingRepository aUI() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public FlightHubRepository aUJ() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public RtkRepository aUK() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public AircraftRepository aUL() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public CameraRepository aUM() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public GimbalRepository aUN() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public MissionRepository aUO() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public FlightControllerRepository aUP() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public RemoteControllerRepository aUQ() {
        return (RemoteControllerRepository)this.eMN.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public AirLinkRepository aUR() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public PerceptionRepository aUS() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public MediaRepository aUT() {
        return (MediaRepository)this.eMQ.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public ActivationRepository aUU() {
        return (ActivationRepository)this.eMR.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public KeyManagerDataRepository aUV() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public FlightRecordRepository aUW() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public SettingRepository aUX() {
        return (SettingRepository)this.eMU.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public FlyZoneRepository aUY() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public PayloadRepository aUZ() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public AccessoryRepository aVa() {
        return (AccessoryRepository)this.eMX.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public BatteryRepository aVb() {
        return (BatteryRepository)this.dQS.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public DJISaveCompressedFlightLogManager aVc() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public MissionFlightRepository aVd() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public DataLockerRepository aVe() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public PerceptionDataRepository aVf() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public MediaFetcher aVg() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public UpgradeManager aVh() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public UpgradeMultiComponents aVi() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public FirmwareUpgradeRepository aVj() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public DiagnosticRepository aVk() {
        return (DiagnosticRepository)this.eNg.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public DiagnosticManager aVl() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public HealthManagerRepository aVm() {
        return (HealthManagerRepository)this.eNh.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public CameraStreamRepository aVn() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public RtkCommonCoordinateRepository aVo() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public DatabaseUpgradeManager aVp() {
        return (DatabaseUpgradeManager)this.eNi.get();
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public FirmwareAutoTestManager aVq() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public BatteryBoxVersionHelper aVr() {
    }

    @Override  // com.dji.industry.pilot.injection.components.AppComponent
    public ClearCacheRepository aVs() {
    }

    public static Builder aVv() {
    }

    class com.dji.industry.pilot.injection.components.DaggerAppComponent.1 {
    }

}

