package com.vividsolutions.jts.io;

import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class WKBWriter {
    private byte[] buf;
    private int byteOrder;
    private int iFP;
    private ByteArrayOutputStream iFQ;
    private OutStream iFR;

    public WKBWriter() {
    }

    public WKBWriter(int v) {
    }

    public WKBWriter(int v, int v1) {
    }

    private static char DW(int v) {
    }

    public static String Illllllll(byte[] arr_b) {
    }

    public byte[] Wwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OutStream outStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, GeometryCollection geometryCollection0, OutStream outStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OutStream outStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, int v, boolean z, OutStream outStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, boolean z, OutStream outStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, OutStream outStream0) throws IOException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(outStream0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, outStream0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineString0.getCoordinateSequence(), true, outStream0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, OutStream outStream0) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, OutStream outStream0) throws IOException {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(outStream0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3, outStream0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polygon0.getNumInteriorRing() + 1, outStream0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polygon0.getExteriorRing().getCoordinateSequence(), true, outStream0);
        for(int v = 0; v < polygon0.getNumInteriorRing(); ++v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polygon0.getInteriorRingN(v).getCoordinateSequence(), true, outStream0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutStream outStream0) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, OutStream outStream0) throws IOException {
    }
}

