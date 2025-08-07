package com.autonavi.amap.mapcore.interfaces;

import android.location.Location;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps.AMap.CancelableCallback;
import com.amap.api.maps.AMap.CommonInfoWindowAdapter;
import com.amap.api.maps.AMap.InfoWindowAdapter;
import com.amap.api.maps.AMap.OnCacheRemoveListener;
import com.amap.api.maps.AMap.OnCameraChangeListener;
import com.amap.api.maps.AMap.OnIndoorBuildingActiveListener;
import com.amap.api.maps.AMap.OnInfoWindowClickListener;
import com.amap.api.maps.AMap.OnMapClickListener;
import com.amap.api.maps.AMap.OnMapLoadedListener;
import com.amap.api.maps.AMap.OnMapLongClickListener;
import com.amap.api.maps.AMap.OnMapScreenShotListener;
import com.amap.api.maps.AMap.OnMapTouchListener;
import com.amap.api.maps.AMap.OnMarkerClickListener;
import com.amap.api.maps.AMap.OnMarkerDragListener;
import com.amap.api.maps.AMap.OnMultiPointClickListener;
import com.amap.api.maps.AMap.OnMyLocationChangeListener;
import com.amap.api.maps.AMap.OnPOIClickListener;
import com.amap.api.maps.AMap.OnPolylineClickListener;
import com.amap.api.maps.AMap.onMapPrintScreenListener;
import com.amap.api.maps.CameraUpdate;
import com.amap.api.maps.CustomRenderer;
import com.amap.api.maps.InfoWindowAnimationManager;
import com.amap.api.maps.LocationSource;
import com.amap.api.maps.Projection;
import com.amap.api.maps.UiSettings;
import com.amap.api.maps.model.AMapCameraInfo;
import com.amap.api.maps.model.AMapGestureListener;
import com.amap.api.maps.model.Arc;
import com.amap.api.maps.model.ArcOptions;
import com.amap.api.maps.model.BuildingOverlay;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.CrossOverlay;
import com.amap.api.maps.model.CrossOverlayOptions;
import com.amap.api.maps.model.CustomMapStyleOptions;
import com.amap.api.maps.model.GL3DModel;
import com.amap.api.maps.model.GL3DModelOptions;
import com.amap.api.maps.model.GroundOverlay;
import com.amap.api.maps.model.GroundOverlayOptions;
import com.amap.api.maps.model.HeatMapLayer;
import com.amap.api.maps.model.HeatMapLayerOptions;
import com.amap.api.maps.model.IndoorBuildingInfo;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.MultiPointOverlay;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.maps.model.MyTrafficStyle;
import com.amap.api.maps.model.NavigateArrow;
import com.amap.api.maps.model.NavigateArrowOptions;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.maps.model.RouteOverlay;
import com.amap.api.maps.model.Text;
import com.amap.api.maps.model.TextOptions;
import com.amap.api.maps.model.TileOverlay;
import com.amap.api.maps.model.TileOverlayOptions;
import com.amap.api.maps.model.particle.ParticleOverlay;
import com.amap.api.maps.model.particle.ParticleOverlayOptions;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.DPoint;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public interface IAMap {
    Arc addArc(ArcOptions arg1) throws RemoteException;

    BuildingOverlay addBuildingOverlay();

    Circle addCircle(CircleOptions arg1) throws RemoteException;

    CrossOverlay addCrossVector(CrossOverlayOptions arg1);

    GL3DModel addGLModel(GL3DModelOptions arg1);

    GroundOverlay addGroundOverlay(GroundOverlayOptions arg1) throws RemoteException;

    HeatMapLayer addHeatMapLayer(HeatMapLayerOptions arg1) throws RemoteException;

    Marker addMarker(MarkerOptions arg1) throws RemoteException;

    ArrayList addMarkers(ArrayList arg1, boolean arg2) throws RemoteException;

    MultiPointOverlay addMultiPointOverlay(MultiPointOverlayOptions arg1) throws RemoteException;

    RouteOverlay addNaviRouteOverlay();

    NavigateArrow addNavigateArrow(NavigateArrowOptions arg1) throws RemoteException;

    ParticleOverlay addParticleOverlay(ParticleOverlayOptions arg1);

    Polygon addPolygon(PolygonOptions arg1) throws RemoteException;

    Polyline addPolyline(PolylineOptions arg1) throws RemoteException;

    Text addText(TextOptions arg1) throws RemoteException;

    TileOverlay addTileOverlay(TileOverlayOptions arg1) throws RemoteException;

    void animateCamera(CameraUpdate arg1) throws RemoteException;

    void animateCameraWithCallback(CameraUpdate arg1, CancelableCallback arg2) throws RemoteException;

    void animateCameraWithDurationAndCallback(CameraUpdate arg1, long arg2, CancelableCallback arg3) throws RemoteException;

    Pair calculateZoomToSpanLevel(int arg1, int arg2, int arg3, int arg4, LatLng arg5, LatLng arg6);

    boolean canStopMapRender();

    void changeSurface(GL10 arg1, int arg2, int arg3);

    void checkMapState(IGLMapState arg1);

    void clear() throws RemoteException;

    void clear(boolean arg1) throws RemoteException;

    long createGLOverlay(int arg1);

    void createSurface(GL10 arg1, EGLConfig arg2);

    void destroy();

    void destroySurface(int arg1);

    void drawFrame(GL10 arg1);

    Projection getAMapProjection() throws RemoteException;

    UiSettings getAMapUiSettings() throws RemoteException;

    AMapCameraInfo getCamerInfo();

    float getCameraAngle();

    CameraPosition getCameraPosition() throws RemoteException;

    long getGlOverlayMgrPtr();

    InfoWindowAnimationManager getInfoWindowAnimationManager();

    void getLatLngRect(DPoint[] arg1);

    Handler getMainHandler();

    String getMapContentApprovalNumber();

    int getMapHeight();

    void getMapPrintScreen(onMapPrintScreenListener arg1);

    List getMapScreenMarkers() throws RemoteException;

    void getMapScreenShot(OnMapScreenShotListener arg1);

    int getMapTextZIndex() throws RemoteException;

    int getMapType() throws RemoteException;

    int getMapWidth();

    float getMaxZoomLevel();

    float getMinZoomLevel();

    Location getMyLocation() throws RemoteException;

    MyLocationStyle getMyLocationStyle() throws RemoteException;

    long getNativeMapController();

    float[] getProjectionMatrix();

    int getRenderMode();

    int getSX();

    int getSY();

    String getSatelliteImageApprovalNumber();

    float getScalePerPixel() throws RemoteException;

    float getSkyHeight();

    View getView() throws RemoteException;

    float[] getViewMatrix();

    float getZoomToSpanLevel(LatLng arg1, LatLng arg2);

    boolean isIndoorEnabled() throws RemoteException;

    boolean isMaploaded();

    boolean isMyLocationEnabled() throws RemoteException;

    boolean isTouchPoiEnable();

    boolean isTrafficEnabled() throws RemoteException;

    void moveCamera(CameraUpdate arg1) throws RemoteException;

    void onActivityPause();

    void onActivityResume();

    void onChangeFinish();

    void onFling();

    void onIndoorBuildingActivity(int arg1, byte[] arg2);

    boolean onTouchEvent(MotionEvent arg1);

    void queueEvent(Runnable arg1);

    void reloadMap();

    void removecache() throws RemoteException;

    void removecache(OnCacheRemoveListener arg1) throws RemoteException;

    void renderSurface(GL10 arg1);

    void requestRender();

    void resetMinMaxZoomPreference();

    void resetRenderTime();

    void set3DBuildingEnabled(boolean arg1) throws RemoteException;

    void setAMapGestureListener(AMapGestureListener arg1);

    void setCenterToPixel(int arg1, int arg2) throws RemoteException;

    void setCustomMapStyle(CustomMapStyleOptions arg1);

    void setCustomMapStyleID(String arg1);

    void setCustomMapStylePath(String arg1);

    void setCustomRenderer(CustomRenderer arg1) throws RemoteException;

    void setCustomTextureResourcePath(String arg1);

    void setIndoorBuildingInfo(IndoorBuildingInfo arg1) throws RemoteException;

    void setIndoorEnabled(boolean arg1) throws RemoteException;

    void setInfoWindowAdapter(CommonInfoWindowAdapter arg1) throws RemoteException;

    void setInfoWindowAdapter(InfoWindowAdapter arg1) throws RemoteException;

    void setLoadOfflineData(boolean arg1) throws RemoteException;

    void setLocationSource(LocationSource arg1) throws RemoteException;

    void setMapCustomEnable(boolean arg1);

    void setMapLanguage(String arg1);

    void setMapStatusLimits(LatLngBounds arg1);

    void setMapTextEnable(boolean arg1) throws RemoteException;

    void setMapTextZIndex(int arg1) throws RemoteException;

    void setMapType(int arg1) throws RemoteException;

    void setMaskLayerParams(int arg1, int arg2, int arg3, int arg4, int arg5, long arg6);

    void setMaxZoomLevel(float arg1);

    void setMinZoomLevel(float arg1);

    void setMyLocationEnabled(boolean arg1) throws RemoteException;

    void setMyLocationRotateAngle(float arg1) throws RemoteException;

    void setMyLocationStyle(MyLocationStyle arg1) throws RemoteException;

    void setMyLocationType(int arg1) throws RemoteException;

    void setMyTrafficStyle(MyTrafficStyle arg1) throws RemoteException;

    void setNaviLabelEnable(boolean arg1, int arg2, int arg3) throws RemoteException;

    void setOnCameraChangeListener(OnCameraChangeListener arg1) throws RemoteException;

    void setOnIndoorBuildingActiveListener(OnIndoorBuildingActiveListener arg1) throws RemoteException;

    void setOnInfoWindowClickListener(OnInfoWindowClickListener arg1) throws RemoteException;

    void setOnMapClickListener(OnMapClickListener arg1) throws RemoteException;

    void setOnMapLongClickListener(OnMapLongClickListener arg1) throws RemoteException;

    void setOnMapTouchListener(OnMapTouchListener arg1) throws RemoteException;

    void setOnMaploadedListener(OnMapLoadedListener arg1) throws RemoteException;

    void setOnMarkerClickListener(OnMarkerClickListener arg1) throws RemoteException;

    void setOnMarkerDragListener(OnMarkerDragListener arg1) throws RemoteException;

    void setOnMultiPointClickListener(OnMultiPointClickListener arg1);

    void setOnMyLocationChangeListener(OnMyLocationChangeListener arg1) throws RemoteException;

    void setOnPOIClickListener(OnPOIClickListener arg1) throws RemoteException;

    void setOnPolylineClickListener(OnPolylineClickListener arg1) throws RemoteException;

    void setRenderFps(int arg1);

    void setRenderMode(int arg1);

    void setRoadArrowEnable(boolean arg1) throws RemoteException;

    void setRunLowFrame(boolean arg1);

    void setTouchPoiEnable(boolean arg1);

    void setTrafficEnabled(boolean arg1) throws RemoteException;

    void setVisibilityEx(int arg1);

    void setZOrderOnTop(boolean arg1) throws RemoteException;

    void setZoomScaleParam(float arg1);

    void stopAnimation() throws RemoteException;
}

