package com.autonavi.base.ae.gmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.DisplayMetrics;
import com.amap.api.mapcore.util.eq;
import com.amap.api.mapcore.util.hd;
import com.amap.api.maps.AMap.CancelableCallback;
import com.autonavi.amap.api.mapcore.IGLMapEngine;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.base.ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.autonavi.base.ae.gmap.glanimation.AdglMapAnimFling;
import com.autonavi.base.ae.gmap.glanimation.AdglMapAnimationMgr.MapAnimationListener;
import com.autonavi.base.ae.gmap.glanimation.AdglMapAnimationMgr;
import com.autonavi.base.ae.gmap.gloverlay.GLOverlayBundle;
import com.autonavi.base.ae.gmap.gloverlay.GLTextureProperty;
import com.autonavi.base.ae.gmap.style.StyleItem;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.FileUtil;
import com.autonavi.base.amap.mapcore.IAMapEngineCallback;
import com.autonavi.base.amap.mapcore.interfaces.IAMapListener;
import com.autonavi.base.amap.mapcore.maploader.AMapLoader;
import com.autonavi.base.amap.mapcore.maploader.NetworkState.NetworkChangeListener;
import com.autonavi.base.amap.mapcore.maploader.NetworkState;
import com.autonavi.base.amap.mapcore.message.AbstractGestureMapMessage;
import com.autonavi.base.amap.mapcore.tools.TextTextureGenerator;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;

public class GLMapEngine implements IGLMapEngine, IAMapEngineCallback, NetworkChangeListener {
    public static class InitParam {
        public String mConfigContent;
        public String mConfigPath;
        public String mOfflineDataPath;
        public String mP3dCrossPath;
        public String mRootPath;

    }

    public static class MapViewInitParam {
        public int engineId;
        public int height;
        public float mapZoomScale;
        public int screenHeight;
        public float screenScale;
        public int screenWidth;
        public float textScale;
        public int width;
        public int x;
        public int y;

    }

    Hashtable aMapLoaderHashtable;
    GLOverlayBundle bundle;
    private Context context;
    private GLMapState copyGLMapState;
    private boolean isEngineRenderComplete;
    boolean isGestureStep;
    boolean isMoveCameraStep;
    private List mAnimateStateMessageList;
    private List mGestureEndMessageList;
    private List mGestureMessageList;
    private IAMapDelegate mGlMapView;
    private Lock mLock;
    private IAMapListener mMapListener;
    private long mNativeMapengineInstance;
    private NetworkState mNetworkState;
    boolean mRequestDestroy;
    private AtomicInteger mRequestID;
    private List mStateMessageList;
    private TextTextureGenerator mTextTextureGenerator;
    private AdglMapAnimationMgr mapAnimationMgr;
    private int mapGestureCount;
    private Object mutLock;
    GLMapState state;
    private String userAgent;

    public GLMapEngine(Context context0, IAMapDelegate iAMapDelegate0) {

        class com.autonavi.base.ae.gmap.GLMapEngine.5 implements MapAnimationListener {
            com.autonavi.base.ae.gmap.GLMapEngine.5(GLMapEngine gLMapEngine0) {
            }

            @Override  // com.autonavi.base.ae.gmap.glanimation.AdglMapAnimationMgr$MapAnimationListener
            public void onMapAnimationFinish(CancelableCallback aMap$CancelableCallback0) {
            }
        }

    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public void OnIndoorBuildingActivity(int v, byte[] arr_b) {
    }

    static long access$000(GLMapEngine gLMapEngine0) {
    }

    static void access$100(long v, int v1) {
    }

    static void access$200(GLMapEngine gLMapEngine0, CancelableCallback aMap$CancelableCallback0) {
    }

    private float adapterDpiScale(DisplayMetrics displayMetrics0, int v, int v1, int v2) {
    }

    public void addGestureMessage(int v, AbstractGestureMapMessage abstractGestureMapMessage0, boolean z, int v1, int v2) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapEngine
    public void addGroupAnimation(int v, int v1, float f, int v2, int v3, int v4, int v5, CancelableCallback aMap$CancelableCallback0) {
    }

    public void addMessage(AbstractCameraUpdateMessage abstractCameraUpdateMessage0, boolean z) {
    }

    public String addNativeOverlay(int v, int v1, int v2) {
    }

    public void addOverlayTexture(int v, Bitmap bitmap0, int v1, int v2) {
    }

    public void addOverlayTexture(int v, GLTextureProperty gLTextureProperty0) {
    }

    public boolean canStopMapRender(int v) {
    }

    public void cancelAllAMapDownload() {
        AMapLoader aMapLoader0;
        Hashtable hashtable0;
        try {
            hashtable0 = this.aMapLoaderHashtable;
            __monitor_enter(hashtable0);
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
        try {
            Iterator iterator0 = this.aMapLoaderHashtable.entrySet().iterator();
            while(true) {
            label_3:
                if(!iterator0.hasNext()) {
                    goto label_17;
                }
                Object object0 = iterator0.next();
                aMapLoader0 = (AMapLoader)((Map.Entry)object0).getValue();
                aMapLoader0.doCancel();
                if(aMapLoader0.isFinish) {
                    goto label_3;
                }
                __monitor_enter(aMapLoader0);
                break;
            }
        }
        catch(Throwable throwable1) {
            goto label_21;
        }
        try {
            if(!aMapLoader0.isFinish) {
                aMapLoader0.notify();
                aMapLoader0.isFinish = true;
            }
            __monitor_exit(aMapLoader0);
            goto label_3;
        label_15:
            __monitor_exit(aMapLoader0);
        }
        catch(Throwable throwable2) {
            goto label_15;
        }
        try {
            throw throwable2;
        label_17:
            this.aMapLoaderHashtable.clear();
            __monitor_exit(hashtable0);
            return;
        label_21:
            __monitor_exit(hashtable0);
        }
        catch(Throwable throwable1) {
            goto label_21;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable0) {
        }
    label_24:
        throwable0.printStackTrace();
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public void cancelRequireMapData(Object object0) {
    }

    public void changeSurface(int v, int v1) {
    }

    public void clearAllMessages(int v) {
    }

    public void clearAnimations(int v, boolean z) {
    }

    public void clearAnimations(int v, boolean z, int v1) {
    }

    public void createAMapEngineWithFrame(MapViewInitParam gLMapEngine$MapViewInitParam0) {
        if(this.mNativeMapengineInstance != 0L) {
            Class class0 = GLMapEngine.class;
            synchronized(class0) {
                GLMapEngine.nativeCreateAMapEngineWithFrame(this.mNativeMapengineInstance, gLMapEngine$MapViewInitParam0.engineId, gLMapEngine$MapViewInitParam0.x, gLMapEngine$MapViewInitParam0.y, gLMapEngine$MapViewInitParam0.width, gLMapEngine$MapViewInitParam0.height, gLMapEngine$MapViewInitParam0.screenWidth, gLMapEngine$MapViewInitParam0.screenHeight, gLMapEngine$MapViewInitParam0.screenScale, gLMapEngine$MapViewInitParam0.textScale, gLMapEngine$MapViewInitParam0.mapZoomScale);
                return;
            }
        }
    }

    public void createAMapInstance(InitParam gLMapEngine$InitParam0) {
    }

    public long createOverlay(int v, int v1) {
    }

    public void destroyAMapEngine() {
    }

    public static void destroyOverlay(int v, long v1) {
    }

    private void doMapAnimationCancelCallback(CancelableCallback aMap$CancelableCallback0) {

        class com.autonavi.base.ae.gmap.GLMapEngine.2 implements Runnable {
            final CancelableCallback val$cancelableCallback;

            com.autonavi.base.ae.gmap.GLMapEngine.2(GLMapEngine gLMapEngine0, CancelableCallback aMap$CancelableCallback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void doMapAnimationFinishCallback(CancelableCallback aMap$CancelableCallback0) {
        IAMapListener iAMapListener0 = this.mMapListener;
        if(iAMapListener0 != null) {
            iAMapListener0.afterAnimation();
        }
        if(aMap$CancelableCallback0 == null) {
            return;
        }
        IAMapDelegate iAMapDelegate0 = this.mGlMapView;
        if(iAMapDelegate0 != null) {
            iAMapDelegate0.getMainHandler().post(new Runnable(aMap$CancelableCallback0) {
                final CancelableCallback val$cancelableCallback;

                {
                    GLMapEngine.this = gLMapEngine0;
                    this.val$cancelableCallback = aMap$CancelableCallback0;
                    super();
                }

                @Override
                public void run() {
                }
            });
        }
    }

    public void finishDownLoad(int v, long v1) {
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public int generateRequestId() {
    }

    private void gestureBegin() {
    }

    private void gestureEnd() {
        --this.mapGestureCount;
        if(this.mapGestureCount == 0) {
            this.recycleMessage();
        }
    }

    public int getAnimateionsCount() {
    }

    public GLMapState getCloneMapState() {
    }

    public Context getContext() {
        return this.context;
    }

    public void getCurTileIDs(int v, int[] arr_v) {
    }

    private static String getEMUI() {
        try {
            Class class0 = Class.forName("android.os.SystemProperties");
            return (String)class0.getDeclaredMethod("get", String.class).invoke(class0, "ro.build.version.emui");
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return null;
        }
    }

    public int getEngineIDWithGestureInfo(EAMapPlatformGestureInfo eAMapPlatformGestureInfo0) {
    }

    public int getEngineIDWithType(int v) {
    }

    public long getGlOverlayMgrPtr(int v) {
    }

    public boolean getIsProcessBuildingMark(int v) {
    }

    public byte[] getLabelBuffer(int v, int v1, int v2, int v3) {
    }

    public boolean getMapDataTaskIsCancel(int v, long v1) {
    }

    public int[] getMapModeState(int v, boolean z) {
        long v1 = this.mNativeMapengineInstance;
        if(v1 != 0L) {
            GLMapEngine.nativeGetMapModeState(v, v1, z);
        }
        return null;
    }

    public GLMapState getMapState(int v) {
    }

    public long getMapStateInstance(int v) {
    }

    public long getNativeInstance() {
    }

    public long getNativeMapController(int v) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapEngine
    public IGLMapState getNewMapState(int v) {
    }

    public GLOverlayBundle getOverlayBundle(int v) {
        return this.bundle;
    }

    public boolean getSrvViewStateBoolValue(int v, int v1) {
        return this.mNativeMapengineInstance == 0L ? false : GLMapEngine.nativeGetSrvViewStateBoolValue(v, this.mNativeMapengineInstance, v1);
    }

    public AbstractCameraUpdateMessage getStateMessage() {
    }

    public int getStateMessageCount() {
    }

    public String getUserAgent() {
    }

    private void initAnimation() {
        if(this.mStateMessageList.size() > 0) {
            return;
        }
        if(this.mAnimateStateMessageList.size() > 0) {
            AbstractCameraUpdateMessage abstractCameraUpdateMessage0 = (AbstractCameraUpdateMessage)this.mAnimateStateMessageList.remove(0);
            if(abstractCameraUpdateMessage0 != null) {
                abstractCameraUpdateMessage0.generateMapAnimation(this);
            }
        }
    }

    public void initNativeTexture(int v) {
    }

    private void initNetworkState() {
    }

    public void interruptAnimation() {
    }

    public boolean isEngineCreated(int v) {
    }

    public boolean isInMapAction(int v) {
    }

    public boolean isInMapAnimation(int v) {
        return this.getAnimateionsCount() > 0;
    }

    protected static native String nativeAddNativeOverlay(int arg0, long arg1, int arg2, int arg3) {
    }

    private static native boolean nativeAddOverlayTexture(int arg0, long arg1, int arg2, int arg3, float arg4, float arg5, Bitmap arg6, boolean arg7, boolean arg8) {
    }

    private static native void nativeCancelDownLoad(int arg0, long arg1, long arg2) {
    }

    private static native void nativeCreateAMapEngineWithFrame(long arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, float arg8, float arg9, float arg10) {
    }

    private static native long nativeCreateAMapInstance(String arg0, String arg1, String arg2, float arg3, float arg4, float arg5) {
    }

    protected static native long nativeCreateOverlay(int arg0, long arg1, int arg2) {
    }

    private static native void nativeDestroy(long arg0) {
    }

    private static native void nativeDestroyCurrentState(long arg0, long arg1) {
    }

    protected static native void nativeDestroyOverlay(int arg0, long arg1) {
    }

    private static native void nativeFinishDownLoad(int arg0, long arg1, long arg2) {
    }

    private static native void nativeGetCurTileIDs(int arg0, long arg1, int[] arg2, int arg3) {
    }

    private static native long nativeGetCurrentMapState(int arg0, long arg1) {
    }

    private static native long nativeGetGlOverlayMgrPtr(int arg0, long arg1) {
    }

    public static native String nativeGetMapEngineVersion(int arg0) {
    }

    private static native int[] nativeGetMapModeState(int arg0, long arg1, boolean arg2) {
    }

    public static native long nativeGetNativeMapController(int arg0, long arg1) {
    }

    private static native boolean nativeGetSrvViewStateBoolValue(int arg0, long arg1, int arg2) {
    }

    private static native void nativeInitAMapEngineCallback(long arg0, Object arg1) {
    }

    private static native void nativeInitParam(String arg0, String arg1, String arg2, String arg3) {
    }

    private static native boolean nativeIsEngineCreated(long arg0, int arg1) {
    }

    private static native void nativePopRenderState(int arg0, long arg1) {
    }

    private static native void nativePostRenderAMap(long arg0, int arg1) {
    }

    private static native void nativePushRendererState(int arg0, long arg1) {
    }

    private static native void nativeReceiveNetData(int arg0, long arg1, byte[] arg2, long arg3, int arg4) {
    }

    protected static native void nativeRemoveNativeAllOverlay(int arg0, long arg1) {
    }

    protected static native void nativeRemoveNativeOverlay(int arg0, long arg1, String arg2) {
    }

    private static native void nativeRenderAMap(long arg0, int arg1) {
    }

    private static native void nativeSelectMapPois(int arg0, long arg1, int arg2, int arg3, int arg4, byte[] arg5) {
    }

    private static native void nativeSetAllContentEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetBuildingEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetBuildingTextureEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetCustomStyleData(int arg0, long arg1, byte[] arg2, byte[] arg3) {
    }

    private static native void nativeSetCustomStyleTexture(int arg0, long arg1, byte[] arg2) {
    }

    private static native void nativeSetHighlightSubwayEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetIndoorBuildingToBeActive(int arg0, long arg1, String arg2, int arg3, String arg4) {
    }

    private static native void nativeSetIndoorEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetLabelEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native boolean nativeSetMapModeAndStyle(int arg0, long arg1, int[] arg2, boolean arg3, boolean arg4, StyleItem[] arg5) {
    }

    private static native void nativeSetNaviLabelEnable(int arg0, long arg1, boolean arg2, int arg3, int arg4) {
    }

    private static native void nativeSetNetStatus(long arg0, int arg1) {
    }

    private static native void nativeSetOfflineDataEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetParameter(int arg0, long arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
    }

    private static native void nativeSetProjectionCenter(int arg0, long arg1, float arg2, float arg3) {
    }

    private static native void nativeSetRenderListenerStatus(int arg0, long arg1) {
    }

    private static native void nativeSetRoadArrowEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetServiceViewRect(int arg0, long arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
    }

    private static native void nativeSetSetBackgroundTexture(int arg0, long arg1, byte[] arg2) {
    }

    private static native void nativeSetSimple3DEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetSkyTexture(int arg0, long arg1, byte[] arg2) {
    }

    private static native void nativeSetSrvViewStateBoolValue(int arg0, long arg1, int arg2, boolean arg3) {
    }

    private static native void nativeSetTrafficEnable(int arg0, long arg1, boolean arg2) {
    }

    private static native void nativeSetTrafficTexture(int arg0, long arg1, byte[] arg2, byte[] arg3, byte[] arg4, byte[] arg5) {
    }

    private static native void nativeSetTrafficTextureAllInOne(int arg0, long arg1, byte[] arg2) {
    }

    protected static native void nativeUpdateNativeArrowOverlay(int arg0, long arg1, String arg2, int[] arg3, int[] arg4, int arg5, int arg6, int arg7, float arg8, boolean arg9, int arg10, int arg11, int arg12) {
    }

    private static native void nativesetMapOpenLayer(int arg0, long arg1, byte[] arg2) {
    }

    public void netError(int v, long v1, int v2, int v3) {
    }

    public void netStop(int v, long v1, int v2) {
    }

    @Override  // com.autonavi.base.amap.mapcore.maploader.NetworkState$NetworkChangeListener
    public void networkStateChanged(Context context0) {

        class com.autonavi.base.ae.gmap.GLMapEngine.4 implements Runnable {
            final boolean val$isConnected;

            com.autonavi.base.ae.gmap.GLMapEngine.4(GLMapEngine gLMapEngine0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void onClearCache(int v) {
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public void onMapRender(int v, int v1) {
    }

    public void popRendererState() {
    }

    private boolean processAnimations(GLMapState gLMapState0) {
    }

    private boolean processGestureMessage(GLMapState gLMapState0) {
    }

    private boolean processMessage() {
    }

    private boolean processStateMapMessage(GLMapState gLMapState0) {
        if(this.mStateMessageList.size() <= 0) {
            if(this.isMoveCameraStep) {
                this.isMoveCameraStep = false;
            }
            return false;
        }
        this.isMoveCameraStep = true;
        if(gLMapState0 == null) {
            return false;
        }
        while(this.mStateMessageList.size() > 0) {
            AbstractCameraUpdateMessage abstractCameraUpdateMessage0 = (AbstractCameraUpdateMessage)this.mStateMessageList.remove(0);
            if(abstractCameraUpdateMessage0 == null) {
                return true;
            }
            if(abstractCameraUpdateMessage0.width == 0) {
                abstractCameraUpdateMessage0.width = this.mGlMapView.getMapWidth();
            }
            if(abstractCameraUpdateMessage0.height == 0) {
                abstractCameraUpdateMessage0.height = this.mGlMapView.getMapHeight();
            }
            gLMapState0.recalculate();
            abstractCameraUpdateMessage0.runCameraUpdate(gLMapState0);
        }
        return true;
    }

    public void pushRendererState() {
    }

    public void putResourceData(int v, byte[] arr_b) {
    }

    public void receiveNetData(int v, long v1, byte[] arr_b, int v2) {
    }

    private void recycleMessage() {
    }

    public void releaseNetworkState() {
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public void reloadMapResource(int v, String s, int v1) {
    }

    public void removeNativeAllOverlay(int v) {
    }

    public void removeNativeOverlay(int v, String s) {
        long v1 = this.mNativeMapengineInstance;
        if(v1 != 0L && s != null) {
            GLMapEngine.nativeRemoveNativeOverlay(v, v1, s);
        }
    }

    public void renderAMap() {
        if(this.mNativeMapengineInstance != 0L) {
            boolean z = this.processMessage();
            Class class0 = GLMapEngine.class;
            synchronized(class0) {
                GLMapEngine.nativeRenderAMap(this.mNativeMapengineInstance, 1);
                GLMapEngine.nativePostRenderAMap(this.mNativeMapengineInstance, 1);
            }
            this.initAnimation();
            if(z) {
                this.startCheckEngineRenderComplete();
            }
            if(!this.isEngineRenderComplete) {
                GLMapEngine.nativeSetRenderListenerStatus(1, this.mNativeMapengineInstance);
                return;
            }
        }
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public byte[] requireCharBitmap(int v, int v1, int v2) {
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public byte[] requireCharsWidths(int v, int[] arr_v, int v1, int v2) {
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public void requireMapData(int v, byte[] arr_b) {
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public int requireMapDataAsyn(int v, byte[] arr_b) {

        class com.autonavi.base.ae.gmap.GLMapEngine.1 implements Runnable {
            final AMapLoader val$mapLoader;

            com.autonavi.base.ae.gmap.GLMapEngine.1(GLMapEngine gLMapEngine0, AMapLoader aMapLoader0) {
            }

            @Override
            public void run() {
                if(GLMapEngine.this.mRequestDestroy) {
                    if(this.val$mapLoader != null && !this.val$mapLoader.isFinish) {
                        AMapLoader aMapLoader0 = this.val$mapLoader;
                        synchronized(aMapLoader0) {
                            if(!this.val$mapLoader.isFinish) {
                                this.val$mapLoader.notify();
                                this.val$mapLoader.isFinish = true;
                            }
                            return;
                        }
                    }
                    return;
                }
                if(this.val$mapLoader == null) {
                    if(this.val$mapLoader != null && !this.val$mapLoader.isFinish) {
                        AMapLoader aMapLoader1 = this.val$mapLoader;
                        synchronized(aMapLoader1) {
                            if(!this.val$mapLoader.isFinish) {
                                this.val$mapLoader.notify();
                                this.val$mapLoader.isFinish = true;
                            }
                            return;
                        }
                    }
                    return;
                }
                try {
                    this.val$mapLoader.doRequest();
                    goto label_57;
                }
                catch(Throwable throwable2) {
                }
                try {
                    hd.c(throwable2, "download Thread", "AMapLoader doRequest");
                    goto label_46;
                }
                catch(Throwable throwable3) {
                }
                AMapLoader aMapLoader2 = this.val$mapLoader;
                if(aMapLoader2 != null && !aMapLoader2.isFinish) {
                    AMapLoader aMapLoader3 = this.val$mapLoader;
                    synchronized(aMapLoader3) {
                        if(!this.val$mapLoader.isFinish) {
                            this.val$mapLoader.notify();
                            this.val$mapLoader.isFinish = true;
                        }
                    }
                }
                throw throwable3;
            label_46:
                if(this.val$mapLoader != null && !this.val$mapLoader.isFinish) {
                    AMapLoader aMapLoader4 = this.val$mapLoader;
                    synchronized(aMapLoader4) {
                        if(!this.val$mapLoader.isFinish) {
                            this.val$mapLoader.notify();
                            this.val$mapLoader.isFinish = true;
                        }
                        return;
                    }
                label_57:
                    if(this.val$mapLoader != null && !this.val$mapLoader.isFinish) {
                        AMapLoader aMapLoader5 = this.val$mapLoader;
                        synchronized(aMapLoader5) {
                            if(!this.val$mapLoader.isFinish) {
                                this.val$mapLoader.notify();
                                this.val$mapLoader.isFinish = true;
                            }
                            return;
                        }
                    }
                }
            }
        }

    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public void requireMapRender(int v, int v1, int v2) {
    }

    @Override  // com.autonavi.base.amap.mapcore.IAMapEngineCallback
    public byte[] requireMapResource(int v, String s) {
    }

    public void setAllContentEnable(int v, boolean z) {
        long v1 = this.mNativeMapengineInstance;
        if(v1 != 0L) {
            GLMapEngine.nativeSetAllContentEnable(v, v1, z);
        }
    }

    public void setBackgroundTexture(int v, byte[] arr_b) {
    }

    public void setBuildingEnable(int v, boolean z) {
        long v1 = this.mNativeMapengineInstance;
        if(v1 != 0L) {
            GLMapEngine.nativeSetBuildingEnable(v, v1, z);
        }
    }

    public void setBuildingTextureEnable(int v, boolean z) {
    }

    public void setCustomStyleData(int v, byte[] arr_b, byte[] arr_b1) {
    }

    public void setCustomStyleTexture(int v, byte[] arr_b) {
    }

    public void setHighlightSubwayEnable(int v, boolean z) {
    }

    public void setIndoorBuildingToBeActive(int v, String s, int v1, String s1) {
    }

    public void setIndoorEnable(int v, boolean z) {
    }

    public void setInternaltexture(int v, byte[] arr_b, int v1) {
    }

    public void setLabelEnable(int v, boolean z) {
    }

    public void setMapListener(IAMapListener iAMapListener0) {
    }

    public void setMapLoaderToTask(int v, long v1, AMapLoader aMapLoader0) {
    }

    public boolean setMapModeAndStyle(int v, int v1, int v2, int v3, boolean z, boolean z1, StyleItem[] arr_styleItem) {
    }

    public void setMapOpenLayer(String s) {
    }

    public void setMapState(int v, GLMapState gLMapState0) {
    }

    public void setMapState(int v, GLMapState gLMapState0, boolean z) {
        if(this.mNativeMapengineInstance != 0L) {
            if((z) && (this.mGlMapView != null && this.mGlMapView.getMapConfig() != null)) {
                this.mGlMapView.checkMapState(gLMapState0);
            }
            this.mLock.lock();
            try {
                gLMapState0.setNativeMapengineState(v, this.mNativeMapengineInstance);
            }
            catch(Throwable throwable0) {
                this.mLock.unlock();
                throw throwable0;
            }
            this.mLock.unlock();
            return;
        }
    }

    public boolean setNativeMapModeAndStyle(int v, int v1, int v2, int v3, boolean z, boolean z1, StyleItem[] arr_styleItem) {
    }

    public void setNaviLabelEnable(int v, boolean z, int v1, int v2) {
    }

    public void setOfflineDataEnable(int v, boolean z) {
    }

    public void setOvelayBundle(int v, GLOverlayBundle gLOverlayBundle0) {
        this.bundle = gLOverlayBundle0;
    }

    public void setParamater(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    public void setProjectionCenter(int v, int v1, int v2) {
    }

    public void setRoadArrowEnable(int v, boolean z) {
    }

    public void setServiceViewRect(int v, int v1, int v2, int v3, int v4, int v5, int v6) {
    }

    public void setSimple3DEnable(int v, boolean z) {
    }

    public void setSkyTexture(int v, byte[] arr_b) {
    }

    public void setSrvViewStateBoolValue(int v, int v1, boolean z) {
    }

    public void setTrafficEnable(int v, boolean z) {
    }

    public void setTrafficStyle(int v, int v1, int v2, int v3, int v4) {
    }

    public void setTrafficStyle(int v, int v1, int v2, int v3, int v4, boolean z) {
        if(this.mNativeMapengineInstance != 0L) {
            byte[] arr_b = FileUtil.readFileContentsFromAssets(this.context, "map_assets/tmc_allinone.data");
            if(z) {
                byte[] arr_b1 = eq.a(arr_b, new int[]{v3, v4, v2, v1});
                GLMapEngine.nativeSetTrafficTextureAllInOne(v, this.mNativeMapengineInstance, arr_b1);
                return;
            }
            GLMapEngine.nativeSetTrafficTextureAllInOne(v, this.mNativeMapengineInstance, arr_b);
        }
    }

    public void startCheckEngineRenderComplete() {
        this.isEngineRenderComplete = false;
    }

    public void startMapSlidAnim(int v, Point point0, float f, float f1) {
        if(point0 == null) {
            return;
        }
        try {
            this.clearAnimations(v, true);
            GLMapState gLMapState0 = this.getCloneMapState();
            gLMapState0.reset();
            gLMapState0.recalculate();
            float f2 = Math.abs(f);
            float f3 = Math.abs(f1);
            int v1 = Float.compare(f2, f3);
            if(((v1 <= 0 ? f3 : f2) > 12000.0f)) {
                if(v1 > 0) {
                    f = f > 0.0f ? 12000.0f : -12000.0f;
                    f1 *= 12000.0f / f2;
                }
                else {
                    f *= 12000.0f / f3;
                    f1 = f1 > 0.0f ? 12000.0f : -12000.0f;
                }
            }
            int v2 = this.mGlMapView.getMapWidth() >> 1;
            int v3 = this.mGlMapView.getMapHeight() >> 1;
            if(this.mGlMapView.isUseAnchor()) {
                v2 = this.mGlMapView.getMapConfig().getAnchorX();
                v3 = this.mGlMapView.getMapConfig().getAnchorY();
            }
            AdglMapAnimFling adglMapAnimFling0 = new AdglMapAnimFling(500, v2, v3);
            adglMapAnimFling0.setPositionAndVelocity(f, f1);
            adglMapAnimFling0.commitAnimation(gLMapState0);
            this.mapAnimationMgr.addAnimation(adglMapAnimFling0, null);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void startPivotZoomRotateAnim(int v, Point point0, float f, int v1, int v2) {
    }

    public void updateNativeArrowOverlay(int v, String s, int[] arr_v, int[] arr_v1, int v1, int v2, int v3, float f, int v4, int v5, int v6, boolean z) {
    }
}

