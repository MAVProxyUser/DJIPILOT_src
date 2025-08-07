package com.vividsolutions.jts.io;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.MultiLineString;
import com.vividsolutions.jts.geom.MultiPoint;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.geom.PrecisionModel;
import java.io.IOException;
import java.io.Reader;
import java.io.StreamTokenizer;
import java.io.StringReader;
import java.util.ArrayList;

public class WKTReader {
    private static final String COMMA;
    private static final String cTK;
    private GeometryFactory iDT;
    private static final String iFS;
    private static final String iFT;
    private StreamTokenizer iFU;
    private PrecisionModel precisionModel;

    public WKTReader() {
    }

    public WKTReader(GeometryFactory geometryFactory0) {
        this.iDT = geometryFactory0;
        this.precisionModel = geometryFactory0.getPrecisionModel();
    }

    private Point[] Wwwwwwwww(Coordinate[] arr_coordinate) {
    }

    public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reader reader0) throws ParseException {
    }

    private MultiLineString cIA() throws IOException, ParseException {
    }

    private MultiPolygon cIB() throws IOException, ParseException {
        if(this.cIp().equals("EMPTY")) {
            return this.iDT.createMultiPolygon(new Polygon[0]);
        }
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(this.cIz());
        for(String s = this.cIq(); s.equals(","); s = this.cIq()) {
            arrayList0.add(this.cIz());
        }
        return this.iDT.createMultiPolygon(((Polygon[])arrayList0.toArray(new Polygon[arrayList0.size()])));
    }

    private GeometryCollection cIC() throws IOException, ParseException {
    }

    private Coordinate cIm() throws IOException, ParseException {
    }

    private boolean cIn() throws IOException {
    }

    private double cIo() throws IOException, ParseException {
        if(this.iFU.nextToken() != -3) {
            this.sU("number");
            return 0.0;
        }
        try {
            return Double.parseDouble(this.iFU.sval);
        }
        catch(NumberFormatException unused_ex) {
            throw new ParseException("Invalid number: " + this.iFU.sval);
        }
    }

    private String cIp() throws IOException, ParseException {
    }

    private String cIq() throws IOException, ParseException {
    }

    private String cIr() throws IOException, ParseException {
    }

    private String cIs() throws IOException, ParseException {
    }

    private String cIt() {
    }

    private Geometry cIu() throws IOException, ParseException {
    }

    private Point cIv() throws IOException, ParseException {
    }

    private LineString cIw() throws IOException, ParseException {
        return this.iDT.createLineString(this.getCoordinates());
    }

    private LinearRing cIx() throws IOException, ParseException {
    }

    private MultiPoint cIy() throws IOException, ParseException {
    }

    private Polygon cIz() throws IOException, ParseException {
    }

    private Coordinate[] getCoordinates() throws IOException, ParseException {
        if(this.cIp().equals("EMPTY")) {
            return new Coordinate[0];
        }
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(this.cIm());
        for(String s = this.cIq(); s.equals(","); s = this.cIq()) {
            arrayList0.add(this.cIm());
        }
        return (Coordinate[])arrayList0.toArray(new Coordinate[arrayList0.size()]);
    }

    public Geometry sT(String s) throws ParseException {
        Geometry geometry0;
        StringReader stringReader0 = new StringReader(s);
        try {
            geometry0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stringReader0);
        }
        catch(Throwable throwable0) {
            stringReader0.close();
            throw throwable0;
        }
        stringReader0.close();
        return geometry0;
    }

    private void sU(String s) throws ParseException {
    }
}

