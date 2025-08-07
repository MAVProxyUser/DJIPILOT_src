package com.dji.industry.pilot.injection.modules;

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
import com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository;
import com.dji.industry.pilot.data.repository.RtkRepository;
import com.dji.industry.pilot.data.repository.SettingRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.data.repository.UserDataRepository;
import com.dji.industry.pilot.data.repository.impl.BatteryDataRepository;
import com.dji.industry.pilot.data.repository.impl.ClearCacheDataRepository;
import com.dji.industry.pilot.data.repository.impl.FirmwareUpgradeDataRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.data.repository.impl.RtkDataRepository;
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
import com.dji.industry.pilot.upgrade.database.manager.CSDKDatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeAdapter;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade.database.manager.P4DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.hwangjr.rxbus.Bus;
import dagger.Provides;
import dji.data.upgrade.logic.DJIDataUpgradeService;
import dji.upgrade.UpgradeManager;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import javax.inject.Singleton;

public class AppModule {
    private Context mContext;

    public AppModule(Context context0) {
    }

    FirmwareAutoTestManager Llll(Context context0) {
    }

    DJISaveCompressedFlightLogManager Lllll(Context context0) {
    }

    GimbalRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraRepository cameraRepository0) {
    }

    FlightControllerRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISaveCompressedFlightLogManager dJISaveCompressedFlightLogManager0, CameraStreamRepository cameraStreamRepository0) {
    }

    UpgradeMultiComponents Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeManager upgradeManager0) {
    }

    ClearCacheRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheDataRepository clearCacheDataRepository0) {
    }

    DiagnosticRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticManager diagnosticManager0) {
    }

    @Provides
    @Singleton
    FirmwareUpgradeRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeManager upgradeManager0) {
        return new FirmwareUpgradeDataRepository(upgradeManager0);
    }

    AirLinkRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerRepository remoteControllerRepository0, CameraRepository cameraRepository0, CameraStreamRepository cameraStreamRepository0) {
    }

    CameraRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStreamRepository cameraStreamRepository0) {
    }

    @Provides
    @Singleton
    DatabaseUpgradeManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FirmwareUpgradeRepository firmwareUpgradeRepository0, FlyZoneRepository flyZoneRepository0, KeyManagerDataRepository keyManagerDataRepository0) {
        DJIDataUpgradeService.Kkkkkk(context0, "00.00.00.01");
        return new DatabaseUpgradeAdapter(new CSDKDatabaseUpgradeManager(firmwareUpgradeRepository0, flyZoneRepository0, keyManagerDataRepository0), new P4DatabaseUpgradeManager());
    }

    BatteryBoxVersionHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyManagerDataRepository keyManagerDataRepository0) {
    }

    DiagnosticManager aWA() {
    }

    HealthManagerRepository aWB() {
    }

    UpgradeManager aWC() {
    }

    public RtkCommonCoordinateRepository aWD() {
    }

    Context aWb() {
    }

    Bus aWc() {
    }

    AircraftRepository aWd() {
    }

    MissionRepository aWe() {
    }

    RemoteControllerRepository aWf() {
    }

    PerceptionRepository aWg() {
    }

    UpgradeRepository aWh() {
    }

    UpgradeSelfRepository aWi() {
    }

    MediaRepository aWj() {
    }

    ActivationRepository aWk() {
    }

    @Provides
    @Singleton
    UserRepository aWl() {
        return UserDataRepository.getInstance();
    }

    BindingRepository aWm() {
    }

    FlightHubRepository aWn() {
    }

    @Provides
    @Singleton
    KeyManagerDataRepository aWo() {
        return new KeyManagerDataRepository();
    }

    SettingRepository aWp() {
    }

    FlightRecordRepository aWq() {
    }

    FlyZoneRepository aWr() {
    }

    @Provides
    @Singleton
    PayloadRepository aWs() {
        return PayloadDataRepository.getInstance();
    }

    AccessoryRepository aWt() {
    }

    @Provides
    @Singleton
    BatteryRepository aWu() {
        return new BatteryDataRepository();
    }

    MissionFlightRepository aWv() {
    }

    @Provides
    @Singleton
    RtkRepository aWw() {
        return new RtkDataRepository();
    }

    DataLockerRepository aWx() {
    }

    @Provides
    @Singleton
    MediaFetcher aWy() {
        return new MediaFetcher();
    }

    CameraStreamRepository aWz() {
    }
}

