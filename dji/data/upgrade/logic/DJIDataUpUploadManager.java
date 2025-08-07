package dji.data.upgrade.logic;

import android.os.Handler;
import android.os.HandlerThread;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.data.upgrade.util.DataUgCompatUtil;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.LinkModeCallBack;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataCommonControlUpgrade;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DataUpgradeStatus;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus;
import dji.midware.data.model.P3.DataCommonRequestReceiveData;
import dji.midware.data.model.P3.DataCommonRequestUpgrade.DJIUpgradeFileMethod;
import dji.midware.data.model.P3.DataCommonRequestUpgrade.DJIUpgradeTranMethod;
import dji.midware.data.model.P3.DataCommonRequestUpgrade;
import dji.midware.data.model.P3.DataCommonTranslateComplete;
import dji.midware.data.model.P3.DataCommonTranslateData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.link.DJILinkModeController.LinkModeSwitchCallBack;
import dji.midware.link.DJILinkModeController;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.wifi.DJIMultiNetworkMgr;
import dji.publics.DJIObject.DJIObject;
import it.sauronsoftware.ftp4j.FTPAbortedException;
import it.sauronsoftware.ftp4j.FTPClient;
import it.sauronsoftware.ftp4j.FTPDataTransferException;
import it.sauronsoftware.ftp4j.FTPDataTransferListener;
import it.sauronsoftware.ftp4j.FTPException;
import it.sauronsoftware.ftp4j.FTPIllegalReplyException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class DJIDataUpUploadManager extends DJIObject {
    private final String TAG;
    private DJIUpgradeFileMethod fileMethod;
    private long fileOffset;
    private final DJIDataUpgradeListener iTY;
    private static final int iTZ;
    private int iUa;
    private int iUb;
    private int iUc;
    private int iUd;
    private long iUe;
    private RandomAccessFile iUf;
    private DataCommonRequestUpgrade iUg;
    private DataCommonRequestReceiveData iUh;
    private DataCommonTranslateData iUi;
    private DataCommonTranslateComplete iUj;
    private byte[] iUk;
    private DJIDataUpgradeListener iUl;
    private DataCommonControlUpgrade iUm;
    private String iUn;
    private static int iUo;
    private static int iUp;
    private Runnable iUq;
    private int iUr;
    private Runnable iUs;
    private Handler mHandler;
    private byte[] md5;
    private int progress;
    private int retryTime;
    private DJIUpgradeTranMethod tranMethod;

    static {
    }

    public DJIDataUpUploadManager(String s, DJIDataUpgradeListener dJIDataUpgradeListener0) {
        this.TAG = this.getClass().getSimpleName();
        this.iUa = 0;
        this.iUb = 0;
        this.iUc = 0;
        this.iUd = 0;
        this.iUe = 0L;
        this.fileOffset = 0L;
        this.iUg = DataCommonRequestUpgrade.getInstance();
        this.iUh = DataCommonRequestReceiveData.getInstance();
        this.iUi = DataCommonTranslateData.getInstance();
        this.iUj = new DataCommonTranslateComplete();
        this.iUk = new byte[0x800];
        this.iUn = "";
        this.retryTime = 0;
        this.iUq = new Runnable() {
            final DJIDataUpUploadManager iUt;

            @Override
            public void run() {
            }
        };
        this.iUr = 0;
        this.iUs = new Runnable() {
            final DJIDataUpUploadManager iUt;

            @Override
            public void run() {
            }
        };
        this.iUn = s;
        this.iTY = dJIDataUpgradeListener0;
        DJIUpConstants.Uuuuuuu(this.TAG, "Data Upload Manager init, is eg platform: " + DataUgCompatUtil.cOD());
        if((DataUgCompatUtil.cOD()) || (DataUgCompatUtil.cOG())) {
            DJIDataUpUploadManager.iUo = 1000;
            DJIDataUpUploadManager.iUp = 5;
        }
        if(!DJIUpStatusHelper.cRd() && !DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkkk(null) && !DataUgCompatUtil.cOD() && !DataUgCompatUtil.cOH()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, DeviceType.DM368_G, 1);
        }
        else {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, DeviceType.DM368, 1);
        }
        HandlerThread handlerThread0 = new HandlerThread("dataUploadThread");
        handlerThread0.start();
        this.mHandler = new Handler(handlerThread0.getLooper());
        DJIEventBusUtil.getDefault().register(this);
    }

    static void Wwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static long Wwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static long Wwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static DataCommonTranslateData Wwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
        return dJIDataUpUploadManager0.cOb();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeListener dJIDataUpgradeListener0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
        int v = dJIDataUpUploadManager0.retryTime;
        dJIDataUpUploadManager0.retryTime = v + 1;
        return v;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
        dJIDataUpUploadManager0.cNY();
    }

    static DJIDataUpgradeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0, int v) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0, LinkModeCallBack dJIUpUploadManager$LinkModeCallBack0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkModeCallBack dJIUpUploadManager$LinkModeCallBack0) {
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        if(DataUgCompatUtil.Kkkkkkkkkkkkkkkkkkk(productType0)) {
            this.log("product=" + productType0 + " normal link mode success");
            DJILinkModeController.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LinkModeSwitchCallBack(productType0, dJIUpUploadManager$LinkModeCallBack0) {
                final DJIDataUpUploadManager iUt;
                final ProductType iUw;
                final LinkModeCallBack iUx;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        this.log("product=" + productType0 + " no need normal link mode");
        if(dJIUpUploadManager$LinkModeCallBack0 != null) {
            dJIUpUploadManager$LinkModeCallBack0.cOh();
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0, int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0, long v) {
        dJIDataUpUploadManager0.fileOffset = v;
        return v;
    }

    static DJIUpgradeFileMethod Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0, DJIUpgradeFileMethod dataCommonRequestUpgrade$DJIUpgradeFileMethod0) {
    }

    static DJIUpgradeTranMethod Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0, DJIUpgradeTranMethod dataCommonRequestUpgrade$DJIUpgradeTranMethod0) {
    }

    static DataCommonRequestUpgrade Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0, LinkModeCallBack dJIUpUploadManager$LinkModeCallBack0) {
        dJIDataUpUploadManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIUpUploadManager$LinkModeCallBack0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpUploadManager dJIDataUpUploadManager0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkModeCallBack dJIUpUploadManager$LinkModeCallBack0) {
        if(dJIUpUploadManager$LinkModeCallBack0 == null) {
            return;
        }
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        if(DataUgCompatUtil.Kkkkkkkkkkkkkkkkkkk(productType0)) {
            this.log("product=" + productType0 + " reverse link mode");
            DJILinkModeController dJILinkModeController0 = DJILinkModeController.getInstance();
            dji.data.upgrade.logic.DJIDataUpUploadManager.3 dJIDataUpUploadManager$30 = new LinkModeSwitchCallBack(productType0, dJIUpUploadManager$LinkModeCallBack0) {
                final DJIDataUpUploadManager iUt;
                final ProductType iUw;
                final LinkModeCallBack iUx;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            };
            dJILinkModeController0.cJ(DeviceType.DM368_G.value(), 1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIDataUpUploadManager$30);
            return;
        }
        this.log("product=" + productType0 + " no need reverse link mode");
        dJIUpUploadManager$LinkModeCallBack0.cOh();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DeviceType deviceType0, int v) {
    }

    private void cNX() {

        class dji.data.upgrade.logic.DJIDataUpUploadManager.1 implements DJIDataCallBack {
            final DJIDataUpUploadManager iUt;

            dji.data.upgrade.logic.DJIDataUpUploadManager.1(DJIDataUpUploadManager dJIDataUpUploadManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void cNY() {

        class dji.data.upgrade.logic.DJIDataUpUploadManager.2 implements DJIDataCallBack {
            final DJIDataUpUploadManager iUt;

            dji.data.upgrade.logic.DJIDataUpUploadManager.2(DJIDataUpUploadManager dJIDataUpUploadManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.data.upgrade.logic.DJIDataUpUploadManager.2.1 implements LinkModeCallBack {
                    final dji.data.upgrade.logic.DJIDataUpUploadManager.2 iUv;

                    dji.data.upgrade.logic.DJIDataUpUploadManager.2.1(dji.data.upgrade.logic.DJIDataUpUploadManager.2 dJIDataUpUploadManager$20) {
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
                        DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUv.iUt).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason.Upload);
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void cOh() {
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void onSuccess(Object object0) {
                        this.iUv.iUt.cNZ();
                    }
                }

            }
        }

    }

    private void cNZ() {
    }

    private void cOa() {

        class dji.data.upgrade.logic.DJIDataUpUploadManager.6 implements DJIDataCallBack {
            final DJIDataUpUploadManager iUt;

            dji.data.upgrade.logic.DJIDataUpUploadManager.6(DJIDataUpUploadManager dJIDataUpUploadManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                switch(dji.data.upgrade.logic.DJIDataUpUploadManager.11.$SwitchMap$dji$midware$data$config$P3$Ccode[ccode0.ordinal()]) {
                    case 1: {
                        DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt, DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwww(this.iUt).getSequence() + 1);
                        DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwww(this.iUt).post(DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwww(this.iUt));
                        DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt, "uploadFailTraning onFailure " + ccode0 + " packIndex=" + (this.iUt.iUb + 1) + " " + ccode0 + " " + ccode0.relValue());
                        return;
                    }
                    case 2: {
                        DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwww(this.iUt);
                        if(DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwww(this.iUt) >= 10) {
                            DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason.Upload);
                        }
                        else {
                            DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt, this.iUt.iUb - 1);
                            DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwww(this.iUt).post(DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwww(this.iUt));
                        }
                        DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt, "uploadFailTraning onFailure " + ccode0 + " packIndex=" + (this.iUt.iUb + 1) + " " + ccode0 + " " + ccode0.relValue());
                        return;
                    }
                    default: {
                        DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason.Upload);
                        DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt, "uploadFailTraning onFailure " + ccode0 + " packIndex=" + (this.iUt.iUb + 1) + " " + ccode0 + " " + ccode0.relValue());
                        return;
                    }
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt, "uploadonSuccess packIndex=" + this.iUt.iUb);
                if(DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwww(this.iUt)) {
                    DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwww(this.iUt);
                    return;
                }
                DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iUt, 0);
                DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwww(this.iUt).post(DJIDataUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwww(this.iUt));
            }
        }

    }

    private boolean cOb() {
    }

    protected void cOc() {
        String s = this.iUh.getFtpIP();
        int v = this.iUh.getFtpPort();
        String s1 = this.iUh.getDir();
        this.log("upload sendWithFtp ip=" + s + " port=" + v + " dir=" + s1);
        String[] arr_s = s1.split("/");
        String s2 = arr_s[arr_s.length - 1];
        String s3 = s1.replace(s2, "");
        File file0 = new File(this.iUn);
        File file1 = new File(file0.getParent() + "/" + s2);
        if(!FlyforbidUtils.copyDatabaseFromPath(file1.getPath(), file0.getPath())) {
            this.log("复制压缩文件=失败");
            this.iTY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason.Upload);
            return;
        }
        FTPClient fTPClient0 = new FTPClient();
        fTPClient0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMultiNetworkMgr.getInstance());
        try {
            fTPClient0.Illlllllll(s, v);
            fTPClient0.ae("anonymous", "");
            if("".equals(s3)) {
                s3 = "/";
            }
            fTPClient0.CR(s3);
            fTPClient0.emX().setConnectionTimeout(20000);
            fTPClient0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file1, new FTPDataTransferListener(fTPClient0) {
                final DJIDataUpUploadManager iUt;
                final FTPClient iUy;

                @Override  // it.sauronsoftware.ftp4j.FTPDataTransferListener
                public void Ft(int v) {
                }

                @Override  // it.sauronsoftware.ftp4j.FTPDataTransferListener
                public void cOi() {
                }

                @Override  // it.sauronsoftware.ftp4j.FTPDataTransferListener
                public void cOj() {
                }

                @Override  // it.sauronsoftware.ftp4j.FTPDataTransferListener
                public void cOk() {
                }

                @Override  // it.sauronsoftware.ftp4j.FTPDataTransferListener
                public void failed() {
                }
            });
        }
        catch(FTPDataTransferException | FTPAbortedException | FTPException | FTPIllegalReplyException | IOException iOException0) {
            this.log("upload sendWithFtp Exception " + iOException0.getMessage() + " " + iOException0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fTPClient0);
        }
    }

    private void cOd() {
    }

    private void cOe() {
        this.cOd();
        this.log("uploadFailQuit into uploadFailTraning");
        this.iUl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason.Upload);
    }

    private void cOf() {

        class dji.data.upgrade.logic.DJIDataUpUploadManager.8 implements DJIDataCallBack {
            final DJIDataUpUploadManager iUt;

            dji.data.upgrade.logic.DJIDataUpUploadManager.8(DJIDataUpUploadManager dJIDataUpUploadManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {

                class dji.data.upgrade.logic.DJIDataUpUploadManager.8.1 implements LinkModeCallBack {
                    final dji.data.upgrade.logic.DJIDataUpUploadManager.8 iUz;

                    dji.data.upgrade.logic.DJIDataUpUploadManager.8.1(dji.data.upgrade.logic.DJIDataUpUploadManager.8 dJIDataUpUploadManager$80) {
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void cOh() {
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void cOg() {
    }

    public int getProgress() {
    }

    private void log(String s) {
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onCreate() {
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onDestroy() {
    }

    public void onEvent3MainThread(DataCommonGetPushUpgradeStatus dataCommonGetPushUpgradeStatus0) {

        class dji.data.upgrade.logic.DJIDataUpUploadManager.10 implements DJIDataCallBack {
            final DJIDataUpUploadManager iUt;

            dji.data.upgrade.logic.DJIDataUpUploadManager.10(DJIDataUpUploadManager dJIDataUpUploadManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void reset() {
    }

    class dji.data.upgrade.logic.DJIDataUpUploadManager.11 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;
        static final int[] iUu;

        static {
            dji.data.upgrade.logic.DJIDataUpUploadManager.11.iUu = new int[DataUpgradeStatus.values().length];
            try {
                dji.data.upgrade.logic.DJIDataUpUploadManager.11.iUu[DataUpgradeStatus.Success.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.data.upgrade.logic.DJIDataUpUploadManager.11.$SwitchMap$dji$midware$data$config$P3$Ccode = new int[Ccode.values().length];
            try {
                dji.data.upgrade.logic.DJIDataUpUploadManager.11.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.FM_NONSEQUENCE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.data.upgrade.logic.DJIDataUpUploadManager.11.$SwitchMap$dji$midware$data$config$P3$Ccode[Ccode.TIMEOUT.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

