package com.mapzen.android.lost.internal;

import android.content.Context;
import android.location.Location;
import java.io.File;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

class TraceThread extends Thread {
    private boolean canceled;
    private final Context context;
    private final File isG;
    private static final String isO;
    private static final String isP;
    private static final String isQ;
    private static final String isR;
    private Location isS;
    private final MockEngine isT;
    private final SleepFactory isU;

    TraceThread(Context context0, File file0, MockEngine mockEngine0, SleepFactory sleepFactory0) {
    }

    private void Wwwwwwwwwwwww(Location location0) {

        class com.mapzen.android.lost.internal.TraceThread.1 implements Runnable {
            final Location isV;
            final TraceThread isW;

            com.mapzen.android.lost.internal.TraceThread.1(Location location0) {
                TraceThread.this = traceThread0;
                this.isV = location0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    static MockEngine Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TraceThread traceThread0) {
        return traceThread0.isT;
    }

    private Location Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NodeList nodeList0, NodeList nodeList1, int v) {
        Node node0 = nodeList0.item(v);
        String s = node0.getAttributes().getNamedItem("lat").getNodeValue();
        String s1 = node0.getAttributes().getNamedItem("lon").getNodeValue();
        Location location0 = new Location("mock");
        location0.setLatitude(Double.parseDouble(s));
        location0.setLongitude(Double.parseDouble(s1));
        location0.setTime(System.currentTimeMillis());
        if(nodeList1.item(v) != null && nodeList1.item(v).getFirstChild() != null) {
            location0.setSpeed(Float.parseFloat(nodeList1.item(v).getFirstChild().getNodeValue()));
        }
        Location location1 = this.isS;
        if(location1 != null) {
            location0.setBearing(location1.bearingTo(location0));
        }
        this.isS = location0;
        return location0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NodeList nodeList0, NodeList nodeList1) {
        if(nodeList0 != null) {
            for(int v = 0; v < nodeList0.getLength(); ++v) {
                this.Wwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nodeList0, nodeList1, v));
                this.cCS();
            }
        }
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TraceThread traceThread0) {
    }

    private void cCS() {
    }

    public void cancel() {
        this.canceled = true;
        this.interrupt();
    }

    public boolean isCanceled() {
    }

    @Override
    public void run() {
    }
}

