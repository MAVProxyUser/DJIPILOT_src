package com.dji.industry.pilot.data.repository.impl;

import android.net.Uri;
import com.dji.industry.pilot.data.repository.BaseDataRepository;
import com.dji.industry.pilot.data.service.converter.FileResponseBody;
import com.dji.industry.pilot.data.service.converter.RetrofitCallback;
import com.dji.industry.pilot.domain.model.DownloadingModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.io.File;
import java.util.List;
import okhttp3.MultipartBody.Part;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

public class NetworkDataRepository extends BaseDataRepository {
    public static final int cRU;
    public static final String cRV;

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, RetrofitCallback retrofitCallback0) {
    }

    public static Part Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, ObservableEmitter observableEmitter0) {

        final class com.dji.industry.pilot.data.repository.impl.NetworkDataRepository.1 implements RetrofitCallback {
            final ObservableEmitter cBN;
            final DownloadingModel cPx;

            com.dji.industry.pilot.data.repository.impl.NetworkDataRepository.1(ObservableEmitter observableEmitter0, DownloadingModel downloadingModel0) {
            }

            @Override  // com.dji.industry.pilot.data.service.converter.RetrofitCallback
            public void onProgress(long v, long v1, boolean z) {
                if(!this.cBN.isDisposed()) {
                    this.cPx.QQOOOOOOO(v);
                    this.cPx.QQOOOOOOOO(v1);
                    this.cPx.cB(z);
                    DownloadingModel downloadingModel0 = this.cPx.apt();
                    this.cBN.onNext(downloadingModel0);
                }
            }
        }

    }

    public static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody0, String s) {
    }

    private static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileResponseBody fileResponseBody0, String s) {
    }

    public static Part Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, RetrofitCallback retrofitCallback0) {
    }

    public static Part Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, RetrofitCallback retrofitCallback0) {
    }

    public static MultipartBody Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, RetrofitCallback retrofitCallback0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody0, String s, ObservableEmitter observableEmitter0) throws Exception {

        final class com.dji.industry.pilot.data.repository.impl.NetworkDataRepository.2 implements RetrofitCallback {
            final ObservableEmitter cBN;
            final DownloadingModel cPx;
            final String cRW;

            com.dji.industry.pilot.data.repository.impl.NetworkDataRepository.2(ObservableEmitter observableEmitter0, DownloadingModel downloadingModel0, String s) {
            }

            @Override  // com.dji.industry.pilot.data.service.converter.RetrofitCallback
            public void onProgress(long v, long v1, boolean z) {
            }
        }

    }

    public static RequestBody fh(String s) {
    }

    public static void lambda$EXgIsSSX8xoJorluplpBdW9cXhM(ResponseBody responseBody0, String s, ObservableEmitter observableEmitter0) {
    }
}

