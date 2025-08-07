package com.amap.api.mapcore.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IUiSettingsDelegate;

class ac implements IUiSettingsDelegate {
    final Handler a;
    private IAMapDelegate b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;

    ac(IAMapDelegate iAMapDelegate0) {
    }

    static IAMapDelegate a(ac ac0) {
    }

    static boolean b(ac ac0) {
    }

    static boolean c(ac ac0) {
    }

    static boolean d(ac ac0) {
    }

    static boolean e(ac ac0) {
    }

    static boolean f(ac ac0) {
        return ac0.n;
    }

    static boolean g(ac ac0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public float getLogoMarginRate(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public int getLogoPosition() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public int getZoomPosition() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isCompassEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isGestureScaleByMapCenter() throws RemoteException {
        return this.p;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isIndoorSwitchEnabled() throws RemoteException {
        return this.n;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isLogoEnable() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isMyLocationButtonEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isRotateGesturesEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isScaleControlsEnabled() throws RemoteException {
        return this.j;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isScrollGesturesEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isTiltGesturesEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isZoomControlsEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isZoomGesturesEnabled() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isZoomInByScreenCenter() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void requestRefreshLogo() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setAllGesturesEnabled(boolean z) throws RemoteException {
        this.setRotateGesturesEnabled(z);
        this.setTiltGesturesEnabled(z);
        this.setZoomGesturesEnabled(z);
        this.setScrollGesturesEnabled(z);
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setCompassEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setGestureScaleByMapCenter(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setIndoorSwitchEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoBottomMargin(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoEnable(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoLeftMargin(int v) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoMarginRate(int v, float f) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoPosition(int v) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setMyLocationButtonEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setRotateGesturesEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setScaleControlsEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setScrollGesturesEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setTiltGesturesEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setZoomControlsEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setZoomGesturesEnabled(boolean z) throws RemoteException {
        this.g = z;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setZoomInByScreenCenter(boolean z) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setZoomPosition(int v) throws RemoteException {
    }

    class com.amap.api.mapcore.util.ac.1 extends Handler {
        final ac a;

        com.amap.api.mapcore.util.ac.1(ac ac0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

