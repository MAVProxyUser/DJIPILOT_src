package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch.OnCloudSearchListener;
import com.amap.api.services.cloud.CloudSearch.Query;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.ICloudSearch;
import java.util.HashMap;

public class as implements ICloudSearch {
    private Context a;
    private OnCloudSearchListener b;
    private Query c;
    private int d;
    private HashMap e;
    private Handler f;

    public as(Context context0) {
    }

    private CloudItemDetail a(String s, String s1) throws AMapException {
        if(s != null && !s.trim().equals("")) {
            if(s1 != null && !s1.trim().equals("")) {
                try {
                    ab ab0 = new ab(s, s1);
                    return (CloudItemDetail)new g(this.a, ab0).c();
                }
                catch(Throwable throwable0) {
                    j.a(throwable0, "CloudSearch", "searchCloudDetail");
                    if(!(throwable0 instanceof AMapException)) {
                        throwable0.printStackTrace();
                        return null;
                    }
                    throw (AMapException)throwable0;
                }
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    static CloudResult a(as as0, Query cloudSearch$Query0) throws AMapException {
    }

    private CloudResult a(Query cloudSearch$Query0) throws AMapException {
    }

    private void a(CloudResult cloudResult0, Query cloudSearch$Query0) {
    }

    protected CloudResult a(int v) {
    }

    private boolean b(int v) {
        return v <= this.d && v > 0;
    }

    private boolean b(Query cloudSearch$Query0) {
    }

    @Override  // com.amap.api.services.interfaces.ICloudSearch
    public void searchCloudAsyn(Query cloudSearch$Query0) {

        class com.amap.api.services.a.as.1 implements Runnable {
            final Query a;
            final as b;

            com.amap.api.services.a.as.1(as as0, Query cloudSearch$Query0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.ICloudSearch
    public void searchCloudDetailAsyn(String s, String s1) {

        class com.amap.api.services.a.as.2 implements Runnable {
            final String a;
            final String b;
            final as c;

            com.amap.api.services.a.as.2(as as0, String s, String s1) {
            }

            @Override
            public void run() {
                Message message0 = t.a().obtainMessage();
                try {
                    message0.arg1 = 12;
                    message0.what = 701;
                    c t$c0 = new c();
                    t$c0.b = this.c.b;
                    message0.obj = t$c0;
                    t$c0.a = this.c.a(this.a, this.b);
                    message0.arg2 = 1000;
                }
                catch(AMapException aMapException0) {
                    try {
                        message0.arg2 = aMapException0.getErrorCode();
                    }
                    catch(Throwable throwable0) {
                        this.c.f.sendMessage(message0);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    this.c.f.sendMessage(message0);
                    throw throwable0;
                }
                this.c.f.sendMessage(message0);
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.ICloudSearch
    public void setOnCloudSearchListener(OnCloudSearchListener cloudSearch$OnCloudSearchListener0) {
    }
}

