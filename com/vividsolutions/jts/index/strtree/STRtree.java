package com.vividsolutions.jts.index.strtree;

import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.index.ItemVisitor;
import com.vividsolutions.jts.index.SpatialIndex;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class STRtree extends AbstractSTRtree implements SpatialIndex {
    private IntersectsOp iFl;
    private Comparator iFn;
    private Comparator iFo;

    public STRtree() {
    }

    public STRtree(int v) {
    }

    @Override  // com.vividsolutions.jts.index.strtree.AbstractSTRtree
    protected AbstractNode DT(int v) {
    }

    private double Kkkkkkkkk(double f, double f1) {
        return (f + f1) / 2.0;
    }

    protected List[] Wwwwwwwwwwwwwwwwww(List list0, int v) {
        int v1 = (int)Math.ceil(((double)list0.size()) / ((double)v));
        List[] arr_list = new List[v];
        Iterator iterator0 = list0.iterator();
        for(int v2 = 0; v2 < v; ++v2) {
            arr_list[v2] = new ArrayList();
            for(int v3 = 0; (iterator0.hasNext()) && v3 < v1; ++v3) {
                Object object0 = iterator0.next();
                arr_list[v2].add(((Boundable)object0));
            }
        }
        return arr_list;
    }

    protected List Wwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    @Override  // com.vividsolutions.jts.index.strtree.AbstractSTRtree
    protected List Wwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    private double Wwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
    }

    private double Wwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(STRtree sTRtree0, Envelope envelope0) {
    }

    @Override  // com.vividsolutions.jts.index.SpatialIndex
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
    }

    @Override  // com.vividsolutions.jts.index.SpatialIndex
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, Object object0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(STRtree sTRtree0, Envelope envelope0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List[] arr_list, int v) {
    }

    @Override  // com.vividsolutions.jts.index.SpatialIndex
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, ItemVisitor itemVisitor0) {
    }

    @Override  // com.vividsolutions.jts.index.SpatialIndex
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, Object object0) {
    }

    @Override  // com.vividsolutions.jts.index.strtree.AbstractSTRtree
    public int cHG() {
        return super.cHG();
    }

    @Override  // com.vividsolutions.jts.index.strtree.AbstractSTRtree
    protected IntersectsOp cHX() {
    }

    @Override  // com.vividsolutions.jts.index.strtree.AbstractSTRtree
    protected Comparator getComparator() {
    }

    @Override  // com.vividsolutions.jts.index.strtree.AbstractSTRtree
    public int size() {
    }
}

