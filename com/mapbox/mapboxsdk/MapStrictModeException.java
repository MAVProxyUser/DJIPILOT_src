package com.mapbox.mapboxsdk;

class MapStrictModeException extends RuntimeException {
    MapStrictModeException(String s) {
        super(String.format("Map detected an error that would fail silently otherwise: %s", s));
    }
}

