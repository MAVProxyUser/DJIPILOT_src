package com.vividsolutions.jts.geom;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class GeometryCollectionIterator implements Iterator {
    private boolean iCy;
    private GeometryCollectionIterator iCz;
    private int index;
    private int max;
    private Geometry parent;

    public GeometryCollectionIterator(Geometry geometry0) {
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Object next() {
        if(this.iCy) {
            this.iCy = false;
            return this.parent;
        }
        GeometryCollectionIterator geometryCollectionIterator0 = this.iCz;
        if(geometryCollectionIterator0 != null) {
            if(geometryCollectionIterator0.hasNext()) {
                return this.iCz.next();
            }
            this.iCz = null;
        }
        int v = this.index;
        if(v < this.max) {
            this.index = v + 1;
            Object object0 = this.parent.getGeometryN(v);
            if((object0 instanceof GeometryCollection)) {
                this.iCz = new GeometryCollectionIterator(((GeometryCollection)object0));
                return this.iCz.next();
            }
            return object0;
        }
        throw new NoSuchElementException();
    }

    @Override
    public void remove() {
    }
}

