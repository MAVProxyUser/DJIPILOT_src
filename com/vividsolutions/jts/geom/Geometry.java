package com.vividsolutions.jts.geom;

import com.vividsolutions.jts.algorithm.CentroidArea;
import com.vividsolutions.jts.algorithm.CentroidLine;
import com.vividsolutions.jts.algorithm.CentroidPoint;
import com.vividsolutions.jts.algorithm.InteriorPointArea;
import com.vividsolutions.jts.algorithm.InteriorPointLine;
import com.vividsolutions.jts.algorithm.InteriorPointPoint;
import com.vividsolutions.jts.operation.valid.IsValidOp;
import com.vividsolutions.jts.util.Assert;
import java.io.Serializable;
import java.util.Collection;

public abstract class Geometry implements Serializable, Cloneable, Comparable {
    protected int SRID;
    protected Envelope envelope;
    protected final GeometryFactory factory;
    private static final Class[] iCo;
    private static final GeometryComponentFilter iCp;
    static Class iCq;
    static Class iCr;
    static Class iCs;
    static Class iCt;
    static Class iCu;
    static Class iCv;
    static Class iCw;
    static Class iCx;
    private static final long serialVersionUID;
    private Object userData;

    static {
        Class[] arr_class = new Class[8];
        Class class0 = Geometry.iCq;
        if(class0 == null) {
            class0 = Geometry.class$("com.vividsolutions.jts.geom.Point");
            Geometry.iCq = class0;
        }
        arr_class[0] = class0;
        Class class1 = Geometry.iCr;
        if(class1 == null) {
            class1 = Geometry.class$("com.vividsolutions.jts.geom.MultiPoint");
            Geometry.iCr = class1;
        }
        arr_class[1] = class1;
        Class class2 = Geometry.iCs;
        if(class2 == null) {
            class2 = Geometry.class$("com.vividsolutions.jts.geom.LineString");
            Geometry.iCs = class2;
        }
        arr_class[2] = class2;
        Class class3 = Geometry.iCt;
        if(class3 == null) {
            class3 = Geometry.class$("com.vividsolutions.jts.geom.LinearRing");
            Geometry.iCt = class3;
        }
        arr_class[3] = class3;
        Class class4 = Geometry.iCu;
        if(class4 == null) {
            class4 = Geometry.class$("com.vividsolutions.jts.geom.MultiLineString");
            Geometry.iCu = class4;
        }
        arr_class[4] = class4;
        Class class5 = Geometry.iCv;
        if(class5 == null) {
            class5 = Geometry.class$("com.vividsolutions.jts.geom.Polygon");
            Geometry.iCv = class5;
        }
        arr_class[5] = class5;
        Class class6 = Geometry.iCw;
        if(class6 == null) {
            class6 = Geometry.class$("com.vividsolutions.jts.geom.MultiPolygon");
            Geometry.iCw = class6;
        }
        arr_class[6] = class6;
        Class class7 = Geometry.iCx;
        if(class7 == null) {
            class7 = Geometry.class$("com.vividsolutions.jts.geom.GeometryCollection");
            Geometry.iCx = class7;
        }
        arr_class[7] = class7;
        Geometry.iCo = arr_class;
        Geometry.iCp = new Geometry.1();
    }

    public Geometry(GeometryFactory geometryFactory0) {
    }

    protected static boolean Wwww(Object[] arr_object) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    protected static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry[] arr_geometry) {
    }

    protected abstract int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, CoordinateSequenceComparator arg2);

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, double f) {
    }

    public abstract void apply(CoordinateFilter arg1);

    public abstract void apply(CoordinateSequenceFilter arg1);

    public abstract void apply(GeometryComponentFilter arg1);

    public abstract void apply(GeometryFilter arg1);

    public Geometry buffer(double f) {
    }

    public Geometry buffer(double f, int v) {
    }

    public Geometry buffer(double f, int v, int v1) {
    }

    protected void cFS() {
    }

    protected abstract Envelope cFT();

    private int cFU() {
        for(int v = 0; true; ++v) {
            Class[] arr_class = Geometry.iCo;
            if(v >= arr_class.length) {
                break;
            }
            if(arr_class[v].isInstance(this)) {
                return v;
            }
        }
        Assert.sV(("Class not supported: " + this.getClass()));
        return -1;
    }

    static Class class$(String s) {
    }

    @Override
    public Object clone() {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public int compareTo(Object object0, CoordinateSequenceComparator coordinateSequenceComparator0) {
    }

    public boolean contains(Geometry geometry0) {
    }

    public Geometry convexHull() {
    }

    public boolean coveredBy(Geometry geometry0) {
    }

    public boolean covers(Geometry geometry0) {
    }

    private Point createPointFromInternalCoord(Coordinate coordinate0, Geometry geometry0) {
    }

    public boolean crosses(Geometry geometry0) {
    }

    public Geometry difference(Geometry geometry0) {
    }

    public boolean disjoint(Geometry geometry0) {
    }

    public double distance(Geometry geometry0) {
    }

    public boolean equals(Geometry geometry0) {
    }

    public boolean equalsExact(Geometry geometry0) {
    }

    public abstract boolean equalsExact(Geometry arg1, double arg2);

    protected abstract int ey(Object arg1);

    public void geometryChanged() {
        this.apply(Geometry.iCp);
    }

    public double getArea() {
        return 0.0;
    }

    public abstract Geometry getBoundary();

    public abstract int getBoundaryDimension();

    public Point getCentroid() {
        if(this.isEmpty()) {
            return null;
        }
        int v = this.getDimension();
        if(v == 0) {
            CentroidPoint centroidPoint0 = new CentroidPoint();
            centroidPoint0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            return this.createPointFromInternalCoord(centroidPoint0.cFB(), this);
        }
        if(v == 1) {
            CentroidLine centroidLine0 = new CentroidLine();
            centroidLine0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            return this.createPointFromInternalCoord(centroidLine0.cFB(), this);
        }
        CentroidArea centroidArea0 = new CentroidArea();
        centroidArea0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        return this.createPointFromInternalCoord(centroidArea0.cFB(), this);
    }

    public abstract Coordinate getCoordinate();

    public abstract Coordinate[] getCoordinates();

    public abstract int getDimension();

    public Geometry getEnvelope() {
        return this.getFactory().toGeometry(this.getEnvelopeInternal());
    }

    public Envelope getEnvelopeInternal() {
    }

    public GeometryFactory getFactory() {
    }

    public Geometry getGeometryN(int v) {
    }

    public abstract String getGeometryType();

    public Point getInteriorPoint() {
        int v = this.getDimension();
        if(v == 0) {
            return this.createPointFromInternalCoord(new InteriorPointPoint(this).cFD(), this);
        }
        return v == 1 ? this.createPointFromInternalCoord(new InteriorPointLine(this).cFD(), this) : this.createPointFromInternalCoord(new InteriorPointArea(this).cFD(), this);
    }

    public double getLength() {
    }

    public int getNumGeometries() {
    }

    public abstract int getNumPoints();

    public PrecisionModel getPrecisionModel() {
        return this.factory.getPrecisionModel();
    }

    public int getSRID() {
    }

    public Object getUserData() {
    }

    public Geometry intersection(Geometry geometry0) {
    }

    public boolean intersects(Geometry geometry0) {
    }

    public abstract boolean isEmpty();

    public boolean isRectangle() {
    }

    public boolean isSimple() {
    }

    public boolean isValid() {
        return new IsValidOp(this).isValid();
    }

    public boolean isWithinDistance(Geometry geometry0, double f) {
    }

    public abstract void normalize();

    public boolean overlaps(Geometry geometry0) {
        return this.getEnvelopeInternal().intersects(geometry0.getEnvelopeInternal()) ? this.relate(geometry0).bk(this.getDimension(), geometry0.getDimension()) : false;
    }

    public IntersectionMatrix relate(Geometry geometry0) {
    }

    public boolean relate(Geometry geometry0, String s) {
    }

    public void setSRID(int v) {
    }

    public void setUserData(Object object0) {
        this.userData = object0;
    }

    public Geometry symDifference(Geometry geometry0) {
    }

    @Override
    public String toString() {
        return this.toText();
    }

    public String toText() {
    }

    public boolean touches(Geometry geometry0) {
    }

    public Geometry union(Geometry geometry0) {
    }

    public boolean within(Geometry geometry0) {
        return geometry0.contains(this);
    }
}

