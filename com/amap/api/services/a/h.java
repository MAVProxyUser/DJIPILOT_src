package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch.Query;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class h extends f {
    private int i;

    public h(Context context0, Query cloudSearch$Query0) {
    }

    @Override  // com.amap.api.services.a.a
    public Object a(String s) throws AMapException {
    }

    private ArrayList b(JSONObject jSONObject0) throws JSONException {
    }

    public CloudResult f(String s) throws AMapException {
        if(s != null && !s.equals("")) {
            try {
                ArrayList arrayList0 = this.b(new JSONObject(s));
                return CloudResult.createPagedResult(((Query)this.a), this.i, ((Query)this.a).getBound(), ((Query)this.a).getPageSize(), arrayList0);
            }
            catch(JSONException jSONException0) {
                jSONException0.printStackTrace();
                return CloudResult.createPagedResult(((Query)this.a), this.i, ((Query)this.a).getBound(), ((Query)this.a).getPageSize(), null);
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                return CloudResult.createPagedResult(((Query)this.a), this.i, ((Query)this.a).getBound(), ((Query)this.a).getPageSize(), null);
            }
        }
        return CloudResult.createPagedResult(((Query)this.a), this.i, ((Query)this.a).getBound(), ((Query)this.a).getPageSize(), null);
    }

    @Override  // com.amap.api.services.a.b
    protected String g() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("output=json");
        if(((Query)this.a).getBound() != null) {
            if(((Query)this.a).getBound().getShape().equals("Bound")) {
                double f = j.a(((Query)this.a).getBound().getCenter().getLongitude());
                double f1 = j.a(((Query)this.a).getBound().getCenter().getLatitude());
                stringBuilder0.append("&center=");
                stringBuilder0.append(f + "," + f1);
                stringBuilder0.append("&radius=");
                stringBuilder0.append(((Query)this.a).getBound().getRange());
            }
            else if(((Query)this.a).getBound().getShape().equals("Rectangle")) {
                LatLonPoint latLonPoint0 = ((Query)this.a).getBound().getLowerLeft();
                LatLonPoint latLonPoint1 = ((Query)this.a).getBound().getUpperRight();
                stringBuilder0.append("&polygon=" + j.a(latLonPoint0.getLongitude()) + "," + j.a(latLonPoint0.getLatitude()) + ";" + j.a(latLonPoint1.getLongitude()) + "," + j.a(latLonPoint1.getLatitude()));
            }
            else if(((Query)this.a).getBound().getShape().equals("Polygon")) {
                List list0 = ((Query)this.a).getBound().getPolyGonList();
                if(list0 != null && list0.size() > 0) {
                    stringBuilder0.append("&polygon=" + j.a(list0, ";"));
                }
            }
            else if(((Query)this.a).getBound().getShape().equals("Local")) {
                String s = this.c(((Query)this.a).getBound().getCity());
                stringBuilder0.append("&city=");
                stringBuilder0.append(s);
            }
        }
        stringBuilder0.append("&tableid=" + ((Query)this.a).getTableID());
        if(!j.a(this.m())) {
            this.m();
            String s1 = this.c(this.m());
            stringBuilder0.append("&filter=");
            stringBuilder0.append(s1);
        }
        if(!j.a(this.l())) {
            stringBuilder0.append("&sortrule=");
            stringBuilder0.append(this.l());
        }
        String s2 = this.c(((Query)this.a).getQueryString());
        if(((Query)this.a).getQueryString() != null && !((Query)this.a).getQueryString().equals("")) {
            stringBuilder0.append("&keywords=" + s2);
        }
        else {
            stringBuilder0.append("&keywords=");
        }
        stringBuilder0.append("&limit=" + ((Query)this.a).getPageSize());
        stringBuilder0.append("&page=" + ((Query)this.a).getPageNum());
        stringBuilder0.append("&key=" + bg.f(this.d));
        return stringBuilder0.toString();
    }

    @Override  // com.amap.api.services.a.de
    public String i() {
    }

    private String l() {
    }

    private String m() {
        StringBuffer stringBuffer0 = new StringBuffer();
        String s = ((Query)this.a).getFilterString();
        String s1 = ((Query)this.a).getFilterNumString();
        stringBuffer0.append(s);
        if(!j.a(s) && !j.a(s1)) {
            stringBuffer0.append("+");
        }
        stringBuffer0.append(s1);
        return stringBuffer0.toString();
    }
}

