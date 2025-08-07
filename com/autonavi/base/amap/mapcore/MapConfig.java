package com.autonavi.base.amap.mapcore;

import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IMapConfig;
import java.util.concurrent.atomic.AtomicInteger;

public class MapConfig implements IMapConfig, Cloneable {
    public static final int DEFAULT_RATIO;
    private static final int GEO_POINT_ZOOM;
    public static final float MAX_ZOOM;
    public static final float MAX_ZOOM_INDOOR;
    public static final float MIN_ZOOM;
    public static final int MSG_ACTION_ONBASEPOICLICK;
    public static final int MSG_ACTION_ONMAPCLICK;
    public static final int MSG_AUTH_FAILURE;
    public static final int MSG_CALLBACK_MAPLOADED;
    public static final int MSG_CALLBACK_ONTOUCHEVENT;
    public static final int MSG_CALLBACK_SCREENSHOT;
    public static final int MSG_CAMERAUPDATE_CHANGE;
    public static final int MSG_CAMERAUPDATE_FINISH;
    public static final int MSG_COMPASSVIEW_CHANGESTATE;
    public static final int MSG_INFOWINDOW_UPDATE;
    public static final int MSG_TILEOVERLAY_REFRESH;
    public static final int MSG_ZOOMVIEW_CHANGESTATE;
    private static final int TILE_SIZE_POW;
    private int anchorX;
    private int anchorY;
    private volatile double changeGridRatio;
    private volatile double changeRatio;
    private AtomicInteger changedCounter;
    private int customBackgroundColor;
    private String customTextureResourcePath;
    private Rectangle geoRectangle;
    private int gridX;
    private int gridY;
    private boolean isBearingChanged;
    private boolean isBuildingEnable;
    private boolean isCenterChanged;
    private boolean isCustomStyleEnabled;
    private boolean isHideLogoEnable;
    private boolean isIndoorEnable;
    private boolean isMapTextEnable;
    private boolean isNeedUpdateMapRectNextFrame;
    private boolean isNeedUpdateZoomControllerState;
    private boolean isProFunctionAuthEnable;
    private boolean isSetLimitZoomLevel;
    private boolean isTiltChanged;
    private boolean isTouchPoiEnable;
    private boolean isTrafficEnabled;
    private boolean isUseProFunction;
    private boolean isWorldMapEnable;
    private boolean isZoomChanged;
    MapConfig lastMapconfig;
    private IPoint[] limitIPoints;
    private LatLngBounds limitLatLngBounds;
    private String mCustomStyleID;
    private String mCustomStylePath;
    private String mMapLanguage;
    private int mMapStyleMode;
    private int mMapStyleState;
    private int mMapStyleTime;
    private DPoint mapGeoCenter;
    private int mapHeight;
    private float mapPerPixelUnitLength;
    private FPoint[] mapRect;
    private int mapWidth;
    private float mapZoomScale;
    public float maxZoomLevel;
    public float minZoomLevel;
    float[] mvpMatrix;
    float[] projectionMatrix;
    private float sC;
    private float sR;
    private double sX;
    private double sY;
    private float sZ;
    private float skyHeight;
    int[] tilsIDs;
    float[] viewMatrix;

    public MapConfig(boolean z) {
        this.maxZoomLevel = 20.0f;
        this.minZoomLevel = 3.0f;
        this.mapRect = null;
        this.geoRectangle = new Rectangle();
        this.isIndoorEnable = false;
        this.isBuildingEnable = true;
        this.isMapTextEnable = true;
        this.isTrafficEnabled = false;
        this.isCustomStyleEnabled = false;
        this.sX = 221010267.0;
        this.sY = 101697799.0;
        this.mapGeoCenter = new DPoint(221010267.0, 101697799.0);
        this.sZ = 10.0f;
        this.sC = 0.0f;
        this.sR = 0.0f;
        this.lastMapconfig = null;
        this.isCenterChanged = false;
        this.isZoomChanged = false;
        this.isTiltChanged = false;
        this.isBearingChanged = false;
        this.isNeedUpdateZoomControllerState = false;
        this.isNeedUpdateMapRectNextFrame = false;
        this.mMapStyleMode = 0;
        this.mMapStyleTime = 0;
        this.mMapStyleState = 0;
        this.anchorX = 0;
        this.mMapLanguage = "zh_cn";
        this.isHideLogoEnable = false;
        this.isWorldMapEnable = false;
        this.isTouchPoiEnable = true;
        this.viewMatrix = new float[16];
        this.projectionMatrix = new float[16];
        this.mvpMatrix = new float[16];
        this.tilsIDs = new int[100];
        this.anchorY = 0;
        this.isProFunctionAuthEnable = true;
        this.isUseProFunction = false;
        this.customBackgroundColor = -1;
        this.mapZoomScale = 1.0f;
        this.changedCounter = new AtomicInteger(0);
        this.changeRatio = 1.0;
        this.changeGridRatio = 1.0;
        this.gridX = 0;
        this.gridY = 0;
        if(z) {
            this.lastMapconfig = new MapConfig(false);
            this.lastMapconfig.setGridXY(0, 0);
            this.lastMapconfig.setSX(0.0);
            this.lastMapconfig.setSY(0.0);
            this.lastMapconfig.setSZ(0.0f);
            this.lastMapconfig.setSC(0.0f);
            this.lastMapconfig.setSR(0.0f);
        }
    }

    public void addChangedCounter() {
        this.changedCounter.incrementAndGet();
    }

    private void changeRatio() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapConfig
    public int getAnchorX() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapConfig
    public int getAnchorY() {
    }

    public double getChangeGridRatio() {
        return this.changeGridRatio;
    }

    public double getChangeRatio() {
    }

    public int getChangedCounter() {
    }

    public int[] getCurTileIds() {
    }

    public int getCustomBackgroundColor() {
    }

    public String getCustomStyleID() {
    }

    public String getCustomStylePath() {
    }

    public String getCustomTextureResourcePath() {
    }

    public Rectangle getGeoRectangle() {
    }

    protected int getGridX() {
    }

    protected int getGridY() {
    }

    public IPoint[] getLimitIPoints() {
    }

    public LatLngBounds getLimitLatLngBounds() {
    }

    public DPoint getMapGeoCenter() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapConfig
    public int getMapHeight() {
    }

    public String getMapLanguage() {
    }

    public float getMapPerPixelUnitLength() {
    }

    public FPoint[] getMapRect() {
    }

    public int getMapStyleMode() {
    }

    public int getMapStyleState() {
    }

    public int getMapStyleTime() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapConfig
    public int getMapWidth() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapConfig
    public float getMapZoomScale() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapConfig
    public float getMaxZoomLevel() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapConfig
    public float getMinZoomLevel() {
    }

    public float[] getMvpMatrix() {
    }

    public float[] getProjectionMatrix() {
    }

    public float getSC() {
    }

    public float getSR() {
        return this.sR;
    }

    public double getSX() {
    }

    public double getSY() {
        return this.sY;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IMapConfig
    public float getSZ() {
    }

    public float getSkyHeight() {
    }

    public float[] getViewMatrix() {
    }

    public boolean isBearingChanged() {
    }

    public boolean isBuildingEnable() {
    }

    public boolean isCustomStyleEnable() {
    }

    public boolean isHideLogoEnable() {
    }

    public boolean isIndoorEnable() {
    }

    public boolean isMapStateChange() {
    }

    public boolean isMapTextEnable() {
    }

    public boolean isNeedUpdateZoomControllerState() {
        return this.isNeedUpdateZoomControllerState;
    }

    public boolean isProFunctionAuthEnable() {
    }

    public boolean isSetLimitZoomLevel() {
    }

    public boolean isTiltChanged() {
    }

    public boolean isTouchPoiEnable() {
        return this.isTouchPoiEnable;
    }

    public boolean isTrafficEnabled() {
    }

    public boolean isUseProFunction() {
    }

    public boolean isWorldMapEnable() {
    }

    public boolean isZoomChanged() {
        return this.isZoomChanged;
    }

    public void resetChangedCounter() {
    }

    public void resetMinMaxZoomPreference() {
    }

    public void setAnchorX(int v) {
        this.anchorX = v;
    }

    public void setAnchorY(int v) {
    }

    public void setBuildingEnable(boolean z) {
    }

    public void setCustomBackgroundColor(int v) {
        this.customBackgroundColor = v;
    }

    public void setCustomStyleEnable(boolean z) {
    }

    public void setCustomStyleID(String s) {
        this.mCustomStyleID = s;
    }

    public void setCustomStylePath(String s) {
    }

    public void setCustomTextureResourcePath(String s) {
    }

    protected void setGridXY(int v, int v1) {
    }

    public void setHideLogoEnble(boolean z) {
    }

    public void setIndoorEnable(boolean z) {
        this.isIndoorEnable = z;
    }

    public void setLimitIPoints(IPoint[] arr_iPoint) {
    }

    public void setLimitLatLngBounds(LatLngBounds latLngBounds0) {
    }

    public void setMapHeight(int v) {
    }

    public void setMapLanguage(String s) {
    }

    public void setMapPerPixelUnitLength(float f) {
        this.mapPerPixelUnitLength = f;
    }

    public void setMapRect(FPoint[] arr_fPoint) {
    }

    public void setMapStyleMode(int v) {
        this.mMapStyleMode = v;
    }

    public void setMapStyleState(int v) {
    }

    public void setMapStyleTime(int v) {
    }

    public void setMapTextEnable(boolean z) {
    }

    public void setMapWidth(int v) {
    }

    public void setMapZoomScale(float f) {
    }

    public void setMaxZoomLevel(float f) {
    }

    public void setMinZoomLevel(float f) {
    }

    public void setProFunctionAuthEnable(boolean z) {
        this.isProFunctionAuthEnable = z;
    }

    public void setSC(float f) {
    }

    public void setSR(float f) {
    }

    public void setSX(double f) {
    }

    public void setSY(double f) {
        MapConfig mapConfig0 = this.lastMapconfig;
        if(mapConfig0 != null) {
            mapConfig0.setSY(this.sY);
        }
        this.sY = f;
        this.mapGeoCenter.x = this.sY;
    }

    public void setSZ(float f) {
    }

    public void setSkyHeight(float f) {
    }

    public void setTouchPoiEnable(boolean z) {
    }

    public void setTrafficEnabled(boolean z) {
    }

    public void setUseProFunction(boolean z) {
        this.isUseProFunction = z;
    }

    public void setWorldMapEnable(boolean z) {
        this.isWorldMapEnable = z;
    }

    @Override
    public String toString() {
    }

    public void updateFinalMatrix() {
    }

    public void updateMapRectNextFrame(boolean z) {
    }
}

