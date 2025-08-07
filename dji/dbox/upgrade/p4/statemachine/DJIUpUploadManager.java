package dji.dbox.upgrade.p4.statemachine;

import com.lmax.disruptor.TimeoutException;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBaseProcessor;
import dji.midware.data.model.P3.DataCameraGetPushUpgradeStatus.UpgradeStep;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataCommonRequestReceiveData;
import dji.midware.data.model.P3.DataCommonRequestUpgrade.DJIUpgradeFileMethod;
import dji.midware.data.model.P3.DataCommonRequestUpgrade.DJIUpgradeTranMethod;
import dji.midware.data.model.P3.DataCommonRequestUpgrade;
import dji.midware.data.model.P3.DataCommonTranslateComplete;
import dji.midware.data.model.P3.DataCommonTranslateData;
import dji.midware.data.model.P3.DataOsdGetPushSdrLinkMode.LinkMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.link.DJILinkDaemonService;
import dji.midware.link.DJILinkModeController.LinkModeSwitchCallBack;
import dji.midware.link.DJILinkType;
import dji.midware.sockets.P3.SwUdpService.SwUdpConnectListener;
import dji.midware.transfer.FileTransferFirmware;
import dji.midware.transfer.FirmTransferListener;
import dji.midware.util.RepeatDataBase;
import dji.publics.DJIObject.DJIObject;
import it.sauronsoftware.ftp4j.FTPClient;
import it.sauronsoftware.ftp4j.FTPDataTransferListener;
import it.sauronsoftware.ftp4j.FTPException;
import it.sauronsoftware.ftp4j.FTPIllegalReplyException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;

public class DJIUpUploadManager extends DJIObject implements SwUdpConnectListener {
    public interface LinkModeCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode arg1);

        void cOh();

        void onSuccess(Object arg1);
    }

    private final String TAG;
    private DJIUpgradeFileMethod fileMethod;
    private long fileOffset;
    private String filePath;
    private int iUa;
    private int iUb;
    private int iUc;
    private long iUe;
    private RandomAccessFile iUf;
    private DataCommonRequestUpgrade iUg;
    private DataCommonRequestReceiveData iUh;
    private DataCommonTranslateData iUi;
    private DataCommonTranslateComplete iUj;
    private byte[] iUk;
    private int iUr;
    DJIUpStatus iVG;
    private static final int iYA;
    private int iYB;
    private DJIUpgradeStateMachine iYk;
    private DataCommonGetPushUpgradeStatus iYl;
    private final String iYs;
    private boolean iYt;
    private FileTransferFirmware iYu;
    private static final long iYv;
    private DataCommonGetVersion iYw;
    private int iYx;
    private int iYy;
    private int iYz;
    private byte[] md5;
    private DJIUpgradeTranMethod tranMethod;

    public DJIUpUploadManager(DJIUpgradeStateMachine dJIUpgradeStateMachine0) {
    }

    static int Wwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static DataCommonTranslateData Wwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
        return dJIUpUploadManager0.cQc();
    }

    static void Wwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static DJIUpgradeTranMethod Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static DataCommonRequestUpgrade Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
        return dJIUpUploadManager0.iUg;
    }

    static DataCommonGetVersion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0, int v) {
    }

    private DJIUpStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpStatus dJIUpStatus0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkModeCallBack dJIUpUploadManager$LinkModeCallBack0) {

        class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.6 extends LinkModeSwitchCallBack {
            final LinkModeCallBack iUx;
            final DJIUpUploadManager iYC;
            final DJIUpDeviceType iYE;

            dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.6(DJIUpUploadManager dJIUpUploadManager0, DJIUpDeviceType dJIUpDeviceType0, LinkModeCallBack dJIUpUploadManager$LinkModeCallBack0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.link.DJILinkModeController$LinkModeSwitchCallBack
            public void onLinkModeChanging(LinkMode dataOsdGetPushSdrLinkMode$LinkMode0, LinkMode dataOsdGetPushSdrLinkMode$LinkMode1) {
            }

            @Override  // dji.midware.link.DJILinkModeController$LinkModeSwitchCallBack
            public void onLinkModeSwitchException() {
            }

            @Override  // dji.midware.link.DJILinkModeController$LinkModeSwitchCallBack
            public void onLinkModeSwitchTimeout(int v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0, int v) {
    }

    static DJIUpgradeFileMethod Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0, DJIUpgradeFileMethod dataCommonRequestUpgrade$DJIUpgradeFileMethod0) {
    }

    static DJIUpgradeTranMethod Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0, DJIUpgradeTranMethod dataCommonRequestUpgrade$DJIUpgradeTranMethod0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0, LinkModeCallBack dJIUpUploadManager$LinkModeCallBack0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpUploadManager dJIUpUploadManager0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeStep dataCameraGetPushUpgradeStatus$UpgradeStep0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0) {
        ++this.iUr;
        DJIUpConstants.LOGE(this.TAG, "upload retryFtpConnect " + this.iUr);
        try {
            if(fTPClient0.isConnected()) {
                fTPClient0.xi(true);
            }
        }
        catch(FTPException | FTPIllegalReplyException | IOException iOException0) {
            iOException0.printStackTrace();
        }
        if(this.iUr > 20) {
            this.cOe();
            return;
        }
        try {
            Thread.sleep(1000L);
        }
        catch(InterruptedException interruptedException0) {
            interruptedException0.printStackTrace();
        }
        this.cOc();
    }

    private void cNX() {
        this.iYw.setDeviceType(DeviceType.WHO);
        this.iYw.start(new DJIDataCallBack() {
            final DJIUpUploadManager iYC;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private void cNY() {
        this.fileMethod.reset();
        if(this.iVG.isUseMultiFile()) {
            this.fileMethod.isSupportMultiFile = true;
        }
        else {
            this.fileMethod.isSupportBigPackage = true;
        }
        boolean z = this.tranMethod.isSupportFTP;
        DJIUpConstants.LOGE(this.TAG, "requestReceiveData isSupportV1=" + this.tranMethod.isSupportV1 + " isSupportFTP=" + z);
        this.tranMethod.reset();
        if((z) && this.iVG.cPn() == DJIUpDeviceType.wm100ac && DJILinkDaemonService.getInstance().dyH() == DJILinkType.WIFI) {
            this.tranMethod.isSupportFTP = true;
        }
        else {
            this.tranMethod.isSupportV1 = true;
        }
        this.iUh.setDataLength(this.iUe);
        this.iUh.setTranMethod(this.tranMethod);
        this.iUh.setFileMethod(this.fileMethod);
        new RepeatDataBase(this.iUh, 3, 2000, new DJIDataCallBack() {
            final DJIUpUploadManager iYC;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }).start();
    }

    void cOa() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.7 implements DJIDataCallBack {
            final DJIUpUploadManager iYC;

            dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.7(DJIUpUploadManager dJIUpUploadManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean cOb() {
    }

    void cOc() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.8 implements FTPDataTransferListener {
            final FTPClient iUy;
            final DJIUpUploadManager iYC;

            dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.8(FTPClient fTPClient0) {
                DJIUpUploadManager.this = dJIUpUploadManager0;
                this.iUy = fTPClient0;
                super();
            }

            @Override  // it.sauronsoftware.ftp4j.FTPDataTransferListener
            public void Ft(int v) {
                DJIUpUploadManager.this.fileOffset += (long)v;
                if(DJIUpUploadManager.this.fileOffset % 0x100000L == 0L) {
                    DJIUpUploadManager.this.iYk.pr(false);
                }
                else if(DJIUpUploadManager.this.fileOffset >= DJIUpUploadManager.this.iUe) {
                    DJIUpUploadManager.this.iYk.pr(false);
                    return;
                }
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
        }

    }

    private void cOd() {
    }

    private void cOe() {
    }

    private void cPU() {
    }

    private void cPV() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.3 implements DJIDataCallBack {
            final DJIUpUploadManager iYC;

            dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.3(DJIUpUploadManager dJIUpUploadManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void cPW() {
    }

    private void cPX() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.5 extends LinkModeSwitchCallBack {
            final DJIUpUploadManager iYC;
            final DJIUpDeviceType iYE;

            dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.5(DJIUpUploadManager dJIUpUploadManager0, DJIUpDeviceType dJIUpDeviceType0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.link.DJILinkModeController$LinkModeSwitchCallBack
            public void onLinkModeChanging(LinkMode dataOsdGetPushSdrLinkMode$LinkMode0, LinkMode dataOsdGetPushSdrLinkMode$LinkMode1) {
            }

            @Override  // dji.midware.link.DJILinkModeController$LinkModeSwitchCallBack
            public void onLinkModeSwitchException() {
            }

            @Override  // dji.midware.link.DJILinkModeController$LinkModeSwitchCallBack
            public void onLinkModeSwitchTimeout(int v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void cPY() {
    }

    private void cPZ() {
    }

    private void cQa() {
        this.iUa = this.iUh.getReceiveDataLength();
        DJIUpConstants.LOGE(this.TAG, "packUnitLength = " + this.iUa);
        this.cOa();
    }

    private void cQb() {
    }

    private boolean cQc() {
    }

    private void cQd() {

        class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.9 implements DJIDataCallBack {
            final DJIUpUploadManager iYC;

            dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.9(DJIUpUploadManager dJIUpUploadManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean eP(List list0) {

        class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.1 implements FirmTransferListener {
            final DJIUpUploadManager iYC;

            dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.1(DJIUpUploadManager dJIUpUploadManager0) {
            }

            @Override  // dji.midware.transfer.FirmTransferListener
            public void Fx(int v) {
                DJIUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYC, "upload multi files success index =" + v);
            }

            @Override  // dji.midware.transfer.FirmTransferListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, File file0) {
            }

            @Override  // dji.midware.transfer.FirmTransferListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Ccode ccode0) {
                DJIUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYC, "upload multi files failed info=" + s + " code=" + ccode0);
                try {
                    DataBaseProcessor.getInstance().O(3000L);
                    DJIUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYC, "stop special send channel success");
                }
                catch(TimeoutException timeoutException0) {
                    try {
                        DJIUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYC, "stop special send channel timeout: " + timeoutException0.getMessage());
                    }
                    catch(Throwable throwable0) {
                        goto label_15;
                    }
                    DJIUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYC, "stop special send channel finally");
                    if(ccode0 == null) {
                        this.iYC.iYk.cQw();
                    }
                    else {
                        this.iYC.iYk.cOe();
                    }
                    goto label_28;
                }
                catch(Throwable throwable0) {
                label_15:
                    DJIUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYC, "stop special send channel finally");
                    if(ccode0 == null) {
                        this.iYC.iYk.cQw();
                    }
                    else {
                        this.iYC.iYk.cOe();
                    }
                    this.iYC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeStep.End);
                    throw throwable0;
                }
                DJIUpUploadManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iYC, "stop special send channel finally");
                if(ccode0 == null) {
                    this.iYC.iYk.cQw();
                }
                else {
                    this.iYC.iYk.cOe();
                }
            label_28:
                this.iYC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeStep.End);
            }

            @Override  // dji.midware.transfer.FirmTransferListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f, float f1) {

                class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.1.1 implements LinkModeCallBack {
                    final dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.1 iYD;

                    dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.1.1(dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.1 dJIUpUploadManager$10) {
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Ccode ccode0) {
                        this.iYD.iYC.iYk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ccode0);
                        this.iYD.iYC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeStep.End);
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void cOh() {
                    }

                    @Override  // dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager$LinkModeCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.midware.transfer.FirmTransferListener
            public void bX(int v, int v1) {
            }

            @Override  // dji.midware.transfer.FirmTransferListener
            public void cn(float f) {
            }

            @Override  // dji.midware.transfer.FirmTransferListener
            public void onUploadProgress(int v) {
            }
        }

    }

    public int getProgress() {
    }

    private void log(String s) {
    }

    @Override  // dji.midware.sockets.P3.SwUdpService$SwUdpConnectListener
    public void onConnect() {
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onCreate() {
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onDestroy() {
    }

    @Override  // dji.midware.sockets.P3.SwUdpService$SwUdpConnectListener
    public void onDisconnect() {
    }

    public boolean pp(boolean z) {
    }

    private void reset() {
        this.iUb = 0;
        this.iUc = 0;
        this.iUe = 0L;
        this.fileOffset = 0L;
        RandomAccessFile randomAccessFile0 = this.iUf;
        if(randomAccessFile0 != null) {
            try {
                randomAccessFile0.close();
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
        }
        this.iYu = null;
    }

    public void start() {
    }

    private boolean ty(String s) {
    }

    class dji.dbox.upgrade.p4.statemachine.DJIUpUploadManager.10 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

