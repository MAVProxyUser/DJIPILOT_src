package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.RouteSearch.DrivePlanQuery;

public class m extends b {
    public m(Context context0, DrivePlanQuery routeSearch$DrivePlanQuery0) {
        super(context0, routeSearch$DrivePlanQuery0);
    }

    @Override  // com.amap.api.services.a.a
    protected Object a(String s) throws AMapException {
    }

    protected DriveRoutePlanResult e(String s) throws AMapException {
    }

    @Override  // com.amap.api.services.a.b
    protected String g() {
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append("key=");
        stringBuffer0.append(bg.f(this.d));
        if(((DrivePlanQuery)this.a).getFromAndTo() != null) {
            stringBuffer0.append("&origin=");
            stringBuffer0.append(j.a(((DrivePlanQuery)this.a).getFromAndTo().getFrom()));
            if(!q.i(((DrivePlanQuery)this.a).getFromAndTo().getStartPoiID())) {
                stringBuffer0.append("&originid=");
                stringBuffer0.append(((DrivePlanQuery)this.a).getFromAndTo().getStartPoiID());
            }
            stringBuffer0.append("&destination=");
            stringBuffer0.append(j.a(((DrivePlanQuery)this.a).getFromAndTo().getTo()));
            if(!q.i(((DrivePlanQuery)this.a).getFromAndTo().getDestinationPoiID())) {
                stringBuffer0.append("&destinationid=");
                stringBuffer0.append(((DrivePlanQuery)this.a).getFromAndTo().getDestinationPoiID());
            }
            if(!q.i(((DrivePlanQuery)this.a).getFromAndTo().getOriginType())) {
                stringBuffer0.append("&origintype=");
                stringBuffer0.append(((DrivePlanQuery)this.a).getFromAndTo().getOriginType());
            }
            if(!q.i(((DrivePlanQuery)this.a).getFromAndTo().getDestinationType())) {
                stringBuffer0.append("&destinationtype=");
                stringBuffer0.append(((DrivePlanQuery)this.a).getFromAndTo().getDestinationType());
            }
            if(!q.i(((DrivePlanQuery)this.a).getFromAndTo().getPlateProvince())) {
                stringBuffer0.append("&province=");
                stringBuffer0.append(((DrivePlanQuery)this.a).getFromAndTo().getPlateProvince());
            }
            if(!q.i(((DrivePlanQuery)this.a).getFromAndTo().getPlateNumber())) {
                stringBuffer0.append("&number=");
                stringBuffer0.append(((DrivePlanQuery)this.a).getFromAndTo().getPlateNumber());
            }
        }
        if(((DrivePlanQuery)this.a).getDestParentPoiID() != null) {
            stringBuffer0.append("&parentid=");
            stringBuffer0.append("" + ((DrivePlanQuery)this.a).getDestParentPoiID());
        }
        stringBuffer0.append("&strategy=");
        stringBuffer0.append("" + ((DrivePlanQuery)this.a).getMode());
        stringBuffer0.append("&cartype=");
        stringBuffer0.append("" + ((DrivePlanQuery)this.a).getCarType());
        stringBuffer0.append("&firsttime=");
        stringBuffer0.append("" + ((DrivePlanQuery)this.a).getFirstTime());
        stringBuffer0.append("&interval=");
        stringBuffer0.append("" + ((DrivePlanQuery)this.a).getInterval());
        stringBuffer0.append("&count=");
        stringBuffer0.append("" + ((DrivePlanQuery)this.a).getCount());
        return stringBuffer0.toString();
    }

    @Override  // com.amap.api.services.a.de
    public String i() {
    }
}

