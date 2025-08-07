package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.algorithm.BoundaryNodeRule;
import com.vividsolutions.jts.geom.Coordinate;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public abstract class EdgeEndStar {
    protected Map iDF;
    protected List iDG;
    private int[] iDH;

    private boolean Ds(int v) {
    }

    void Dt(int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd edgeEnd0) {
        this.iterator();
        for(int v = 0; v < this.iDG.size(); ++v) {
            if(((EdgeEnd)this.iDG.get(v)) == edgeEnd0) {
                return v;
            }
        }
        return -1;
    }

    public EdgeEnd Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd edgeEnd0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundaryNodeRule boundaryNodeRule0) {
    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Coordinate coordinate0, GeometryGraph[] arr_geometryGraph) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd arg1);

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd edgeEnd0, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph[] arr_geometryGraph) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_geometryGraph[0].cHi());
        this.Dt(0);
        this.Dt(1);
        boolean[] arr_z = {false, false};
        Iterator iterator0 = this.iterator();
    label_5:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Label label0 = ((EdgeEnd)object0).cGz();
            int v = 0;
            while(true) {
                if(v >= 2) {
                    continue label_5;
                }
                if((label0.DB(v)) && label0.Dx(v) == 1) {
                    arr_z[v] = true;
                }
                ++v;
            }
        }
        Iterator iterator1 = this.iterator();
    label_15:
        while(iterator1.hasNext()) {
            Object object1 = iterator1.next();
            EdgeEnd edgeEnd0 = (EdgeEnd)object1;
            Label label1 = edgeEnd0.cGz();
            int v1 = 0;
            while(true) {
                if(v1 >= 2) {
                    continue label_15;
                }
                if(label1.Dz(v1)) {
                    label1.bs(v1, (arr_z[v1] ? 2 : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, edgeEnd0.getCoordinate(), arr_geometryGraph)));
                }
                ++v1;
            }
        }
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph geometryGraph0) {
    }

    public List cGS() {
        if(this.iDG == null) {
            this.iDG = new ArrayList(this.iDF.values());
        }
        return this.iDG;
    }

    public Coordinate getCoordinate() {
    }

    public int getDegree() {
        return this.iDF.size();
    }

    public Iterator iterator() {
        return this.cGS().iterator();
    }
}

