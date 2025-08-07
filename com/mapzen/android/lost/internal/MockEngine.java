package com.mapzen.android.lost.internal;

import android.content.Context;
import android.location.Location;
import java.io.File;

public class MockEngine extends LocationEngine {
    public static final String isF;
    private File isG;
    private TraceThreadFactory isH;
    protected TraceThread isI;
    private Location ish;

    public MockEngine(Context context0, Callback locationEngine$Callback0, TraceThreadFactory traceThreadFactory0) {
    }

    public void Illllllllllllllllllllll(File file0) {
    }

    public void Wwwwwwwwwwwwww(Location location0) {
    }

    public File cCM() {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine
    protected void disable() {
        TraceThread traceThread0 = this.isI;
        if(traceThread0 != null) {
            traceThread0.cancel();
        }
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine
    protected void enable() {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine
    public Location getLastLocation() {
    }

    @Override  // com.mapzen.android.lost.internal.LocationEngine
    public boolean isProviderEnabled(String s) {
    }
}

