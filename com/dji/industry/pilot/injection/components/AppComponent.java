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
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.hwangjr.rxbus.Bus;
import dji.upgrade.UpgradeManager;
import dji.upgrade.component.firmware.UpgradeMultiComponents;

public interface AppComponent {
    Context aUD();

    Bus aUE();

    UpgradeRepository aUF();

    UpgradeSelfRepository aUG();

    UserRepository aUH();

    BindingRepository aUI();

    FlightHubRepository aUJ();

    RtkRepository aUK();

    AircraftRepository aUL();

    CameraRepository aUM();

    GimbalRepository aUN();

    MissionRepository aUO();

    FlightControllerRepository aUP();

    RemoteControllerRepository aUQ();

    AirLinkRepository aUR();

    PerceptionRepository aUS();

    MediaRepository aUT();

    ActivationRepository aUU();

    KeyManagerDataRepository aUV();

    FlightRecordRepository aUW();

    SettingRepository aUX();

    FlyZoneRepository aUY();

    PayloadRepository aUZ();

    AccessoryRepository aVa();

    BatteryRepository aVb();

    DJISaveCompressedFlightLogManager aVc();

    MissionFlightRepository aVd();

    DataLockerRepository aVe();

    PerceptionDataRepository aVf();

    MediaFetcher aVg();

    UpgradeManager aVh();

    UpgradeMultiComponents aVi();

    FirmwareUpgradeRepository aVj();

    DiagnosticRepository aVk();

    DiagnosticManager aVl();

    HealthManagerRepository aVm();

    CameraStreamRepository aVn();

    RtkCommonCoordinateRepository aVo();

    DatabaseUpgradeManager aVp();

    FirmwareAutoTestManager aVq();

    BatteryBoxVersionHelper aVr();

    ClearCacheRepository aVs();
}

