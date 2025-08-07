package com.amap.api.services.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.ITrafficSearch;
import com.amap.api.services.traffic.CircleTrafficQuery;
import com.amap.api.services.traffic.RoadTrafficQuery;
import com.amap.api.services.traffic.TrafficSearch.OnTrafficSearchListener;
import com.amap.api.services.traffic.TrafficStatusResult;

public class bc implements ITrafficSearch {
    private static final String a;
    private OnTrafficSearchListener b;
    private Context c;
    private Handler d;

    static {
        bc.a = bc.class.getSimpleName();
    }

    public bc(Context context0) {
    }

    static OnTrafficSearchListener a(bc bc0) {
    }

    static Handler b(bc bc0) {
    }

    @Override  // com.amap.api.services.interfaces.ITrafficSearch
    public TrafficStatusResult loadTrafficByCircle(CircleTrafficQuery circleTrafficQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.ITrafficSearch
    public void loadTrafficByCircleAsyn(CircleTrafficQuery circleTrafficQuery0) {

        class com.amap.api.services.a.bc.2 implements Runnable {
            final CircleTrafficQuery a;
            final bc b;

            com.amap.api.services.a.bc.2(bc bc0, CircleTrafficQuery circleTrafficQuery0) {
            }

            @Override
            public void run() {
                Message message0 = t.a().obtainMessage();
                message0.what = 301;
                message0.arg1 = 15;
                Bundle bundle0 = new Bundle();
                TrafficStatusResult trafficStatusResult0 = null;
                try {
                    trafficStatusResult0 = this.b.loadTrafficByCircle(this.a);
                    bundle0.putInt("errorCode", 1000);
                }
                catch(AMapException aMapException0) {
                    try {
                        bundle0.putInt("errorCode", aMapException0.getErrorCode());
                    }
                    catch(Throwable throwable0) {
                    label_12:
                        message0.obj = bc.a(this.b);
                        bundle0.putParcelable("result", trafficStatusResult0);
                        message0.setData(bundle0);
                        bc.b(this.b).sendMessage(message0);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
                message0.obj = bc.a(this.b);
                bundle0.putParcelable("result", trafficStatusResult0);
                message0.setData(bundle0);
                bc.b(this.b).sendMessage(message0);
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.ITrafficSearch
    public TrafficStatusResult loadTrafficByRoad(RoadTrafficQuery roadTrafficQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.ITrafficSearch
    public void loadTrafficByRoadAsyn(RoadTrafficQuery roadTrafficQuery0) {

        class com.amap.api.services.a.bc.1 implements Runnable {
            final RoadTrafficQuery a;
            final bc b;

            com.amap.api.services.a.bc.1(bc bc0, RoadTrafficQuery roadTrafficQuery0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.ITrafficSearch
    public void setTrafficSearchListener(OnTrafficSearchListener trafficSearch$OnTrafficSearchListener0) {
    }
}

