package com.dji.industry.pilot.flightbase.map.layer;

import android.view.View.OnTouchListener;

public interface DroneFlyLayer extends View.OnTouchListener, MapViewLayer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MapCenterLock extends Enum {
        public static final enum MapCenterLock AIRCRAFT;
        public static final enum MapCenterLock HOME;
        public static final enum MapCenterLock NONE;
        private static final MapCenterLock[] dHL;

        static {
        }

        private MapCenterLock(String s, int v) {
        }

        public static MapCenterLock valueOf(String s) {
        }

        public static MapCenterLock[] values() {
        }
    }

    void ayp();

    void ayq();

    void ayr();

    void ays();

    void ayt();

    void ayu();

    void ayv();

    void ayw();

    void ayx();

    void dP(boolean arg1);

    MapCenterLock getMapCenterLock();

    void nr(int arg1);

    void setMapCenterLock(MapCenterLock arg1);
}

