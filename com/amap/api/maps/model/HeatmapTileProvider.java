package com.amap.api.maps.model;

import android.graphics.Bitmap;
import com.amap.api.mapcore.util.du;
import com.autonavi.amap.mapcore.DPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class HeatmapTileProvider implements TileProvider {
    public static class Builder {
        private Collection data;
        private Gradient gradient;
        private double opacity;
        private int radius;

        public Builder() {
            this.radius = 12;
            this.gradient = HeatmapTileProvider.DEFAULT_GRADIENT;
            this.opacity = 0.6;
        }

        static Collection a(Builder heatmapTileProvider$Builder0) {
        }

        public HeatmapTileProvider build() {
        }

        static double d(Builder heatmapTileProvider$Builder0) {
        }

        public Builder data(Collection collection0) {
        }

        public Builder gradient(Gradient gradient0) {
        }

        public Builder radius(int v) {
        }

        public Builder transparency(double f) {
        }

        public Builder weightedData(Collection collection0) {
        }
    }

    public static final Gradient DEFAULT_GRADIENT;
    private static final int[] DEFAULT_GRADIENT_COLORS;
    private static final float[] DEFAULT_GRADIENT_START_POINTS;
    private static final int DEFAULT_MAX_ZOOM;
    private static final int DEFAULT_MIN_ZOOM;
    public static final double DEFAULT_OPACITY;
    public static final int DEFAULT_RADIUS;
    private static final int MAX_RADIUS;
    private static final int MAX_ZOOM_LEVEL;
    private static final int MIN_RADIUS;
    private static final int SCREEN_SIZE;
    private static final int TILE_DIM;
    private du mBounds;
    private int[] mColorMap;
    private Collection mData;
    private Gradient mGradient;
    private double[] mKernel;
    private double[] mMaxIntensity;
    private double mOpacity;
    private int mRadius;
    private a mTree;

    static {
    }

    private HeatmapTileProvider(Builder heatmapTileProvider$Builder0) {
        this.mData = Builder.a(heatmapTileProvider$Builder0);
        this.mRadius = heatmapTileProvider$Builder0.radius;
        this.mGradient = heatmapTileProvider$Builder0.gradient;
        if(this.mGradient == null || !this.mGradient.isAvailable()) {
            this.mGradient = HeatmapTileProvider.DEFAULT_GRADIENT;
        }
        this.mOpacity = Builder.d(heatmapTileProvider$Builder0);
        this.mKernel = HeatmapTileProvider.a(this.mRadius, ((double)this.mRadius) / 3.0);
        this.a(this.mGradient);
        this.c(this.mData);
    }

    HeatmapTileProvider(Builder heatmapTileProvider$Builder0, com.amap.api.maps.model.HeatmapTileProvider.1 heatmapTileProvider$10) {
    }

    static double a(Collection collection0, du du0, int v, int v1) {
    }

    static Bitmap a(double[][] arr2_f, int[] arr_v, double f) {
    }

    static du a(Collection collection0) {
    }

    private static Tile a(Bitmap bitmap0) {
    }

    private void a(Gradient gradient0) {
    }

    private double[] a(int v) {
    }

    static double[] a(int v, double f) {
    }

    static double[][] a(double[][] arr2_f, double[] arr_f) {
    }

    static Collection b(Collection collection0) {
    }

    private void c(Collection collection0) {
    }

    private static Collection d(Collection collection0) {
    }

    @Override  // com.amap.api.maps.model.TileProvider
    public Tile getTile(int v, int v1, int v2) {
        double f7;
        double f = 1.0 / Math.pow(2.0, v2);
        double f1 = ((double)this.mRadius) * f / 256.0;
        double f2 = (2.0 * f1 + f) / ((double)(this.mRadius * 2 + 0x100));
        double f3 = ((double)v) * f - f1;
        double f4 = ((double)(v + 1)) * f + f1;
        double f5 = ((double)v1) * f - f1;
        double f6 = ((double)(v1 + 1)) * f + f1;
        Collection collection0 = new ArrayList();
        if((f3 < 0.0)) {
            du du0 = new du(f3 + 1.0, 1.0, f5, f6);
            collection0 = this.mTree.a(du0);
            f7 = -1.0;
        }
        else if((f4 > 1.0)) {
            du du1 = new du(0.0, f4 - 1.0, f5, f6);
            collection0 = this.mTree.a(du1);
            f7 = 1.0;
        }
        else {
            f7 = 0.0;
        }
        du du2 = new du(f3, f4, f5, f6);
        if(!du2.a(new du(this.mBounds.a - f1, this.mBounds.c + f1, this.mBounds.b - f1, this.mBounds.d + f1))) {
            return TileProvider.NO_TILE;
        }
        Collection collection1 = this.mTree.a(du2);
        if(collection1.isEmpty()) {
            return TileProvider.NO_TILE;
        }
        double[][] arr2_f = new double[this.mRadius * 2 + 0x100][this.mRadius * 2 + 0x100];
        for(Iterator iterator0 = collection1.iterator(); iterator0.hasNext(); iterator0 = iterator0) {
            Object object0 = iterator0.next();
            DPoint dPoint0 = ((WeightedLatLng)object0).getPoint();
            int v3 = (int)((dPoint0.x - f3) / f2);
            int v4 = (int)((dPoint0.y - f5) / f2);
            double[] arr_f = arr2_f[v3];
            arr_f[v4] += ((WeightedLatLng)object0).intensity;
        }
        for(Iterator iterator1 = collection0.iterator(); iterator1.hasNext(); iterator1 = iterator1) {
            Object object1 = iterator1.next();
            DPoint dPoint1 = ((WeightedLatLng)object1).getPoint();
            int v5 = (int)((dPoint1.x + f7 - f3) / f2);
            int v6 = (int)((dPoint1.y - f5) / f2);
            double[] arr_f1 = arr2_f[v5];
            arr_f1[v6] += ((WeightedLatLng)object1).intensity;
        }
        return HeatmapTileProvider.a(HeatmapTileProvider.a(HeatmapTileProvider.a(arr2_f, this.mKernel), this.mColorMap, this.mMaxIntensity[v2]));
    }

    @Override  // com.amap.api.maps.model.TileProvider
    public int getTileHeight() {
    }

    @Override  // com.amap.api.maps.model.TileProvider
    public int getTileWidth() {
        return 0x100;
    }

    class com.amap.api.maps.model.HeatmapTileProvider.1 {
    }

}

