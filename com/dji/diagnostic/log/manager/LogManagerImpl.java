package com.dji.diagnostic.log.manager;

import android.content.Context;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.diagnostic.log.manager.callback.LogHistoryCallback;
import com.dji.diagnostic.log.manager.callback.LogInfoListCallback;
import com.dji.diagnostic.log.manager.callback.LogSizeCallback;
import com.dji.diagnostic.log.manager.model.FTPInfoJsonModel.FTPInfoJsonCommonModel;
import com.dji.diagnostic.log.manager.model.FTPInfoJsonModel.FTPInfoJsonHMSErrorModel;
import com.dji.diagnostic.log.manager.model.FTPInfoJsonModel.FTPInfoJsonLogModel;
import com.dji.diagnostic.log.manager.model.FTPInfoJsonModel;
import com.dji.diagnostic.log.manager.model.FTPSortiePathModel;
import com.dji.diagnostic.log.manager.model.HMSErrorInfo;
import com.dji.diagnostic.log.manager.model.HMSWarningLevel;
import com.dji.diagnostic.log.manager.model.LogInformation;
import com.dji.diagnostic.util.DiagnosticUtil;
import com.dji.diagnostic.util.FTPUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import dji.common.error.DJIDiagnosticError;
import dji.common.error.DJIError;
import dji.common.log.LogCmdReceiver;
import dji.common.log.LogExportSelect;
import dji.common.log.LogPushInfoRequest;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataCommonGetPushLogInfoRequest;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.io.reactivex.CompletableEmitter;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableEmitter;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.SingleEmitter;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.Semaphore;

public class LogManagerImpl implements LogManager {
    private static final String TAG;
    private static final String bXl;
    private static final String bXm;
    private int bXn;
    private volatile int bXo;
    private LogInfoListCallback bXp;
    private Disposable bXq;
    private Disposable bXr;
    private int bXs;
    private final Semaphore bXt;
    private String logPath;

    @Override  // com.dji.diagnostic.log.manager.LogManager
    public void Illl(Context context0) {
    }

    private List Kkkkkkkkkkkkkkkkkkkk(List list0) {
    }

    @Override  // com.dji.diagnostic.log.manager.LogManager
    public void Of() {
    }

    private FTPUtil Og() throws IOException {
    }

    private boolean Oh() {
    }

    private long Wwwwwwwwwww(File file0) {
    }

    private ObservableSource Wwwwwwwwwwww(String s, int v) {
    }

    private ObservableSource Wwwwwwwwwwwww(String s, int v) {
        return Observable.just(s).map(new -..Lambda.LogManagerImpl.XRban8C1TsgrH1xTq3nrt6d-OIo(this, v, s)).onErrorReturn(new -..Lambda.LogManagerImpl.76YmusU6sR3HwEbLX6l3hrw9QnU(this, s));
    }

    private ObservableSource Wwwwwwwwwwwwww(String s, int v) {
    }

    private ObservableSource Wwwwwwwwwwwwwww(String s, int v) {
    }

    private static Map Wwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
        return new HashMap();
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0) {
    }

    private FTPInfoJsonModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Throwable throwable0) throws Exception {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0) {
    }

    private FTPInfoJsonModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, String s1) throws Exception {
    }

    private FTPInfoJsonModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Throwable throwable0) throws Exception {
    }

    private FTPInfoJsonModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, String s1) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int[] arr_v, String s) throws Exception {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0, Disposable disposable0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPInfoJsonModel fTPInfoJsonModel0) {
    }

    static LogInfoListCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0) {
    }

    static LogInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0, FTPInfoJsonModel fTPInfoJsonModel0) {
    }

    private LogInformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPInfoJsonModel fTPInfoJsonModel0) {
        int v3;
        int v2;
        LogInformation logInformation0 = new LogInformation();
        logInformation0.logName = fTPInfoJsonModel0.fileName;
        logInformation0.infoIdx = fTPInfoJsonModel0.infoIdx;
        logInformation0.slaveAddress = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fTPInfoJsonModel0);
        long v1 = 0L;
        if(fTPInfoJsonModel0.bXH == null) {
            v2 = 0;
            v3 = 0;
        }
        else {
            logInformation0.time = fTPInfoJsonModel0.bXH.time;
            try {
                v2 = (int)Integer.valueOf(fTPInfoJsonModel0.bXH.bXO);
            }
            catch(NumberFormatException unused_ex) {
                v2 = 0;
            }
            try {
                if(fTPInfoJsonModel0.bXH.bXP != null) {
                    v3 = Double.valueOf(fTPInfoJsonModel0.bXH.bXP).intValue();
                    goto label_17;
                }
            }
            catch(NumberFormatException unused_ex) {
            }
            v3 = 0;
            try {
            label_17:
                v1 = (long)Long.valueOf(fTPInfoJsonModel0.bXH.bXN);
            }
            catch(NumberFormatException unused_ex) {
            }
        }
        logInformation0.flightTimeStamp = v1;
        logInformation0.flightCounts = v2;
        logInformation0.flightDuration = v3;
        if(fTPInfoJsonModel0.bXJ != null) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: fTPInfoJsonModel0.bXJ) {
                HMSErrorInfo hMSErrorInfo0 = new HMSErrorInfo();
                hMSErrorInfo0.timestamp = ((FTPInfoJsonHMSErrorModel)object0).timestamp;
                hMSErrorInfo0.alarmId = ((FTPInfoJsonHMSErrorModel)object0).alarmId;
                hMSErrorInfo0.index = ((FTPInfoJsonHMSErrorModel)object0).index;
                hMSErrorInfo0.bXS = HMSWarningLevel.find(((FTPInfoJsonHMSErrorModel)object0).level);
                hMSErrorInfo0.bXF = ((FTPInfoJsonHMSErrorModel)object0).bXF;
                arrayList0.add(hMSErrorInfo0);
            }
            logInformation0.hmsErrors = arrayList0;
        }
        if(fTPInfoJsonModel0.bXI != null) {
            int v4 = fTPInfoJsonModel0.bXI.size();
            for(int v = 0; v < v4; ++v) {
                FTPSortiePathModel fTPSortiePathModel0 = ((FTPInfoJsonLogModel)fTPInfoJsonModel0.bXI.get(v)).bXR;
                if(fTPSortiePathModel0 != null) {
                    if(fTPSortiePathModel0._3399LogPath != null) {
                        logInformation0._3399LogPath = fTPSortiePathModel0._3399LogPath;
                    }
                    if(fTPSortiePathModel0.appLogPath != null) {
                        logInformation0.appLogPath = fTPSortiePathModel0.appLogPath;
                    }
                }
            }
        }
        return logInformation0;
    }

    private FTPUtil Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, String s2) throws IOException {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0, List list0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, LogExportSelect logExportSelect0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int[] arr_v, String s) throws Exception {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0, Disposable disposable0) {
    }

    private static Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) throws Exception {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, File file0) throws IOException {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPInfoJsonCommonModel fTPInfoJsonModel$FTPInfoJsonCommonModel0) throws IllegalArgumentException {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl logManagerImpl0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0, CompletableEmitter completableEmitter0) throws Exception {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("OpenFTPPort", new DJIActionCallback(completableEmitter0, logExportSelect0) {
            final CompletableEmitter bXB;
            final LogExportSelect bXC;
            final LogManagerImpl bXw;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{logExportSelect0.getLogCmdReceiver()});
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0, SingleEmitter singleEmitter0) throws Exception {

        class com.dji.diagnostic.log.manager.LogManagerImpl.5 implements DJIActionCallback {
            final LogExportSelect bXC;
            final SingleEmitter bXD;
            final LogManagerImpl bXw;

            com.dji.diagnostic.log.manager.LogManagerImpl.5(LogManagerImpl logManagerImpl0, LogExportSelect logExportSelect0, SingleEmitter singleEmitter0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportSelect logExportSelect0, List list0, ObservableEmitter observableEmitter0) throws Exception {
        HashMap hashMap0 = new HashMap();
        for(Object object0: DiagnosticUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logExportSelect0.getLogCmdReceiver(), list0).entrySet()) {
            hashMap0.put(((String)((Map.Entry)object0).getKey()), Long.valueOf(this.Wwwwwwwwwww(new File(((String)((Map.Entry)object0).getValue())))));
        }
        observableEmitter0.onNext(hashMap0);
        observableEmitter0.onComplete();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogPushInfoRequest logPushInfoRequest0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogPushInfoRequest logPushInfoRequest0, SingleEmitter singleEmitter0) throws Exception {

        class com.dji.diagnostic.log.manager.LogManagerImpl.9 implements DJIActionCallback {
            final SingleEmitter bXD;
            final LogManagerImpl bXw;

            com.dji.diagnostic.log.manager.LogManagerImpl.9(SingleEmitter singleEmitter0) {
                LogManagerImpl.this = logManagerImpl0;
                this.bXD = singleEmitter0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                DJILog.e("LogManagerImpl", "pushLogInfoRequest:onSuccess " + ((DataCommonGetPushLogInfoRequest)object0).getRetCode(), new Object[0]);
                this.bXD.onSuccess(Boolean.valueOf(true));
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.diagnostic.log.manager.LogManagerImpl.7 implements DJIGetCallback {
            final LogManagerImpl bXw;
            final ObservableEmitter bXy;

            com.dji.diagnostic.log.manager.LogManagerImpl.7(LogManagerImpl logManagerImpl0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                Throwable throwable0 = DJIDiagnosticError.getThrowable(dJIError0.getErrorCode());
                this.bXy.onError(throwable0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, boolean z, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.diagnostic.log.manager.LogManagerImpl.2 implements DJIActionCallback {
            final boolean bXv;
            final LogManagerImpl bXw;
            final int[] bXx;
            final ObservableEmitter bXy;

            com.dji.diagnostic.log.manager.LogManagerImpl.2(LogManagerImpl logManagerImpl0, int[] arr_v, boolean z, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                DJILog.logWriteD("send v1", "0xEA cmd=1 :" + dJIError0.getErrorCode(), LogManagerImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bXw));
                Throwable throwable0 = DJIDiagnosticError.getThrowable(dJIError0.getErrorCode());
                this.bXy.onError(throwable0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // com.dji.diagnostic.log.manager.LogManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogHistoryCallback logHistoryCallback0) {

        class com.dji.diagnostic.log.manager.LogManagerImpl.6 implements Observer {
            final LogHistoryCallback bXE;
            final LogManagerImpl bXw;
            List list;

            com.dji.diagnostic.log.manager.LogManagerImpl.6(LogHistoryCallback logHistoryCallback0) {
                LogManagerImpl.this = logManagerImpl0;
                this.bXE = logHistoryCallback0;
                super();
                this.list = new LinkedList();
            }

            public void Kkkkkkkkkkkkkkkkkkk(List list0) {
                if(list0 == null) {
                    this.bXE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDiagnosticError.GET_INFO_LIST_FAILED);
                    return;
                }
                this.list.addAll(LogManagerImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagerImpl.this, list0));
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onError(Throwable throwable0) {
                DJIDiagnosticError dJIDiagnosticError0 = DJIDiagnosticError.getError(throwable0);
                this.bXE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIDiagnosticError0);
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    @Override  // com.dji.diagnostic.log.manager.LogManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogInfoListCallback logInfoListCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logInfoListCallback0, true);
    }

    @Override  // com.dji.diagnostic.log.manager.LogManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogInfoListCallback logInfoListCallback0, boolean z) {

        class com.dji.diagnostic.log.manager.LogManagerImpl.1 implements Observer {
            final LinkedList bXu;
            final boolean bXv;
            final LogManagerImpl bXw;
            int count;

            com.dji.diagnostic.log.manager.LogManagerImpl.1(LinkedList linkedList0, boolean z) {
                LogManagerImpl.this = logManagerImpl0;
                this.bXu = linkedList0;
                this.bXv = z;
                super();
                this.count = 0;
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPInfoJsonModel fTPInfoJsonModel0) {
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

    @Override  // com.dji.diagnostic.log.manager.LogManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, FAQModel fAQModel0, List list0, LogSizeCallback logSizeCallback0) {
        List list1 = fAQModel0.action;
        List list2 = DiagnosticUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticUtil.Kkkkkkkkkkk(fAQModel0.action), z, z1);
        ArrayList arrayList0 = new ArrayList();
        this.bXn = 0;
        this.bXo = 0;
        for(Object object0: list2) {
            LogExportSelect logExportSelect0 = DiagnosticUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LogCmdReceiver)object0), 0, list1, list0);
            if(logExportSelect0.isNeedSendCmdToE1E()) {
                ++this.bXn;
            }
            arrayList0.add(logExportSelect0);
        }
        Observable.fromIterable(arrayList0).concatMap(new -..Lambda.LogManagerImpl.ROcG7vWL2B8yk3oZKVroCG1_7Ek(this, list0)).subscribe(new Observer(logSizeCallback0) {
            final LogSizeCallback bXA;
            final LogManagerImpl bXw;
            HashMap bXz;

            public void Wwwwwwwwwwwwwwwwwwwwwww(Map map0) {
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
        });
    }

    private LinkedList bQ(String s) throws Exception {
        LinkedList linkedList0 = new LinkedList();
        try {
            FTPUtil fTPUtil0 = this.Og();
            String s1 = fTPUtil0.ci(s);
            fTPUtil0.Pi();
            Type type0 = new TypeToken() {
                final LogManagerImpl bXw;

                {
                    LogManagerImpl.this = logManagerImpl0;
                    super();
                }
            }.getType();
            return (LinkedList)new Gson().fromJson(s1, type0);
        }
        catch(IOException iOException0) {
            Exceptions.propagate(iOException0);
            return linkedList0;
        }
    }

    public static Publisher lambda$2VAcXwoBzu0QsNbyyBKDwRtWyYw(Flowable flowable0) {
    }

    public static void lambda$3JKwqgOE1M_m132QymUW3qHPghU(LogManagerImpl logManagerImpl0, LogExportSelect logExportSelect0, List list0, ObservableEmitter observableEmitter0) {
    }

    public static FTPInfoJsonModel lambda$76YmusU6sR3HwEbLX6l3hrw9QnU(LogManagerImpl logManagerImpl0, String s, Throwable throwable0) {
        return logManagerImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, throwable0);
    }

    public static Publisher lambda$G3Bh7BX0cdK3p2_5X2dGjNwyjZA(Throwable throwable0) {
    }

    public static ObservableSource lambda$HZl8PxDHMZrei0H6w9kAIQgQJOA(LogManagerImpl logManagerImpl0, boolean z, int[] arr_v, String s) {
    }

    public static ObservableSource lambda$ROcG7vWL2B8yk3oZKVroCG1_7Ek(LogManagerImpl logManagerImpl0, List list0, LogExportSelect logExportSelect0) {
    }

    public static void lambda$SuL3nTxAdJd5_--Sjo4xQoD-uyY(LogManagerImpl logManagerImpl0, LogPushInfoRequest logPushInfoRequest0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$WyKdfH3swX2oYSB2Jla2c8RbyfM(LogManagerImpl logManagerImpl0, LogExportSelect logExportSelect0, SingleEmitter singleEmitter0) {
        logManagerImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logExportSelect0, singleEmitter0);
    }

    public static FTPInfoJsonModel lambda$XRban8C1TsgrH1xTq3nrt6d-OIo(LogManagerImpl logManagerImpl0, int v, String s, String s1) {
    }

    public static FTPInfoJsonModel lambda$Y4nCHE7gTnlJYNQcNk1O6qdMclg(LogManagerImpl logManagerImpl0, int v, String s, String s1) {
    }

    public static ObservableSource lambda$b6u55RsJqMR2uWixTfxmoL1cg8Q(LogManagerImpl logManagerImpl0, boolean z, int[] arr_v, String s) {
    }

    public static FTPInfoJsonModel lambda$f2O6BM_gT2XEErSLkACkttDQxFI(LogManagerImpl logManagerImpl0, String s, Throwable throwable0) {
    }

    public static void lambda$qiGOhr8nkI3u4ktxPmGlyM9cAEA(LogManagerImpl logManagerImpl0, ObservableEmitter observableEmitter0) {
    }

    public static Map lambda$y-aYeF2tgmWPXJOHycbr6mkVPhw(Throwable throwable0) {
        return LogManagerImpl.Wwwwwwwwwwwwwwwwwwwwwwww(throwable0);
    }
}

