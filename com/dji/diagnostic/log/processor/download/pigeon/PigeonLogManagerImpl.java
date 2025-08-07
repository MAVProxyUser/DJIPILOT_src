package com.dji.diagnostic.log.processor.download.pigeon;

import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener;
import com.dji.diagnostic.log.processor.download.callback.ManagerCallback;
import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import com.dji.diagnostic.log.processor.download.task.FTPDownloadTask;
import com.dji.diagnostic.util.FTPUtil;
import dji.common.error.DJIError;
import dji.common.log.LogCmdReceiver;
import dji.common.log.LogExportSelect;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.thirdparty.io.reactivex.SingleEmitter;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class PigeonLogManagerImpl implements DownloadTaskProgressListener, PigeonLogManager {
    private final String TAG;
    private ManagerCallback bYL;
    private volatile Map bYT;
    private static final String bYU;
    private String bYV;
    private File bYW;
    private int bYX;
    private int bYY;
    private LogProcessModel bYi;
    private ExecutorService executorService;
    private int maxRequests;
    private final Deque readyAsyncCalls;
    private final Deque runningAsyncCalls;

    public PigeonLogManagerImpl() {
        this.TAG = "PigeonLogManagerImpl";
        this.bYT = new HashMap();
        this.maxRequests = 1;
        this.readyAsyncCalls = new ArrayDeque();
        this.runningAsyncCalls = new ArrayDeque();
    }

    private List Kkkkkkkkkkkk(List list0) throws Exception {
    }

    private List Kkkkkkkkkkkkk(List list0) {
    }

    private void OO() {
    }

    private void OP() {
    }

    private FTPUtil Og() throws IOException {
    }

    @Override  // com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManager
    public void Ox() {
    }

    private List Wwwwwwwwwwwwwwwwwwwww(int v, String s) throws Exception {
    }

    private List Wwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPDownloadTask fTPDownloadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPDownloadTask fTPDownloadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, long v) {
        int v2;
        synchronized(this) {
            int v1 = 0;
            if(this.bYY == 0) {
                return 0;
            }
            if(downloadTask0.OR() == 0L) {
            label_9:
                v2 = 100;
            }
            else {
                v2 = (int)(((double)v) * 100.0 / ((double)downloadTask0.OR()));
                if(v2 <= 100) {
                    goto label_12;
                }
                goto label_9;
            }
        label_12:
            this.bYT.put(downloadTask0.OS(), Integer.valueOf(v2));
            for(Object object0: this.bYT.values()) {
                v1 += (int)(((Integer)object0));
            }
            int v3 = v1 / this.bYY;
            if(v3 > 100) {
                v3 = 100;
            }
            return v3;
        }
    }

    static ManagerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PigeonLogManagerImpl pigeonLogManagerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, LogCmdReceiver logCmdReceiver0) {

        class com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManagerImpl.1 implements DJIActionCallback {
            final LogProcessModel bYZ;
            final LogCmdReceiver bZa;
            final PigeonLogManagerImpl bZb;

            com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManagerImpl.1(PigeonLogManagerImpl pigeonLogManagerImpl0, LogProcessModel logProcessModel0, LogCmdReceiver logCmdReceiver0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PigeonLogManagerImpl pigeonLogManagerImpl0, FTPDownloadTask fTPDownloadTask0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PigeonLogManagerImpl pigeonLogManagerImpl0, String s, LogProcessModel logProcessModel0, LogCmdReceiver logCmdReceiver0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, LogProcessModel logProcessModel0, LogCmdReceiver logCmdReceiver0, int v) {

        class com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManagerImpl.2 implements SingleObserver {
            final PigeonLogManagerImpl bZb;

            com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManagerImpl.2(PigeonLogManagerImpl pigeonLogManagerImpl0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
                for(Object object0: list0) {
                    PigeonLogManagerImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bZb, ((FTPDownloadTask)object0));
                }
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, LogExportSelect logExportSelect0, SingleEmitter singleEmitter0) throws Exception {

        class com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManagerImpl.3 implements DJIActionCallback {
            final SingleEmitter bXD;
            final PigeonLogManagerImpl bZb;
            final String val$filePath;

            com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManagerImpl.3(String s, SingleEmitter singleEmitter0) {
                PigeonLogManagerImpl.this = pigeonLogManagerImpl0;
                this.val$filePath = s;
                this.bXD = singleEmitter0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                this.bXD.onSuccess(this.val$filePath + "/" + "list.json");
            }
        }

    }

    @Override  // com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, ManagerCallback managerCallback0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, int v) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, long v) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, long v, DJIError dJIError0) {
    }

    private ExecutorService executorService() {
    }

    private void fi(int v) {
        ManagerCallback managerCallback0 = this.bYL;
        if(managerCallback0 != null) {
            managerCallback0.Wwwwwwwwwww("PigeonLogManagerImpl", v);
        }
    }

    private void finished(Deque deque0, Object object0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManager
    public String getTag() {
    }

    public static List lambda$HvQ6KKd0ubJZC5OuJvPJKFP8loQ(PigeonLogManagerImpl pigeonLogManagerImpl0, int v, String s) {
    }

    public static void lambda$Q9jguzIExMZDDqmx9RlpgWU5d6M(PigeonLogManagerImpl pigeonLogManagerImpl0) {
    }

    public static void lambda$Um22x0An8NVqdU0jEtT6DS9xThM(PigeonLogManagerImpl pigeonLogManagerImpl0, int v) {
    }

    public static void lambda$ebdImjJ6lr7VnA1-NrhL8JZtSzE(PigeonLogManagerImpl pigeonLogManagerImpl0, String s, LogExportSelect logExportSelect0, SingleEmitter singleEmitter0) {
    }

    public static List lambda$rSiVWdWVWkEIcxD3upzJzWV-8XI(PigeonLogManagerImpl pigeonLogManagerImpl0, List list0) {
    }

    private void promoteCalls() {
    }
}

