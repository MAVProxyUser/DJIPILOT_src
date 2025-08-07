package com.dji.industry.pilot.upgrade2.firmware.mock;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import com.dji.industry.pilot.upgrade2.firmware.ComponentVersionHelper;
import com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract.Presenter;
import com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract.View;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel.Builder;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewState;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class MockFirmwareUpgradePresenter implements Presenter {
    private View gBk;
    private List gBs;
    private boolean gyf;
    private Disposable gyv;
    private boolean gyw;

    public MockFirmwareUpgradePresenter(View firmwareUpgradeContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, ComponentVersionHelper componentVersionHelper0, UpgradeController upgradeController0, UpgradeCheckStateController upgradeCheckStateController0) {
    }

    private void O000000000(Long long0) throws Exception {
    }

    private void O0000000000(Long long0) throws Exception {
        long v = (long)long0;
        if(((long)long0) == 0L) {
            this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.DOWNLOAD_START).wH(((int)v)).bMw());
            return;
        }
        if(v > 0L && v <= 99L) {
            this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.DOWNLOADING).wH(((int)v)).Uuuuuuuuu(100000L).bMw());
            return;
        }
        int v1 = Long.compare(v, 100L);
        if(v1 == 0) {
            this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.DOWNLOAD_SUCCESS).wH(((int)v)).bMw());
            return;
        }
        if(v1 > 0 && v < 200L) {
            this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.TRANSFERRING).wH(((int)v) - 100).bMw());
            return;
        }
        if(v >= 200L && v < 300L) {
            this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.UPGRADING).wH(((int)v) - 200).bMw());
            return;
        }
        if(v == 300L) {
            this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.UPGRADE_FAIL).wH(100).lN("升级失败").bMw());
            this.gyw = false;
        }
    }

    private static void Ooooooooo(ObservableEmitter observableEmitter0) throws Exception {
        observableEmitter0.onNext(UpgradeViewState.CHECKING);
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public void Ow() {
    }

    private UpgradeViewState Wwwwwwwwwwwwwwwwwwwwww(UpgradeViewState upgradeViewState0) throws Exception {
    }

    private UpgradeViewState Wwwwwwwwwwwwwwwwwwwwwww(UpgradeViewState upgradeViewState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewState upgradeViewState0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public void bGg() {
        this.gyw = true;
        this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.DOWNLOAD_START).wH(0).bMw());
        this.bJH();
    }

    private void bJH() {
    }

    private void bJI() {
    }

    private void bJJ() {
    }

    private void bJK() {
        this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.IDEL).bMw());
        this.gBk.bJm();
    }

    private void bJL() {
    }

    private void bKg() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public boolean bLT() {
        return false;
    }

    private static UpgradeViewState cM(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public boolean isUpgrading() {
        return this.gyw;
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public void kS(boolean z) {
    }

    public static void lambda$4uVS9KWS3oEaWJU3r0ouqWc-ryg(MockFirmwareUpgradePresenter mockFirmwareUpgradePresenter0, Long long0) {
    }

    public static void lambda$Amh-OEvHwAr-kRtSIMAJj22irqU(MockFirmwareUpgradePresenter mockFirmwareUpgradePresenter0, UpgradeViewState upgradeViewState0) {
    }

    public static void lambda$HYXl9LG7xJi2ueVJ3DaqvmjaNQQ(ObservableEmitter observableEmitter0) {
    }

    public static UpgradeViewState lambda$IuPqOxT3aPq9CrU0vLNE1qemetM(MockFirmwareUpgradePresenter mockFirmwareUpgradePresenter0, UpgradeViewState upgradeViewState0) {
    }

    public static UpgradeViewState lambda$M8lGuRCvquM2hWhJUhr4TgyKF7E(Object object0) {
    }

    public static UpgradeViewState lambda$O5t_SfehpdnANV1XnRi6cRT4C6c(MockFirmwareUpgradePresenter mockFirmwareUpgradePresenter0, UpgradeViewState upgradeViewState0) {
        return mockFirmwareUpgradePresenter0.Wwwwwwwwwwwwwwwwwwwwwww(upgradeViewState0);
    }

    public static void lambda$vdoUeLmt7c4sclXj6x-T6c7l2mQ(MockFirmwareUpgradePresenter mockFirmwareUpgradePresenter0, Long long0) {
        mockFirmwareUpgradePresenter0.O0000000000(long0);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

