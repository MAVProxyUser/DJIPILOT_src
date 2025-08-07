package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.vos.Light;
import java.util.ArrayList;
import java.util.HashMap;

public class ManagedLightList {
    private ArrayList jWR;
    private HashMap jWS;
    private ArrayList jWT;
    private boolean[] jWU;
    private boolean[] jWV;

    public Light Id(int v) {
    }

    Light Ie(int v) {
    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Light light0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Light light0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Light light0) {
        if(this.jWR.contains(light0)) {
            return false;
        }
        if(this.jWR.size() <= 8) {
            boolean z = this.jWR.add(light0);
            int v = (int)(((Integer)this.jWT.remove(0)));
            this.jWS.put(light0, Integer.valueOf(v));
            this.jWU[v] = true;
            this.jWV[v] = true;
            return z;
        }
        throw new Error("Exceeded maximum number of Lights");
    }

    public Light[] dkl() {
    }

    boolean[] dkm() {
    }

    boolean[] dkn() {
        return this.jWU;
    }

    public void removeAll() {
    }

    public void reset() {
    }

    public int size() {
    }
}

