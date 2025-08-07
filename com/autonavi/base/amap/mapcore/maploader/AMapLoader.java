package com.autonavi.base.amap.mapcore.maploader;

import android.content.Context;
import com.amap.api.mapcore.util.dp;
import com.amap.api.mapcore.util.if.a;
import com.amap.api.mapcore.util.if;
import com.autonavi.base.ae.gmap.GLMapEngine;
import java.util.Map;

public class AMapLoader implements a {
    public static class ADataRequestParam {
        public byte[] enCodeString;
        public long handler;
        public int nCompress;
        public int nRequestType;
        public String requestBaseUrl;
        public String requestUrl;

    }

    public static class AMapGridDownloadRequest extends dp {
        private final Context mContext;
        private byte[] postEntityBytes;
        private String sUrl;
        private String userAgent;

        public AMapGridDownloadRequest(Context context0, String s, String s1) {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public byte[] getEntityBytes() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getIPV6URL() {
        }

        @Override  // com.amap.api.mapcore.util.dp
        public Map getParams() {
        }

        @Override  // com.amap.api.mapcore.util.dp
        public Map getRequestHead() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public String getURL() {
        }

        @Override  // com.amap.api.mapcore.util.ii
        public boolean isSupportIPV6() {
        }

        public void setPostEntityBytes(byte[] arr_b) {
        }
    }

    private static final int GET_METHOD;
    private static final String NETWORK_RESPONSE_CODE_STRING;
    private if downloadManager;
    private volatile boolean isCanceled;
    public boolean isFinish;
    ADataRequestParam mDataRequestParam;
    private static String mDiu;
    private int mEngineID;
    GLMapEngine mGLMapEngine;
    private boolean mRequestCancel;

    public AMapLoader(int v, GLMapEngine gLMapEngine0, ADataRequestParam aMapLoader$ADataRequestParam0) {
    }

    public void doCancel() {
    }

    public void doRequest() {
        if(this.mRequestCancel) {
            return;
        }
        String s = this.mDataRequestParam.requestBaseUrl;
        String s1 = this.mDataRequestParam.requestUrl;
        if(!s.endsWith("?")) {
            s = s + "?";
        }
        String s2 = this.getRequestParams(s1.replaceAll(";", "%3B"), s != null && (s.contains("http://m5.amap.com/")), this.mDataRequestParam.nRequestType);
        StringBuffer stringBuffer0 = new StringBuffer();
        if(this.mDataRequestParam.nRequestType == 0) {
            stringBuffer0.append(s2);
            stringBuffer0.append("&csid=4edba0ab-fade-49e7-be81-f38bd9805e6e");
        }
        else {
            stringBuffer0.append("csid=3115fb42-d2aa-4b03-aa97-e92e5c795b93");
        }
        try {
            AMapGridDownloadRequest aMapLoader$AMapGridDownloadRequest0 = new AMapGridDownloadRequest(this.mGLMapEngine.getContext(), s + this.generateQueryString(this.mGLMapEngine.getContext(), stringBuffer0.toString()), this.mGLMapEngine.getUserAgent());
            aMapLoader$AMapGridDownloadRequest0.setConnectionTimeout(30000);
            aMapLoader$AMapGridDownloadRequest0.setSoTimeout(30000);
            if(this.mDataRequestParam.nRequestType != 0) {
                aMapLoader$AMapGridDownloadRequest0.setPostEntityBytes(s2.getBytes("UTF-8"));
            }
            this.downloadManager = new if(aMapLoader$AMapGridDownloadRequest0, 0L, -1L, false);
            this.downloadManager.a(this);
        }
        catch(Throwable throwable0) {
            try {
                this.onException(throwable0);
            }
            catch(Throwable throwable1) {
                this.doCancel();
                throw throwable1;
            }
        }
        this.doCancel();
    }

    private String generateQueryString(Context context0, String s) {
    }

    public String getDeviceId(Context context0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    private String getEncodeRequestParams(String s) {
    }

    protected String getRequestParams(String s, boolean z, int v) {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onDownload(byte[] arr_b, long v) {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onException(Throwable throwable0) {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onFinish() {
    }

    @Override  // com.amap.api.mapcore.util.if$a
    public void onStop() {
    }

    private String sortReEncoderParams(String s) {
    }

    private String strReEncoder(String s) {
    }
}

