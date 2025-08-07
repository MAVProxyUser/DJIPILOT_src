package com.dji.industry.pilot.upgrade2.autotest.manager;

import android.content.Context;
import com.dji.industry.pandora.media.FileUtils;
import com.dji.industry.pilot.upgrade2.autotest.model.FirmwareTestConfig;
import com.dji.industry.pilot.upgrade2.autotest.model.ResultItem;
import com.dji.industry.pilot.upgrade2.autotest.model.TestRecord;
import com.dji.industry.pilot.upgrade2.autotest.model.UpgradeConfig;
import com.dji.industry.pilot.utils.Navigator;
import com.google.gson.Gson;
import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.media.external.DJIExternalStorageController;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SDCardFirmwareAutoTestManager implements FirmwareAutoTestManager {
    private static final String TAG;
    private Gson cCN;
    private static final SimpleDateFormat gtN;
    private static final String gwR;
    private static final String gwS;
    private static final String gwT;
    private static final String gwU;
    private static final String gwV;
    private static final SimpleDateFormat gwW;
    private FirmwareTestConfig gwX;
    private TestRecord gwY;
    private Context mContext;

    static {
    }

    public SDCardFirmwareAutoTestManager(Context context0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void Mmmmmmmmm(Context context0) {
        UpgradeConfig upgradeConfig0 = this.bJb();
        if(upgradeConfig0 == null) {
            DJILog.logWriteD(SDCardFirmwareAutoTestManager.TAG, "checkAutoTest upgradeConfig is null", SDCardFirmwareAutoTestManager.TAG);
        }
        else {
            DJILog.logWriteD(SDCardFirmwareAutoTestManager.TAG, "checkAutoTest enable=" + upgradeConfig0.enable, SDCardFirmwareAutoTestManager.TAG);
            if(upgradeConfig0.enable) {
                if("firmware".equals(upgradeConfig0.upgradeType)) {
                    DJILog.logWriteD(SDCardFirmwareAutoTestManager.TAG, "checkAutoTest 进入一键升级界面", SDCardFirmwareAutoTestManager.TAG);
                    Navigator.aB(context0);
                    return;
                }
                if("database".equals(upgradeConfig0.upgradeType)) {
                    DJILog.logWriteD(SDCardFirmwareAutoTestManager.TAG, "checkAutoTest 进入限飞数据库界面", SDCardFirmwareAutoTestManager.TAG);
                    Navigator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, 0x7F111F94, 0, false, false);  // string:upgrade_data_accurate_db_param "Precise Fly Safe Database"
                    return;
                }
            }
        }
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resultItem0);
        File file0 = new File(this.bJc(), "temp_result.json");
        if(file0.exists()) {
            file0.delete();
        }
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
        String s = this.cCN.toJson(resultItem0);
        File file0 = new File(this.bJc(), "temp_result.json");
        DJILog.d(SDCardFirmwareAutoTestManager.TAG, "temp=" + s, new Object[0]);
        DJILog.d(SDCardFirmwareAutoTestManager.TAG, "update result=" + FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0.getAbsolutePath(), s, false), new Object[0]);
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void bIV() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public boolean bIW() {
        return !new File(this.bJd()).exists() || this.gwX == null || !DJIExternalStorageController.getInstance().dBD() ? false : this.gwX.enableTest;
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public boolean bIX() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public FirmwareTestConfig bIY() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public ResultItem bIZ() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public TestRecord bJa() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public UpgradeConfig bJb() {
        if((this.bIW()) && this.gwX.upgradeList != null) {
            for(Object object0: this.gwX.upgradeList) {
                UpgradeConfig upgradeConfig0 = (UpgradeConfig)object0;
                if(!upgradeConfig0.enable) {
                    continue;
                }
                return upgradeConfig0;
            }
        }
        return null;
    }

    public String bJc() {
    }

    private String bJd() {
    }

    private String bJe() {
        return DJIExternalStorageController.getInstance().dBD() ? DJIExternalStorageController.getInstance().dBC() : "/mnt/external_sd/";
    }

    private String bJf() {
        Date date0 = new Date();
        String s = SDCardFirmwareAutoTestManager.gwW.format(date0);
        DJILog.d(SDCardFirmwareAutoTestManager.TAG, "folderName = " + s, new Object[0]);
        File file0 = new File(FileUtils.O0000000000(this.mContext) + "/LOG/CACHE/", "auto_test_result");
        if(!file0.exists()) {
            boolean z = file0.mkdirs();
            DJILog.d(SDCardFirmwareAutoTestManager.TAG, "result = " + z, new Object[0]);
        }
        File file1 = new File(file0, s);
        if(!file1.exists()) {
            file1.mkdirs();
        }
        return file1.getAbsolutePath();
    }

    private String bJg() {
    }

    private File bJh() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void lo(String s) {
        String[] arr_s = new String[2];
        arr_s[0] = DJILogHelper.getInstance().getLogParentDir() + "FirmwareUpgrade/";
        arr_s[1] = DJILogHelper.getInstance().getLogParentDir() + "UpgradeLogSDK/";
        String s1 = this.bJf();
        Date date0 = new Date();
        File file0 = new File(s1, SDCardFirmwareAutoTestManager.gtN.format(date0) + "-" + s);
        if(!file0.exists()) {
            file0.mkdirs();
        }
        for(int v = 0; v < 2; ++v) {
            String s2 = arr_s[v];
            String s3 = new String[]{"app", "sdk"}[v];
            Date date1 = new Date();
            String s4 = "log-" + SDCardFirmwareAutoTestManager.gwW.format(date1) + ".txt";
            File file1 = new File(s2, s4);
            if(file1.exists()) {
                FileUtils.Illlll(file1.getAbsolutePath(), new File(file0, s3 + "-" + s4).getAbsolutePath());
            }
            else {
                DJILog.logWriteE(SDCardFirmwareAutoTestManager.TAG, "copyLogs 文件不存在 path=" + file1.getAbsolutePath(), SDCardFirmwareAutoTestManager.TAG);
            }
        }
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void log(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager
    public void wu(int v) {
    }
}

