package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Bundle;
import com.amap.api.maps.LocationSource.OnLocationChangedListener;
import com.amap.api.maps.LocationSource;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;

public class as implements LocationSource, Inner_3dMap_locationListener {
    boolean a;
    long b;
    private Bundle c;
    private OnLocationChangedListener d;
    private fi e;
    private Inner_3dMap_locationOption f;
    private Context g;

    public as(Context context0) {
    }

    private void a(boolean z) {
        if(this.f != null) {
            fi fi0 = this.e;
            if(fi0 != null) {
                fi0.c();
                this.e = new fi(this.g);
                this.e.a(this);
                this.f.setOnceLocation(z);
                if(!z) {
                    this.f.setInterval(this.b);
                }
                this.e.a(this.f);
                this.e.a();
            }
        }
        this.a = z;
    }

    public void a(int v) {
    }

    public void a(long v) {
        if(this.f != null && this.e != null && this.f.getInterval() != v) {
            this.f.setInterval(v);
            this.e.a(this.f);
        }
        this.b = v;
    }

    @Override  // com.amap.api.maps.LocationSource
    public void activate(OnLocationChangedListener locationSource$OnLocationChangedListener0) {
    }

    @Override  // com.amap.api.maps.LocationSource
    public void deactivate() {
        this.d = null;
        fi fi0 = this.e;
        if(fi0 != null) {
            fi0.b();
            this.e.c();
        }
        this.e = null;
    }

    @Override  // com.autonavi.amap.mapcore.Inner_3dMap_locationListener
    public void onLocationChanged(Inner_3dMap_location inner_3dMap_location0) {
        try {
            if(this.d != null && inner_3dMap_location0 != null) {
                this.c = inner_3dMap_location0.getExtras();
                if(this.c == null) {
                    this.c = new Bundle();
                }
                this.c.putInt("errorCode", inner_3dMap_location0.getErrorCode());
                this.c.putString("errorInfo", inner_3dMap_location0.getErrorInfo());
                this.c.putInt("locationType", inner_3dMap_location0.getLocationType());
                this.c.putFloat("Accuracy", inner_3dMap_location0.getAccuracy());
                this.c.putString("AdCode", inner_3dMap_location0.getAdCode());
                this.c.putString("Address", inner_3dMap_location0.getAddress());
                this.c.putString("AoiName", inner_3dMap_location0.getAoiName());
                this.c.putString("City", inner_3dMap_location0.getCity());
                this.c.putString("CityCode", inner_3dMap_location0.getCityCode());
                this.c.putString("Country", inner_3dMap_location0.getCountry());
                this.c.putString("District", inner_3dMap_location0.getDistrict());
                this.c.putString("Street", inner_3dMap_location0.getStreet());
                this.c.putString("StreetNum", inner_3dMap_location0.getStreetNum());
                this.c.putString("PoiName", inner_3dMap_location0.getPoiName());
                this.c.putString("Province", inner_3dMap_location0.getProvince());
                this.c.putFloat("Speed", inner_3dMap_location0.getSpeed());
                this.c.putString("Floor", inner_3dMap_location0.getFloor());
                this.c.putFloat("Bearing", inner_3dMap_location0.getBearing());
                this.c.putString("BuildingId", inner_3dMap_location0.getBuildingId());
                this.c.putDouble("Altitude", inner_3dMap_location0.getAltitude());
                inner_3dMap_location0.setExtras(this.c);
                this.d.onLocationChanged(inner_3dMap_location0);
                return;
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return;
        }
    }
}

