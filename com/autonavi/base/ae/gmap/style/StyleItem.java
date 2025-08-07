package com.autonavi.base.ae.gmap.style;

import java.util.Map;

public class StyleItem {
    public int mainKey;
    private Map styleElements;
    private int styleTypeId;
    public int[] subKey;

    public StyleItem(int v) {
    }

    public StyleElement get(int v) {
    }

    public StyleElement[] getStyleElements() {
    }

    public boolean isValid() {
        return this.styleElements.size() > 0 && this.styleTypeId >= 0;
    }

    public void put(int v, StyleElement styleElement0) {
    }

    @Override
    public String toString() {
    }
}

