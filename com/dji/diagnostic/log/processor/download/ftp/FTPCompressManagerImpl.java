package com.dji.diagnostic.log.processor.download.ftp;

import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.download.callback.FTPCompressProgressCallback;
import com.dji.diagnostic.util.DiagnosticUtil;
import dji.common.error.DJIDiagnosticError;
import dji.common.error.DJIError;
import dji.common.log.LogCmdReceiver;
import dji.common.log.LogCompressFileModel;
import dji.common.log.LogExportSelect;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableEmitter;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;

public class FTPCompressManagerImpl implements FTPCompressManager {
    private static final String TAG;
    private String bXX;
    private int bXn;
    private volatile int bXo;
    private Map bYA;
    private Map bYB;
    private DJIParamAccessListener bYC;
    private FTPCompressProgressCallback bYy;
    private List bYz;

    private void Kkkkkkkkkkkkkk(List list0) {

        class com.dji.diagnostic.log.processor.download.ftp.FTPCompressManagerImpl.1 implements Observer {
            final FTPCompressManagerImpl bYD;

            com.dji.diagnostic.log.processor.download.ftp.FTPCompressManagerImpl.1(FTPCompressManagerImpl fTPCompressManagerImpl0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPCompressManager
    public void OL() {
        this.bYy = null;
        List list0 = this.bYz;
        if(list0 == null) {
            return;
        }
        for(Object object0: list0) {
            LogCmdReceiver logCmdReceiver0 = (LogCmdReceiver)object0;
            if(!DiagnosticUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logCmdReceiver0)) {
                continue;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logCmdReceiver0);
        }
    }

    private boolean Oh() {
        synchronized(this) {
            boolean z = true;
            ++this.bXo;
            if(this.bXo < this.bXn) {
                z = false;
            }
            return z;
        }
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.diagnostic.log.processor.download.ftp.FTPCompressManagerImpl.3 implements DJIActionCallback {
            final LogExportSelect bXC;
            final FTPCompressManagerImpl bYD;
            final CompletableEmitter bYE;

            com.dji.diagnostic.log.processor.download.ftp.FTPCompressManagerImpl.3(FTPCompressManagerImpl fTPCompressManagerImpl0, CompletableEmitter completableEmitter0, LogExportSelect logExportSelect0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.diagnostic.log.processor.download.ftp.FTPCompressManagerImpl.2 implements DJIActionCallback {
            final LogExportSelect bXC;
            final FTPCompressManagerImpl bYD;
            final CompletableEmitter bYE;

            com.dji.diagnostic.log.processor.download.ftp.FTPCompressManagerImpl.2(FTPCompressManagerImpl fTPCompressManagerImpl0, CompletableEmitter completableEmitter0, LogExportSelect logExportSelect0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                DJILog.e("FTPCompressManagerImpl", "sendCompressCmdToE1EonFails:2 " + this.bXC.getLogCmdReceiver().getReceiverName() + "|" + dJIError0.getErrorCode(), new Object[0]);
                if(dJIError0.getErrorCode() == Ccode.SELECT_INVALID.relValue() && !FTPCompressManagerImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bYD)) {
                    this.bYE.onComplete();
                    return;
                }
                if(dJIError0.getErrorCode() == DJIDiagnosticError.EXPORT_SELECT_INPROCESS.getErrorCode()) {
                    this.bYE.onComplete();
                    return;
                }
                Throwable throwable0 = DJIDiagnosticError.getThrowable(dJIError0.getErrorCode());
                this.bYE.onError(throwable0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPCompressManagerImpl fTPCompressManagerImpl0) {
        return fTPCompressManagerImpl0.Oh();
    }

    static FTPCompressProgressCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPCompressManagerImpl fTPCompressManagerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0) {

        class com.dji.diagnostic.log.processor.download.ftp.FTPCompressManagerImpl.4 implements DJIActionCallback {
            final FTPCompressManagerImpl bYD;
            final LogCmdReceiver bYF;

            com.dji.diagnostic.log.processor.download.ftp.FTPCompressManagerImpl.4(LogCmdReceiver logCmdReceiver0) {
                FTPCompressManagerImpl.this = fTPCompressManagerImpl0;
                this.bYF = logCmdReceiver0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0, String s, LogCompressFileModel logCompressFileModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPCompressManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, FTPCompressProgressCallback fTPCompressProgressCallback0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPCompressManager
    public void destroy() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bYC);
    }

    public static void lambda$5SjdSfgVpipADfFR9yoleBkSVBc(FTPCompressManagerImpl fTPCompressManagerImpl0, LogExportSelect logExportSelect0, CompletableEmitter completableEmitter0) {
    }

    public static ObservableSource lambda$DixhC2-yd28vMw7gEYEFr9qC5NU(FTPCompressManagerImpl fTPCompressManagerImpl0, LogExportSelect logExportSelect0) {
    }

    public static void lambda$gvakqQIv0c0rzFDp4dvRARIUizI(FTPCompressManagerImpl fTPCompressManagerImpl0, LogExportSelect logExportSelect0, CompletableEmitter completableEmitter0) {
    }

    public void lambda$new$0$FTPCompressManagerImpl(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }
}

