package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.geom.Location;

public class TopologyLocation {
    int[] iEl;

    public TopologyLocation(int v) {
        this.init(1);
        this.iEl[0] = v;
    }

    public TopologyLocation(int v, int v1, int v2) {
    }

    public TopologyLocation(TopologyLocation topologyLocation0) {
    }

    public TopologyLocation(int[] arr_v) {
    }

    public void DH(int v) {
    }

    public void DI(int v) {
    }

    public boolean DJ(int v) {
    }

    public void Dy(int v) {
    }

    public void Kk(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TopologyLocation topologyLocation0) {
        int[] arr_v = this.iEl;
        if(topologyLocation0.iEl.length > arr_v.length) {
            this.iEl = new int[]{arr_v[0], -1, -1};
        }
        for(int v = 0; true; ++v) {
            int[] arr_v1 = this.iEl;
            if(v >= arr_v1.length) {
                return;
            }
            if(arr_v1[v] == -1) {
                int[] arr_v2 = topologyLocation0.iEl;
                if(v < arr_v2.length) {
                    arr_v1[v] = arr_v2[v];
                }
            }
        }
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TopologyLocation topologyLocation0, int v) {
    }

    public void bq(int v, int v1) {
    }

    public void cHn() {
    }

    public boolean cHp() {
    }

    public boolean cHw() {
    }

    public boolean cHx() {
    }

    public int[] cHy() {
    }

    public int get(int v) {
    }

    private void init(int v) {
        this.iEl = new int[v];
        this.DH(-1);
    }

    public boolean isNull() {
    }

    @Override
    public String toString() {
        StringBuffer stringBuffer0 = new StringBuffer();
        int[] arr_v = this.iEl;
        if(arr_v.length > 1) {
            stringBuffer0.append(Location.Dl(arr_v[1]));
        }
        stringBuffer0.append(Location.Dl(this.iEl[0]));
        int[] arr_v1 = this.iEl;
        if(arr_v1.length > 1) {
            stringBuffer0.append(Location.Dl(arr_v1[2]));
        }
        return stringBuffer0.toString();
    }
}

