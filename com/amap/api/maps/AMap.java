package com.amap.api.maps;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps.model.AMapGestureListener;
import com.amap.api.maps.model.Arc;
import com.amap.api.maps.model.ArcOptions;
import com.amap.api.maps.model.BasePointOverlay;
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
import com.amap.api.maps.model.MultiPointItem;
import com.amap.api.maps.model.MultiPointOverlay;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.maps.model.MyTrafficStyle;
import com.amap.api.maps.model.NavigateArrow;
import com.amap.api.maps.model.NavigateArrowOptions;
import com.amap.api.maps.model.Poi;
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
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import java.util.ArrayList;
import java.util.List;

public final class AMap {
    public interface CancelableCallback {
        void onCancel();

        void onFinish();
    }

    public interface CommonInfoWindowAdapter {
        InfoWindowParams getInfoWindowParams(BasePointOverlay arg1);
    }

    public interface ImageInfoWindowAdapter extends InfoWindowAdapter {
        long getInfoWindowUpdateTime();
    }

    public interface InfoWindowAdapter {
        View getInfoContents(Marker arg1);

        View getInfoWindow(Marker arg1);
    }

    public interface MultiPositionInfoWindowAdapter extends InfoWindowAdapter {
        View getInfoWindowClick(Marker arg1);

        View getOverturnInfoWindow(Marker arg1);

        View getOverturnInfoWindowClick(Marker arg1);
    }

    public interface OnCacheRemoveListener {
        void onRemoveCacheFinish(boolean arg1);
    }

    public interface OnCameraChangeListener {
        void onCameraChange(CameraPosition arg1);

        void onCameraChangeFinish(CameraPosition arg1);
    }

    public interface OnIndoorBuildingActiveListener {
        void OnIndoorBuilding(IndoorBuildingInfo arg1);
    }

    public interface OnInfoWindowClickListener {
        void onInfoWindowClick(Marker arg1);
    }

    public interface OnMapClickListener {
        void onMapClick(LatLng arg1);
    }

    public interface OnMapLoadedListener {
        void onMapLoaded();
    }

    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng arg1);
    }

    public interface OnMapScreenShotListener {
        void onMapScreenShot(Bitmap arg1);

        void onMapScreenShot(Bitmap arg1, int arg2);
    }

    public interface OnMapTouchListener {
        void onTouch(MotionEvent arg1);
    }

    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker arg1);
    }

    public interface OnMarkerDragListener {
        void onMarkerDrag(Marker arg1);

        void onMarkerDragEnd(Marker arg1);

        void onMarkerDragStart(Marker arg1);
    }

    public interface OnMultiPointClickListener {
        boolean onPointClick(MultiPointItem arg1);
    }

    public interface OnMyLocationChangeListener {
        void onMyLocationChange(Location arg1);
    }

    public interface OnPOIClickListener {
        void onPOIClick(Poi arg1);
    }

    public interface OnPolylineClickListener {
        void onPolylineClick(Polyline arg1);
    }

    public interface onMapPrintScreenListener {
        void onMapPrint(Drawable arg1);
    }

    public static final String CHINESE;
    public static final String ENGLISH;
    public static final int LOCATION_TYPE_LOCATE;
    public static final int LOCATION_TYPE_MAP_FOLLOW;
    public static final int LOCATION_TYPE_MAP_ROTATE;
    public static final int MAP_TYPE_BUS;
    public static final int MAP_TYPE_NAVI;
    public static final int MAP_TYPE_NIGHT;
    public static final int MAP_TYPE_NORMAL;
    public static final int MAP_TYPE_SATELLITE;
    public static final int MASK_LAYER_NONE;
    public static final int MASK_LAYER_UNDER_LINE;
    public static final int MASK_LAYER_UNDER_MARKER;
    private final IAMap a;
    private UiSettings b;
    private Projection c;
    private MyTrafficStyle d;

    protected AMap(IAMap iAMap0) {
    }

    public final Arc addArc(ArcOptions arcOptions0) {
    }

    public final BuildingOverlay addBuildingOverlay() {
        try {
            return this.a.addBuildingOverlay();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
    }

    public final Circle addCircle(CircleOptions circleOptions0) {
    }

    public CrossOverlay addCrossOverlay(CrossOverlayOptions crossOverlayOptions0) {
    }

    public GL3DModel addGL3DModel(GL3DModelOptions gL3DModelOptions0) {
        try {
            return this.a.addGLModel(gL3DModelOptions0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
    }

    public final GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions0) {
    }

    public final HeatMapLayer addHeatMapLayer(HeatMapLayerOptions heatMapLayerOptions0) {
    }

    public final Marker addMarker(MarkerOptions markerOptions0) {
    }

    public final ArrayList addMarkers(ArrayList arrayList0, boolean z) {
    }

    public MultiPointOverlay addMultiPointOverlay(MultiPointOverlayOptions multiPointOverlayOptions0) {
    }

    public final NavigateArrow addNavigateArrow(NavigateArrowOptions navigateArrowOptions0) {
    }

    public ParticleOverlay addParticleOverlay(ParticleOverlayOptions particleOverlayOptions0) {
    }

    public final Polygon addPolygon(PolygonOptions polygonOptions0) {
        try {
            return this.a.addPolygon(polygonOptions0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
    }

    public final Polyline addPolyline(PolylineOptions polylineOptions0) {
    }

    public RouteOverlay addRouteOverlay() {
    }

    public final Text addText(TextOptions textOptions0) {
    }

    public final TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions0) {
    }

    public final void animateCamera(CameraUpdate cameraUpdate0) {
        try {
            this.a.animateCamera(cameraUpdate0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public final void animateCamera(CameraUpdate cameraUpdate0, long v, CancelableCallback aMap$CancelableCallback0) {
    }

    public final void animateCamera(CameraUpdate cameraUpdate0, CancelableCallback aMap$CancelableCallback0) {
    }

    public Pair calculateZoomToSpanLevel(int v, int v1, int v2, int v3, LatLng latLng0, LatLng latLng1) {
        return this.a.calculateZoomToSpanLevel(v, v1, v2, v3, latLng0, latLng1);
    }

    public final void clear() {
    }

    public final void clear(boolean z) {
    }

    public final CameraPosition getCameraPosition() {
    }

    public final InfoWindowAnimationManager getInfoWindowAnimationManager() {
    }

    public String getMapContentApprovalNumber() {
    }

    public void getMapPrintScreen(onMapPrintScreenListener aMap$onMapPrintScreenListener0) {
    }

    public final List getMapScreenMarkers() {
    }

    public void getMapScreenShot(OnMapScreenShotListener aMap$OnMapScreenShotListener0) {
        this.a.getMapScreenShot(aMap$OnMapScreenShotListener0);
    }

    public final int getMapTextZIndex() {
    }

    public final int getMapType() {
    }

    public final float getMaxZoomLevel() {
    }

    public final float getMinZoomLevel() {
    }

    public final Location getMyLocation() {
    }

    public final MyLocationStyle getMyLocationStyle() {
    }

    public MyTrafficStyle getMyTrafficStyle() {
    }

    public long getNativeMapController() {
        try {
            return this.a.getNativeMapController();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0L;
        }
    }

    public void getP20MapCenter(IPoint iPoint0) {
    }

    public final Projection getProjection() {
    }

    public float[] getProjectionMatrix() {
    }

    public String getSatelliteImageApprovalNumber() {
    }

    public float getScalePerPixel() {
    }

    public final UiSettings getUiSettings() {
    }

    @Deprecated
    public static String getVersion() {
        return "7.3.0";
    }

    public float[] getViewMatrix() {
    }

    public float getZoomToSpanLevel(LatLng latLng0, LatLng latLng1) {
    }

    public final boolean isMyLocationEnabled() {
    }

    public boolean isTouchPoiEnable() {
    }

    public final boolean isTrafficEnabled() {
        try {
            return this.a.isTrafficEnabled();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return false;
        }
    }

    public final void moveCamera(CameraUpdate cameraUpdate0) {
    }

    public void reloadMap() {
        this.a.reloadMap();
    }

    public void removecache() {
    }

    public void removecache(OnCacheRemoveListener aMap$OnCacheRemoveListener0) {
    }

    public void resetMinMaxZoomPreference() {
    }

    public void runOnDrawFrame() {
        this.a.setRunLowFrame(false);
    }

    public void setAMapGestureListener(AMapGestureListener aMapGestureListener0) {
        this.a.setAMapGestureListener(aMapGestureListener0);
    }

    public final void setCommonInfoWindowAdapter(CommonInfoWindowAdapter aMap$CommonInfoWindowAdapter0) {
    }

    public void setCustomMapStyle(CustomMapStyleOptions customMapStyleOptions0) {
    }

    public void setCustomMapStyleID(String s) {
    }

    public void setCustomMapStylePath(String s) {
    }

    public void setCustomRenderer(CustomRenderer customRenderer0) {
        try {
            this.a.setCustomRenderer(customRenderer0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void setCustomTextureResourcePath(String s) {
    }

    public void setIndoorBuildingInfo(IndoorBuildingInfo indoorBuildingInfo0) {
    }

    public final void setInfoWindowAdapter(InfoWindowAdapter aMap$InfoWindowAdapter0) {
    }

    public final void setLoadOfflineData(boolean z) {
    }

    public final void setLocationSource(LocationSource locationSource0) {
        try {
            this.a.setLocationSource(locationSource0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void setMapCustomEnable(boolean z) {
    }

    public void setMapLanguage(String s) {
    }

    public void setMapStatusLimits(LatLngBounds latLngBounds0) {
    }

    public final void setMapTextZIndex(int v) {
    }

    public final void setMapType(int v) {
    }

    public void setMaskLayerParams(int v, int v1, int v2, int v3, int v4, long v5) {
    }

    public void setMaxZoomLevel(float f) {
        this.a.setMaxZoomLevel(f);
    }

    public void setMinZoomLevel(float f) {
    }

    public final void setMyLocationEnabled(boolean z) {
    }

    public final void setMyLocationRotateAngle(float f) {
        try {
            this.a.setMyLocationRotateAngle(f);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public final void setMyLocationStyle(MyLocationStyle myLocationStyle0) {
    }

    public final void setMyLocationType(int v) {
    }

    public void setMyTrafficStyle(MyTrafficStyle myTrafficStyle0) {
    }

    public void setNaviLabelEnable(boolean z, int v, int v1) {
    }

    public final void setOnCameraChangeListener(OnCameraChangeListener aMap$OnCameraChangeListener0) {
        try {
            this.a.setOnCameraChangeListener(aMap$OnCameraChangeListener0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public final void setOnIndoorBuildingActiveListener(OnIndoorBuildingActiveListener aMap$OnIndoorBuildingActiveListener0) {
    }

    public final void setOnInfoWindowClickListener(OnInfoWindowClickListener aMap$OnInfoWindowClickListener0) {
    }

    public final void setOnMapClickListener(OnMapClickListener aMap$OnMapClickListener0) {
    }

    public final void setOnMapLoadedListener(OnMapLoadedListener aMap$OnMapLoadedListener0) {
    }

    public final void setOnMapLongClickListener(OnMapLongClickListener aMap$OnMapLongClickListener0) {
    }

    public final void setOnMapTouchListener(OnMapTouchListener aMap$OnMapTouchListener0) {
    }

    public final void setOnMarkerClickListener(OnMarkerClickListener aMap$OnMarkerClickListener0) {
    }

    public final void setOnMarkerDragListener(OnMarkerDragListener aMap$OnMarkerDragListener0) {
    }

    public void setOnMultiPointClickListener(OnMultiPointClickListener aMap$OnMultiPointClickListener0) {
        try {
            this.a.setOnMultiPointClickListener(aMap$OnMultiPointClickListener0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public final void setOnMyLocationChangeListener(OnMyLocationChangeListener aMap$OnMyLocationChangeListener0) {
    }

    public final void setOnPOIClickListener(OnPOIClickListener aMap$OnPOIClickListener0) {
    }

    public final void setOnPolylineClickListener(OnPolylineClickListener aMap$OnPolylineClickListener0) {
        try {
            this.a.setOnPolylineClickListener(aMap$OnPolylineClickListener0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void setPointToCenter(int v, int v1) {
    }

    public void setRenderFps(int v) {
    }

    public void setRenderMode(int v) {
        this.a.setRenderMode(v);
    }

    public void setRoadArrowEnable(boolean z) {
    }

    public void setTouchPoiEnable(boolean z) {
    }

    public void setTrafficEnabled(boolean z) {
    }

    public void showBuildings(boolean z) {
        try {
            this.a.set3DBuildingEnabled(z);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void showIndoorMap(boolean z) {
    }

    public void showMapText(boolean z) {
    }

    public final void stopAnimation() {
    }
}

