package com.dji.industry.pilot.upgrade2.model;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.UpgradeFirmwareInformation;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;

public class UpElement {
    public static class FirmwareInfo {
        public long fileSize;
        public String gBR;
        public String gBS;
        public String version;

    }

    private static final String TAG;
    private UpgradeComponent cQQ;
    private boolean duD;
    private FirmwareInfo gBC;
    private boolean gBP;
    private String mName;
    private String mVersion;

    static {
    }

    public UpElement(UpgradeComponent upgradeComponent0, String s) {
    }

    public UpElement(UpgradeComponent upgradeComponent0, String s, boolean z) {
    }

    private void Kkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {

        class com.dji.industry.pilot.upgrade2.model.UpElement.1 implements CompletionCallbackWith {
            final SingleEmitter ewS;
            final UpElement gBQ;

            com.dji.industry.pilot.upgrade2.model.UpElement.1(UpElement upElement0, SingleEmitter singleEmitter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareInformation upgradeFirmwareInformation0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((UpgradeFirmwareInformation)object0));
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
    }

    static FirmwareInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0) {
    }

    static FirmwareInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0, FirmwareInfo upElement$FirmwareInfo0) {
        upElement0.gBC = upElement$FirmwareInfo0;
        return upElement$FirmwareInfo0;
    }

    public UpgradeComponent ahZ() {
    }

    public Single bMl() {
    }

    public boolean bMr() {
    }

    public FirmwareInfo bMs() {
    }

    public int bMt() {
    }

    public void cn(boolean z) {
    }

    public ComponentType getComponentType() {
    }

    public String getName() {
    }

    public String getVersion() {
    }

    public boolean isConnected() {
    }

    public static void lambda$-3daw3SI-YHxoQrWuayuXXCdFmE(UpElement upElement0, SingleEmitter singleEmitter0) {
    }

    public void lc(boolean z) {
    }

    public void setName(String s) {
    }

    public void setVersion(String s) {
        this.mVersion = s;
    }
}

