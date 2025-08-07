package com.autonavi.base.amap.api.mapcore;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.location.Location;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.mapcore.util.dd;
import com.amap.api.mapcore.util.de;
import com.amap.api.mapcore.util.x;
import com.amap.api.maps.AMap.CancelableCallback;
import com.amap.api.maps.AMap.OnCameraChangeListener;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import com.autonavi.base.ae.gmap.GLMapEngine;
import com.autonavi.base.ae.gmap.GLMapState;
import com.autonavi.base.ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.autonavi.base.ae.gmap.gloverlay.BaseMapOverlay;
import com.autonavi.base.ae.gmap.gloverlay.GLTextureProperty;
import com.autonavi.base.ae.gmap.listener.AMapWidgetListener;
import com.autonavi.base.amap.api.mapcore.overlays.IMarkerDelegate;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.MapConfig;
import com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public interface IAMapDelegate extends IAMap {
    void addGestureMapMessage(int arg1, AbstractGestureMapMessage arg2);

    void addOverlayTexture(int arg1, GLTextureProperty arg2);

    void addTextureItem(x arg1);

    void animateCamera(AbstractCameraUpdateMessage arg1) throws RemoteException;

    void animateCameraWithDurationAndCallback(AbstractCameraUpdateMessage arg1, long arg2, CancelableCallback arg3);

    boolean canShowIndoorSwitch();

    void changeGLOverlayIndex();

    void changeLogoIconStyle(String arg1, boolean arg2, int arg3);

    void changeMapLogo(int arg1, boolean arg2);

    void changeSize(int arg1, int arg2);

    void changeSurface(int arg1, GL10 arg2, int arg3, int arg4);

    int checkMarkerInRect(IMarkerAction arg1, Rect arg2);

    float checkZoomLevel(float arg1) throws RemoteException;

    void clearTileCache();

    String createId(String arg1);

    void createSurface(int arg1, GL10 arg2, EGLConfig arg3);

    void geo2Latlng(int arg1, int arg2, DPoint arg3);

    void geo2Map(int arg1, int arg2, FPoint arg3);

    int getBaseOverlayTextureID();

    float getCameraDegree(int arg1);

    CameraPosition getCameraPositionPrj(boolean arg1);

    Context getContext();

    int getDottedLineTextureID(int arg1);

    int getEngineIDWithGestureInfo(EAMapPlatformGestureInfo arg1);

    float[] getFinalMatrix();

    GLMapEngine getGLMapEngine();

    View getGLMapView();

    dd getGLShader(int arg1);

    de getGLShaderManager();

    void getGeoCenter(int arg1, IPoint arg2);

    void getLatLng2Map(double arg1, double arg2, FPoint arg3);

    void getLatLng2Pixel(double arg1, double arg2, IPoint arg3);

    int getLineTextureID();

    float getLineTextureRatio();

    float getLogoMarginRate(int arg1);

    int getLogoPosition();

    float getMapAngle(int arg1);

    LatLngBounds getMapBounds(LatLng arg1, float arg2, float arg3, float arg4);

    MapConfig getMapConfig();

    GLMapState getMapProjection();

    FPoint[] getMapRect();

    float getMapZoomScale();

    int getMaskLayerType();

    OnCameraChangeListener getOnCameraChangeListener() throws RemoteException;

    void getPixel2Geo(int arg1, int arg2, IPoint arg3);

    void getPixel2LatLng(int arg1, int arg2, DPoint arg3);

    float getPreciseLevel(int arg1);

    IProjectionDelegate getProjection() throws RemoteException;

    Rect getRect();

    x getTextureItem(BitmapDescriptor arg1);

    x getTextureItem(BitmapDescriptor arg1, boolean arg2);

    IUiSettingsDelegate getUiSettings();

    float getUnitLengthByZoom(int arg1);

    Point getWaterMarkerPositon();

    float getZoomLevel();

    void hideInfoWindow();

    boolean isInfoWindowShown(IMarkerDelegate arg1) throws RemoteException;

    boolean isLockMapAngle(int arg1);

    boolean isLockMapCameraDegree(int arg1);

    boolean isUseAnchor();

    void latlon2Geo(double arg1, double arg2, IPoint arg3);

    void map2Geo(float arg1, float arg2, IPoint arg3);

    void moveCamera(AbstractCameraUpdateMessage arg1) throws RemoteException;

    boolean onDoubleTap(int arg1, MotionEvent arg2);

    void onLongPress(int arg1, MotionEvent arg2);

    void onPause();

    void onResume();

    boolean onSingleTapConfirmed(int arg1, MotionEvent arg2);

    void pixel2Map(int arg1, int arg2, PointF arg3);

    void post(Runnable arg1);

    void redrawInfoWindow();

    void refreshLogo();

    void reloadMapCustomStyle();

    void removeEngineGLOverlay(BaseMapOverlay arg1);

    boolean removeGLModel(String arg1);

    boolean removeGLOverlay(String arg1) throws RemoteException;

    boolean removeMarker(String arg1);

    void removeTextureItem(String arg1);

    void resetRenderTimeLongLong();

    void setCustomMapStyle(boolean arg1, byte[] arg2);

    void setGestureStatus(int arg1, int arg2);

    void setHideLogoEnble(boolean arg1);

    void setLogoBottomMargin(int arg1);

    void setLogoLeftMargin(int arg1);

    void setLogoMarginRate(int arg1, float arg2);

    void setLogoPosition(int arg1);

    void setMapCustomEnable(boolean arg1, boolean arg2);

    void setMapWidgetListener(AMapWidgetListener arg1);

    void setZoomPosition(int arg1);

    void showCompassEnabled(boolean arg1);

    void showIndoorSwitchControlsEnabled(boolean arg1);

    void showInfoWindow(BaseOverlayImp arg1) throws RemoteException;

    void showLogoEnabled(boolean arg1);

    void showMyLocationButtonEnabled(boolean arg1);

    void showMyLocationOverlay(Location arg1) throws RemoteException;

    void showScaleEnabled(boolean arg1);

    void showZoomControlsEnabled(boolean arg1);

    float toMapLenWithWin(int arg1);

    void zoomOut(int arg1);
}

