package com.mapbox.mapboxsdk.style.sources;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;

public class CustomGeometrySource extends Source {
    static class GeometryTileRequest implements Runnable {
        private final AtomicBoolean cancelled;
        private final TileID ipA;
        private final Map ipB;
        private final Map ipC;
        private final WeakReference ipD;
        private final GeometryTileProvider ipv;

        GeometryTileRequest(TileID customGeometrySource$TileID0, GeometryTileProvider geometryTileProvider0, Map map0, Map map1, CustomGeometrySource customGeometrySource0, AtomicBoolean atomicBoolean0) {
        }

        private Boolean cBs() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public void run() {
        }
    }

    static class TileID {
        public int x;
        public int y;
        public int z;

        TileID(int v, int v1, int v2) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    public static final String THREAD_PREFIX;
    public static final int ipr;
    private static final AtomicInteger ips;
    private final Lock ipt;
    private ThreadPoolExecutor ipu;
    private GeometryTileProvider ipv;
    private final Map ipw;
    private final Map ipx;

    static {
    }

    public CustomGeometrySource(String s, CustomGeometrySourceOptions customGeometrySourceOptions0, GeometryTileProvider geometryTileProvider0) {
    }

    public CustomGeometrySource(String s, GeometryTileProvider geometryTileProvider0) {
    }

    public List Cccccccccc(Expression expression0) {
    }

    public void Kkkkkkkkk(int v, int v1, int v2) {
        this.nativeInvalidateTile(v, v1, v2);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(LatLngBounds latLngBounds0) {
    }

    static ThreadPoolExecutor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomGeometrySource customGeometrySource0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryTileRequest customGeometrySource$GeometryTileRequest0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TileID customGeometrySource$TileID0, FeatureCollection featureCollection0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomGeometrySource customGeometrySource0, TileID customGeometrySource$TileID0, FeatureCollection featureCollection0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, FeatureCollection featureCollection0) {
    }

    static AtomicInteger cBr() {
    }

    private void cancelTile(int v, int v1, int v2) {
    }

    private void fetchTile(int v, int v1, int v2) {
        AtomicBoolean atomicBoolean0 = new AtomicBoolean(false);
        TileID customGeometrySource$TileID0 = new TileID(v, v1, v2);
        GeometryTileRequest customGeometrySource$GeometryTileRequest0 = new GeometryTileRequest(customGeometrySource$TileID0, this.ipv, this.ipw, this.ipx, this, atomicBoolean0);
        Map map0 = this.ipw;
        synchronized(map0) {
            Map map1 = this.ipx;
            synchronized(map1) {
                if(this.ipu.getQueue().contains(customGeometrySource$GeometryTileRequest0)) {
                    this.ipu.remove(customGeometrySource$GeometryTileRequest0);
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customGeometrySource$GeometryTileRequest0);
                }
                else if(this.ipx.containsKey(customGeometrySource$TileID0)) {
                    this.ipw.put(customGeometrySource$TileID0, customGeometrySource$GeometryTileRequest0);
                }
                else {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customGeometrySource$GeometryTileRequest0);
                }
            }
            return;
        }
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    protected native void initialize(String arg1, Object arg2) {
    }

    private boolean isCancelled(int v, int v1, int v2) {
        TileID customGeometrySource$TileID0 = new TileID(v, v1, v2);
        return ((AtomicBoolean)this.ipx.get(customGeometrySource$TileID0)).get();
    }

    private native void nativeInvalidateBounds(LatLngBounds arg1) {
    }

    private native void nativeInvalidateTile(int arg1, int arg2, int arg3) {
    }

    private native void nativeSetTileData(int arg1, int arg2, int arg3, FeatureCollection arg4) {
    }

    private native Feature[] querySourceFeatures(Object[] arg1) {
    }

    private void releaseThreads() {
    }

    private void startThreads() {
        this.ipt.lock();
        try {
            if(this.ipu != null && !this.ipu.isShutdown()) {
                this.ipu.shutdownNow();
            }
            this.ipu = new ThreadPoolExecutor(4, 4, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() {
                final int ipy;
                final CustomGeometrySource ipz;
                final AtomicInteger threadCount;

                @Override
                public Thread newThread(Runnable runnable0) {
                    return new Thread(runnable0, String.format(Locale.US, "%s-%d-%d", "CustomGeom", ((int)this.ipy), this.threadCount.getAndIncrement()));
                }
            });
        }
        catch(Throwable throwable0) {
            this.ipt.unlock();
            throw throwable0;
        }
        this.ipt.unlock();
    }
}

