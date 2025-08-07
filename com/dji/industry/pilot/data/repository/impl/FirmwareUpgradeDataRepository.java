package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.media.FileUtils;
import com.dji.industry.pilot.data.model.upgrade.UpgradeComponentConfig;
import com.dji.industry.pilot.data.repository.ComponentDataRepository;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.google.gson.Gson;
import dji.log.DJILog;
import dji.upgrade.UpgradeManager;
import dji.upgrade.UpgradeManagerDynamicComponentListener;
import dji.upgrade.component.database.DatabaseUpgradeComponent;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeFirmwareListener;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class FirmwareUpgradeDataRepository extends ComponentDataRepository implements FirmwareUpgradeRepository {
    class InternalUpgradeFirmwareListener implements UpgradeFirmwareListener {
        final FirmwareUpgradeDataRepository cQN;
        private UpgradeComponent cQQ;
        private FirmwareUpgradeStateCheckInfo cQR;
        private FirmwareUpgradeProgress cQS;
        private FirmwareDownloadProgress cQT;
        private ArrayList cQU;

        public InternalUpgradeFirmwareListener(UpgradeComponent upgradeComponent0) {
            this.cQQ = upgradeComponent0;
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
            this.cQT = firmwareDownloadProgress0;
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, ArrayList arrayList0) {
        }

        public UpgradeComponent ahZ() {
        }

        public FirmwareUpgradeStateCheckInfo aia() {
        }

        public FirmwareUpgradeProgress aib() {
        }

        public FirmwareDownloadProgress aic() {
        }

        public ArrayList aid() {
        }

        @Override  // dji.upgrade.component.firmware.UpgradeFirmwareListener
        public void bK(boolean z) {
        }
    }

    private static final String TAG;
    private final Gson cCN;
    private static final String cQG;
    private static final String cQH;
    private UpgradeComponent cQI;
    private Map cQJ;
    private final Object cQK;
    private UpgradeManager cQL;
    private UpgradeManagerDynamicComponentListener cQM;

    static {
    }

    public FirmwareUpgradeDataRepository(UpgradeManager upgradeManager0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public boolean Gj() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public FirmwareUpgradeProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeManagerDynamicComponentListener upgradeManagerDynamicComponentListener0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeDataRepository firmwareUpgradeDataRepository0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public UpgradeComponent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponentConfig upgradeComponentConfig0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeManagerDynamicComponentListener upgradeManagerDynamicComponentListener0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public void acY() {
        this.cQL.acY();
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public DatabaseUpgradeComponent acZ() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String access$000() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public List ada() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public String adb() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public UpgradeComponent adc() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public UpgradeComponentConfig add() {
        File file0 = new File(FileUtils.O0000000000(Pandora.getContext()), "firmware_upgrade_config.json");
        if(file0.exists()) {
            String s = FileUtils.cL(file0.getAbsolutePath());
            DJILog.logWriteD("FirmwareUpgradeDataRepository", "loadUpgradeComponentConfig content=" + s, "FirmwareUpgrade");
            return (UpgradeComponentConfig)this.cCN.fromJson(s, UpgradeComponentConfig.class);
        }
        DJILog.logWriteD("FirmwareUpgradeDataRepository", "loadUpgradeComponentConfig 文件不存在", "FirmwareUpgrade");
        return null;
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public void ade() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public boolean adf() {
    }

    private File ahY() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public void ba(boolean z) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository
    public boolean isUpgrading() {
        Object object0 = this.cQK;
        synchronized(object0) {
            Iterator iterator0 = this.cQJ.keySet().iterator();
            boolean z = false;
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                UpgradeComponent upgradeComponent0 = (UpgradeComponent)object1;
                if(this.cQJ.get(upgradeComponent0) == null || !this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0.eet())) {
                    continue;
                }
                FirmwareUpgradeProgress firmwareUpgradeProgress0 = ((InternalUpgradeFirmwareListener)this.cQJ.get(upgradeComponent0)).aib();
                if(firmwareUpgradeProgress0 == null || firmwareUpgradeProgress0.eeG() == null) {
                    continue;
                }
                switch(com.dji.industry.pilot.data.repository.impl.FirmwareUpgradeDataRepository.2.cQO[firmwareUpgradeProgress0.eeG().ordinal()]) {
                    case 1: 
                    case 2: {
                        goto label_12;
                    }
                }
                continue;
            label_12:
                this.cQI = upgradeComponent0;
                z = true;
            }
            return z;
        }
    }

    class com.dji.industry.pilot.data.repository.impl.FirmwareUpgradeDataRepository.1 implements UpgradeManagerDynamicComponentListener {
        final FirmwareUpgradeDataRepository cQN;

        com.dji.industry.pilot.data.repository.impl.FirmwareUpgradeDataRepository.1(FirmwareUpgradeDataRepository firmwareUpgradeDataRepository0) {
        }

        @Override  // dji.upgrade.UpgradeManagerDynamicComponentListener
        public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
            DJILog.d("FirmwareUpgradeDataRepository", "onUpgradeComponent " + upgradeComponent0.eet() + " changeState=" + upgradeDynamicComponentChangeState0, new Object[0]);
            if(upgradeDynamicComponentChangeState0 == UpgradeDynamicComponentChangeState.ADD) {
                Object object0 = FirmwareUpgradeDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cQN);
                synchronized(object0) {
                    InternalUpgradeFirmwareListener firmwareUpgradeDataRepository$InternalUpgradeFirmwareListener0 = new InternalUpgradeFirmwareListener(this.cQN, upgradeComponent0);
                    upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeDataRepository$InternalUpgradeFirmwareListener0);
                    this.cQN.cQJ.put(upgradeComponent0, firmwareUpgradeDataRepository$InternalUpgradeFirmwareListener0);
                    return;
                }
            }
            Object object1 = FirmwareUpgradeDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cQN);
            synchronized(object1) {
                if(this.cQN.cQJ.containsKey(upgradeComponent0)) {
                    upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((UpgradeFirmwareListener)this.cQN.cQJ.get(upgradeComponent0)));
                    this.cQN.cQJ.remove(upgradeComponent0);
                }
                return;
            }
        }
    }


    class com.dji.industry.pilot.data.repository.impl.FirmwareUpgradeDataRepository.2 {
        static final int[] cQO;
        static final int[] cQP;

        static {
        }
    }

}

