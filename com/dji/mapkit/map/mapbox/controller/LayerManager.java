package com.dji.mapkit.map.mapbox.controller;

import .r8.java8methods.utility.Integer.hashCode.II;
import android.util.SparseArray;
import com.dji.mapkit.map.mapbox.core.MapboxMapView;
import com.dji.mapkit.map.mapbox.plugin.CircleManager;
import com.dji.mapkit.map.mapbox.plugin.FillManager;
import com.dji.mapkit.map.mapbox.plugin.SymbolManager;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LayerManager {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    public static final class ZLayer {
        private final int index;
        private final String layerId;

        public ZLayer(int v, String s) {
        }

        public final int component1() {
        }

        public final String component2() {
        }

        public final ZLayer copy(int v, String s) {
        }

        public static ZLayer copy$default(ZLayer layerManager$ZLayer0, int v, String s, int v1, Object object0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public final int getIndex() {
        }

        public final String getLayerId() {
        }

        @Override
        public int hashCode() {
            int v = .r8.java8methods.utility.Integer.hashCode.II.hashCode(this.index) * 0x1F;
            return this.layerId == null ? v : v + this.layerId.hashCode();
        }

        @Override
        public String toString() {
        }
    }

    private List bcF;
    private Style gYR;
    public static final String gZA;
    public static final Companion gZB;
    private final SparseArray gZm;
    private final SparseArray gZn;
    private final SparseArray gZo;
    private final SparseArray gZp;
    private final SparseArray gZq;
    private final SparseArray gZr;
    private final ArrayList gZs;
    private final ArrayList gZt;
    private Set gZu;
    private Set gZv;
    private Set gZw;
    private final MapboxMapView gZx;
    private final MapboxMap gZy;
    public static final String gZz;

    static {
        LayerManager.gZB = new Companion(null);
    }

    public LayerManager(MapboxMapView mapboxMapView0, MapboxMap mapboxMap0, Style style0) {
    }

    public final CustomLineManager Kkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    public final SymbolManager Kkkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Style style0) {
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZLayer layerManager$ZLayer0) {
    }

    public final Set bVl() {
    }

    public final Set bVm() {
    }

    public final Set bVn() {
    }

    public final String bVo() {
    }

    private final void bVp() {
    }

    private final void bVq() {
    }

    public final MapboxMapView bVr() {
    }

    public final Style bVs() {
    }

    public final MapboxMap getMapboxMap() {
    }

    public final boolean nm(String s) {
    }

    public final void nn(String s) {
    }

    public final void no(String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "id");
        this.gZt.remove(s);
    }

    public final void onStyleLoaded(Style style0) {
    }

    public final List ua() {
    }

    public final SymbolManager yE(int v) {
    }

    public final CustomLineManager yF(int v) {
    }

    public final FillManager yG(int v) {
        CustomFillManager customFillManager0 = (CustomFillManager)this.gZq.get(v);
        if(customFillManager0 != null) {
            return customFillManager0;
        }
        Style style0 = this.gYR;
        String s = this.yI(v);
        CustomFillManager customFillManager1 = new CustomFillManager(this.gZx, this.gZy, style0, s);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ZLayer(v, customFillManager1.getLayerId()));
        this.gZq.put(v, customFillManager1);
        return customFillManager1;
    }

    public final CircleManager yH(int v) {
    }

    private final String yI(int v) {
        int v1 = this.gZs.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(((ZLayer)this.gZs.get(v2)).getIndex() > v) {
                return ((ZLayer)this.gZs.get(v2)).getLayerId();
            }
        }
        return "top-layer-id";
    }
}

