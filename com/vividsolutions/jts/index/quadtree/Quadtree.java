package com.vividsolutions.jts.index.quadtree;

import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.index.ItemVisitor;
import com.vividsolutions.jts.index.SpatialIndex;
import java.util.List;

public class Quadtree implements SpatialIndex {
    private double iEN;
    private Root iFe;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
    }

    @Override  // com.vividsolutions.jts.index.SpatialIndex
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0) {
    }

    @Override  // com.vividsolutions.jts.index.SpatialIndex
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, Object object0) {
    }

    public static Envelope Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, double f) {
    }

    @Override  // com.vividsolutions.jts.index.SpatialIndex
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, ItemVisitor itemVisitor0) {
    }

    @Override  // com.vividsolutions.jts.index.SpatialIndex
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Envelope envelope0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(envelope0);
        Envelope envelope1 = Quadtree.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(envelope0, this.iEN);
        this.iFe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(envelope1, object0);
    }

    public int cHG() {
    }

    public List cHR() {
    }

    public int size() {
    }
}

