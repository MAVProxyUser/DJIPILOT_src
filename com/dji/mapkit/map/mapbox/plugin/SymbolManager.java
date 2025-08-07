package com.dji.mapkit.map.mapbox.plugin;

import com.mapbox.geojson.FeatureCollection;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.PropertyFactory;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import com.mapbox.mapboxsdk.style.layers.SymbolLayer;
import com.mapbox.mapboxsdk.style.sources.GeoJsonOptions;
import java.util.List;

public class SymbolManager extends AnnotationManager {
    private static final String hbA;
    private static final String hbB;
    private static final String hbC;
    private static final String hbD;
    private static final String hbE;
    private static final String hbF;
    private static final String hbG;
    private static final String hbH;
    private static final String hbI;
    private static final String hbJ;
    private static final String hbK;
    private static final String hbL;
    private static final String hbM;
    private static final String hbN;
    private static final String hbo;
    private static final String hbp;
    private static final String hbq;
    private static final String hbr;
    private static final String hbs;
    private static final String hbt;
    private static final String hbu;
    private static final String hbv;
    private static final String hbw;
    private static final String hbx;
    private static final String hby;
    private static final String hbz;

    public SymbolManager(MapView mapView0, MapboxMap mapboxMap0, Style style0) {
    }

    SymbolManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, CoreElementProvider coreElementProvider0, String s, GeoJsonOptions geoJsonOptions0) {
    }

    public SymbolManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s) {
        this(mapView0, mapboxMap0, style0, s, null);
    }

    public SymbolManager(MapView mapView0, MapboxMap mapboxMap0, Style style0, String s, GeoJsonOptions geoJsonOptions0) {
    }

    public void O00000(Float float0) {
        PropertyValue propertyValue0 = PropertyFactory.Zzzzzzzzzz(float0);
        this.gZV.put("text-padding", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public void O000000(Float float0) {
    }

    public void O0000000(Float float0) {
        PropertyValue propertyValue0 = PropertyFactory.Xxxxx(float0);
        this.gZV.put("text-line-height", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public void O00000000(Float float0) {
    }

    public void O000000000(Float float0) {
    }

    public void Wwwwwwwwwwwwwww(String[] arr_s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float[] arr_float) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Float[] arr_float) {
        PropertyValue propertyValue0 = PropertyFactory.Wwwwwwwwwwwwwwwwwwwww(arr_float);
        this.gZV.put("icon-translate", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float[] arr_float) {
        PropertyValue propertyValue0 = PropertyFactory.Wwwwwwwwwwwwwwwww(arr_float);
        this.gZV.put("icon-text-fit-padding", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0) {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    String bVI() {
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    void bVJ() {
    }

    public Expression bWa() {
        return ((SymbolLayer)this.gZY).bWa();
    }

    public Float bXA() {
    }

    public String[] bXB() {
    }

    public Float bXC() {
    }

    public Float bXD() {
    }

    public Boolean bXE() {
        return (Boolean)((SymbolLayer)this.gZY).cAD().value;
    }

    public Boolean bXF() {
    }

    public Boolean bXG() {
    }

    public Boolean bXH() {
        return (Boolean)((SymbolLayer)this.gZY).cAI().value;
    }

    public Float[] bXI() {
    }

    public String bXJ() {
    }

    public Float[] bXK() {
    }

    public String bXL() {
    }

    public String bXm() {
    }

    public Float bXn() {
    }

    public Boolean bXo() {
    }

    public Boolean bXp() {
    }

    public Boolean bXq() {
    }

    public Boolean bXr() {
        return (Boolean)((SymbolLayer)this.gZY).cAb().value;
    }

    public String bXs() {
    }

    public String bXt() {
    }

    public Float[] bXu() {
    }

    public Float bXv() {
    }

    public Boolean bXw() {
        return (Boolean)((SymbolLayer)this.gZY).cAj().value;
    }

    public String bXx() {
    }

    public String bXy() {
        return (String)((SymbolLayer)this.gZY).cAn().value;
    }

    public String bXz() {
    }

    public void dA(Boolean boolean0) {
        PropertyValue propertyValue0 = PropertyFactory.dN(boolean0);
        this.gZV.put("icon-keep-upright", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public void dB(Boolean boolean0) {
    }

    public void dC(Boolean boolean0) {
    }

    public void dD(Boolean boolean0) {
    }

    public void dE(Boolean boolean0) {
        PropertyValue propertyValue0 = PropertyFactory.dR(boolean0);
        this.gZV.put("text-optional", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public void dw(Boolean boolean0) {
    }

    public void dx(Boolean boolean0) {
    }

    public void dy(Boolean boolean0) {
    }

    public void dz(Boolean boolean0) {
    }

    public void nX(String s) {
        PropertyValue propertyValue0 = PropertyFactory.rT(s);
        this.gZV.put("symbol-placement", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public void nY(String s) {
        PropertyValue propertyValue0 = PropertyFactory.rV(s);
        this.gZV.put("icon-rotation-alignment", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public void nZ(String s) {
        PropertyValue propertyValue0 = PropertyFactory.rW(s);
        this.gZV.put("icon-text-fit", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    @Override  // com.dji.mapkit.map.mapbox.plugin.AnnotationManager
    protected void nq(String s) {
        switch(s) {
            case "icon-anchor": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Uuuuuu(Expression.qT("icon-anchor"))});
                return;
            }
            case "icon-color": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Illll(Expression.qT("icon-color"))});
                return;
            }
            case "icon-halo-blur": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Il(Expression.qT("icon-halo-blur"))});
                return;
            }
            case "icon-halo-color": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Illl(Expression.qT("icon-halo-color"))});
                return;
            }
            case "icon-halo-width": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Ill(Expression.qT("icon-halo-width"))});
                return;
            }
            case "icon-image": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Uuuuuuuuuuu(Expression.qT("icon-image"))});
                return;
            }
            case "icon-offset": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Uuuuuuu(Expression.qT("icon-offset"))});
                return;
            }
            case "icon-opacity": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Illlll(Expression.qT("icon-opacity"))});
                return;
            }
            case "icon-rotate": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Uuuuuuuuuu(Expression.qT("icon-rotate"))});
                return;
            }
            case "icon-size": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Lll(Expression.qT("icon-size"))});
                return;
            }
            case "symbol-sort-key": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Lllllllll(Expression.qT("symbol-sort-key"))});
                return;
            }
            case "text-anchor": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Xxx(Expression.qT("text-anchor"))});
                return;
            }
            case "text-color": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.IIllllll(Expression.qT("text-color"))});
                return;
            }
            case "text-field": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Uu(Expression.qT("text-field"))});
                return;
            }
            case "text-font": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Xxxxxxxxxxx(Expression.qT("text-font"))});
                return;
            }
            case "text-halo-blur": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.IIlll(Expression.qT("text-halo-blur"))});
                return;
            }
            case "text-halo-color": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.IIlllll(Expression.qT("text-halo-color"))});
                return;
            }
            case "text-halo-width": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.IIllll(Expression.qT("text-halo-width"))});
                return;
            }
            case "text-justify": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Xxxxxx(Expression.qT("text-justify"))});
                return;
            }
            case "text-letter-spacing": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Xxxxxxx(Expression.qT("text-letter-spacing"))});
                return;
            }
            case "text-max-width": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Xxxxxxxxx(Expression.qT("text-max-width"))});
                return;
            }
            case "text-offset": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Zzzzzz(Expression.qT("text-offset"))});
                return;
            }
            case "text-opacity": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.IIlllllll(Expression.qT("text-opacity"))});
                return;
            }
            case "text-radial-offset": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Xxxxx(Expression.qT("text-radial-offset"))});
                return;
            }
            case "text-rotate": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Zzzzzzzzzz(Expression.qT("text-rotate"))});
                return;
            }
            case "text-size": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Xxxxxxxxxx(Expression.qT("text-size"))});
                return;
            }
            case "text-transform": {
                ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{PropertyFactory.Zzzzzzz(Expression.qT("text-transform"))});
                return;
            }
            default: {
                return;
            }
        }
    }

    public List nt(String s) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection.fromJson(s));
    }

    public void oa(String s) {
        PropertyValue propertyValue0 = PropertyFactory.rZ(s);
        this.gZV.put("icon-pitch-alignment", propertyValue0);
        ((SymbolLayer)this.gZY).Wwwwwwwwwwwwwwwwwwwwwwwwwww(new PropertyValue[]{propertyValue0});
    }

    public void ob(String s) {
    }

    public void oc(String s) {
    }

    public void od(String s) {
    }

    public void oe(String s) {
    }
}

