package com.dji.diagnostic.log.processor.upload;

import android.content.Context;
import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.upload.callback.CommonUploadCallback;
import com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback;
import com.dji.diagnostic.log.processor.upload.net.Api;
import com.dji.diagnostic.log.processor.upload.net.BaseResponseObserver;
import com.dji.diagnostic.log.processor.upload.net.model.BaseResponseModel;
import com.dji.diagnostic.log.processor.upload.net.model.UploadToken;
import com.dji.diagnostic.log.processor.upload.task.AliUploadTask;
import com.dji.diagnostic.log.processor.upload.task.UploadTask;
import com.google.gson.Gson;
import dji.common.error.DJIError;
import dji.log.DJILog;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import dji.thirdparty.okhttp3.MediaType;
import dji.thirdparty.okhttp3.RequestBody;
import java.io.File;
import java.util.HashMap;
import java.util.List;

public class LogUploaderImpl implements LogUploader, CommonUploadCallback {
    class ErrorResultFunc implements Function {
        final LogUploaderImpl bZB;

        private ErrorResultFunc(LogUploaderImpl logUploaderImpl0) {
        }

        ErrorResultFunc(LogUploaderImpl logUploaderImpl0, com.dji.diagnostic.log.processor.upload.LogUploaderImpl.1 logUploaderImpl$10) {
        }

        public Observable Wwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    class ServerResultFunc implements Function {
        final LogUploaderImpl bZB;

        private ServerResultFunc(LogUploaderImpl logUploaderImpl0) {
        }

        ServerResultFunc(LogUploaderImpl logUploaderImpl0, com.dji.diagnostic.log.processor.upload.LogUploaderImpl.1 logUploaderImpl$10) {
        }

        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseResponseModel baseResponseModel0) throws Exception {
            if(baseResponseModel0.isSuccess()) {
                return baseResponseModel0.data;
            }
            throw new Exception("" + baseResponseModel0.getCode() + baseResponseModel0.getMsg());
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BaseResponseModel)object0));
        }
    }

    private final String TAG;
    private LogUploadCallback bZu;
    private UploadTaskManager bZv;
    private MediaType bZw;
    private Api bZx;
    private UploadToken bZy;
    private String bZz;
    private Context context;

    public LogUploaderImpl(Context context0) {
        this.TAG = "LogUploaderImpl";
        this.bZw = MediaType.parse("application/json; charset=utf-8");
        this.context = context0;
    }

    @Override  // com.dji.diagnostic.log.processor.upload.LogUploader
    public void OT() {
    }

    private UploadTaskManager OU() {
    }

    private void OV() {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.CommonUploadCallback
    public void OW() {
    }

    private void OX() {
    }

    private void OY() {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.CommonUploadCallback
    public void Uuuuuuuu(int v, int v1) {
        LogUploadCallback logUploadCallback0 = this.bZu;
        if(logUploadCallback0 != null) {
            logUploadCallback0.Uuuuuuuu(v, v1);
        }
    }

    @Override  // com.dji.diagnostic.log.processor.upload.LogUploader
    public void Wwwwwwwww(File file0) {
    }

    private static BaseResponseModel Wwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
        return new BaseResponseModel();
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.CommonUploadCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    static LogUploadCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploaderImpl logUploaderImpl0) {
        return logUploaderImpl0.bZu;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, List list0) {

        class com.dji.diagnostic.log.processor.upload.LogUploaderImpl.1 extends BaseResponseObserver {
            final LogProcessModel bYk;
            final List bZA;
            final LogUploaderImpl bZB;

            com.dji.diagnostic.log.processor.upload.LogUploaderImpl.1(LogUploaderImpl logUploaderImpl0, LogProcessModel logProcessModel0, List list0) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.net.BaseResponseObserver
            public void Illlllll(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((UploadToken)object0));
            }

            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadToken uploadToken0) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.net.BaseResponseObserver
            public void cc(String s) {
            }
        }

    }

    static UploadTaskManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploaderImpl logUploaderImpl0) {
    }

    static UploadToken Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploaderImpl logUploaderImpl0, UploadToken uploadToken0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, BaseResponseModel baseResponseModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AliUploadTask aliUploadTask0) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("info", s.substring(s.indexOf("?") + 6, s.indexOf("&")));
        hashMap0.put("filename", aliUploadTask0.getFile().getName());
        hashMap0.put("size", Long.valueOf(aliUploadTask0.getFile().length()));
        String s1 = new Gson().toJson(hashMap0);
        RequestBody requestBody0 = RequestBody.create(this.bZw, s1);
        this.bZx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestBody0).map(new ServerResultFunc(this, null)).onErrorResumeNext(new ErrorResultFunc(this, null)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new BaseResponseObserver() {
            final LogUploaderImpl bZB;

            {
                LogUploaderImpl.this = logUploaderImpl0;
                super();
            }

            @Override  // com.dji.diagnostic.log.processor.upload.net.BaseResponseObserver
            public void Illlllll(Object object0) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.net.BaseResponseObserver
            public void cc(String s) {
                DJILog.d("LogUploaderImpl", "postUploadCallbackToAli failed", new Object[0]);
            }
        });
    }

    @Override  // com.dji.diagnostic.log.processor.upload.LogUploader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, List list0) {
        this.OU().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logProcessModel0, list0);
        this.bZz = logProcessModel0.Ol();
    }

    @Override  // com.dji.diagnostic.log.processor.upload.LogUploader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadCallback logUploadCallback0) {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.CommonUploadCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.CommonUploadCallback
    public void fk(int v) {
    }

    private void fl(int v) {
    }

    public static void lambda$6VV7J8zzrracTzoU39LhyddsVfw(LogUploaderImpl logUploaderImpl0, int v, BaseResponseModel baseResponseModel0) {
    }

    public static void lambda$ByTov-3wOQtffOebtZlXrClRKV4(LogUploaderImpl logUploaderImpl0) {
    }

    public static BaseResponseModel lambda$GjvOIAoT5U21hbBVCHsYXKJ83HA(Throwable throwable0) {
    }
}

