package androidx.coordinatorlayout.widget;

import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools.Pool;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public final class DirectedAcyclicGraph {
    private final Pool II;
    private final SimpleArrayMap IJ;
    private final ArrayList IK;
    private final HashSet IL;

    public boolean Wwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0, HashSet hashSet0) {
    }

    public void clear() {
        int v = this.IJ.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ArrayList arrayList0 = (ArrayList)this.IJ.valueAt(v1);
            if(arrayList0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0);
            }
        }
        this.IJ.clear();
    }

    public boolean contains(Object object0) {
        return this.IJ.containsKey(object0);
    }

    public ArrayList er() {
        this.IK.clear();
        this.IL.clear();
        int v = this.IJ.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.IJ.keyAt(v1), this.IK, this.IL);
        }
        return this.IK;
    }

    private ArrayList es() {
        ArrayList arrayList0 = (ArrayList)this.II.acquire();
        return arrayList0 == null ? new ArrayList() : arrayList0;
    }

    int size() {
    }
}

