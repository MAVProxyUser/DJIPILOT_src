package com.vividsolutions.jts.io;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.MultiLineString;
import com.vividsolutions.jts.geom.MultiPoint;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.geom.PrecisionModel;
import com.vividsolutions.jts.util.Assert;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DecimalFormat;

public class WKTWriter {
    private int iFP;
    private static int iFV;
    private DecimalFormat iFW;
    private boolean iFX;
    private int iFY;
    private String iFZ;
    private boolean isFormatted;
    private int level;

    static {
    }

    public WKTWriter() {
    }

    public WKTWriter(int v) {
    }

    public void DX(int v) {
        this.iFY = v;
    }

    public void DY(int v) {
    }

    private String IIlll(double f) {
    }

    public String Wwwwwwwwwwwwww(Geometry geometry0) {
    }

    public String Wwwwwwwwwwwwwww(Geometry geometry0) {
        StringWriter stringWriter0 = new StringWriter();
        try {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0, this.isFormatted, stringWriter0);
            return stringWriter0.toString();
        }
        catch(IOException unused_ex) {
            Assert.cLn();
            return stringWriter0.toString();
        }
    }

    public static String Wwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0) {
    }

    private static DecimalFormat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrecisionModel precisionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, int v, Writer writer0, PrecisionModel precisionModel0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryCollection geometryCollection0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPoint multiPoint0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0, int v, Writer writer0) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Writer writer0) throws IOException {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, int v, Writer writer0, PrecisionModel precisionModel0) throws IOException {
        writer0.write("POINT ");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, v, writer0, precisionModel0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, int v, boolean z, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, boolean z, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryCollection geometryCollection0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, int v, boolean z, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLineString multiLineString0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLineString multiLineString0, int v, boolean z, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPoint multiPoint0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, int v, Writer writer0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, int v, boolean z, Writer writer0) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Writer writer0) throws IOException {
    }

    public void dc(boolean z) {
        this.isFormatted = z;
    }
}

