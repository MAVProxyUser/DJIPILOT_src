package com.amap.api.mapcore.util;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.amap.api.maps.AMapOptions;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

public class t implements IMapFragmentDelegate {
    public static volatile Context a;
    public int b;
    private IAMap c;
    private int d;
    private static String e;
    private AMapOptions f;

    public t(int v) {
    }

    private void a() {
    }

    private void a(Context context0) {
    }

    void a(AMapOptions aMapOptions0) throws RemoteException {
    }

    private void b() {
    }

    private void c() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public IAMap getMap() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public boolean isReady() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onCreate(Bundle bundle0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onDestroy() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onDestroyView() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onInflate(Activity activity0, AMapOptions aMapOptions0, Bundle bundle0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onLowMemory() throws RemoteException {
        Log.d("onLowMemory", "onLowMemory run");
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onPause() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onResume() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onSaveInstanceState(Bundle bundle0) throws RemoteException {
        if(this.c != null) {
            if(this.f == null) {
                this.f = new AMapOptions();
            }
            try {
                Parcel parcel0 = Parcel.obtain();
                this.f = this.f.camera(this.getMap().getCameraPosition());
                this.f.writeToParcel(parcel0, 0);
                bundle0.putByteArray("MAP_OPTIONS", parcel0.marshall());
            }
            catch(Throwable unused_ex) {
            }
        }
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void setContext(Context context0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void setOptions(AMapOptions aMapOptions0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void setVisibility(int v) {
    }
}

