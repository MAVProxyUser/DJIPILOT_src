package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.interfaces.IGeocodeSearch;
import java.util.List;

public final class av implements IGeocodeSearch {
    private Context a;
    private OnGeocodeSearchListener b;
    private Handler c;

    public av(Context context0) {
    }

    static OnGeocodeSearchListener a(av av0) {
    }

    private boolean a(RegeocodeQuery regeocodeQuery0) {
    }

    static Handler b(av av0) {
    }

    @Override  // com.amap.api.services.interfaces.IGeocodeSearch
    public RegeocodeAddress getFromLocation(RegeocodeQuery regeocodeQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IGeocodeSearch
    public void getFromLocationAsyn(RegeocodeQuery regeocodeQuery0) {

        class com.amap.api.services.a.av.1 implements Runnable {
            final RegeocodeQuery a;
            final av b;

            com.amap.api.services.a.av.1(av av0, RegeocodeQuery regeocodeQuery0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IGeocodeSearch
    public List getFromLocationName(GeocodeQuery geocodeQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IGeocodeSearch
    public void getFromLocationNameAsyn(GeocodeQuery geocodeQuery0) {

        class com.amap.api.services.a.av.2 implements Runnable {
            final GeocodeQuery a;
            final av b;

            com.amap.api.services.a.av.2(GeocodeQuery geocodeQuery0) {
                av.this = av0;
                this.a = geocodeQuery0;
                super();
            }

            @Override
            public void run() {
                Message message0 = t.a().obtainMessage();
                try {
                    message0.what = 200;
                    message0.arg1 = 2;
                    message0.arg2 = 1000;
                    e t$e0 = new e();
                    t$e0.b = av.a(av.this);
                    message0.obj = t$e0;
                    List list0 = av.this.getFromLocationName(this.a);
                    t$e0.a = new GeocodeResult(this.a, list0);
                }
                catch(AMapException aMapException0) {
                    try {
                        message0.arg2 = aMapException0.getErrorCode();
                    }
                    catch(Throwable throwable0) {
                        av.b(av.this).sendMessage(message0);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    av.b(av.this).sendMessage(message0);
                    throw throwable0;
                }
                av.b(av.this).sendMessage(message0);
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IGeocodeSearch
    public void setOnGeocodeSearchListener(OnGeocodeSearchListener geocodeSearch$OnGeocodeSearchListener0) {
    }
}

