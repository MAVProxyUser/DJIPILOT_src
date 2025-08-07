package com.drew.metadata.tiff;

import com.drew.imaging.tiff.TiffHandler;
import com.drew.lang.Rational;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.StringValue;
import java.util.Stack;

public abstract class DirectoryTiffHandler implements TiffHandler {
    private final Stack hTm;
    protected Directory hTn;
    protected final Metadata hTo;

    protected DirectoryTiffHandler(Metadata metadata0) {
    }

    protected void Kkkkkkkkkkkkkkkkkk(Class class0) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, double[] arr_f) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float[] arr_f) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int[] arr_v) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short[] arr_v) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte b) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rational rational0) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, StringValue stringValue0) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
        this.hTn.setInt(v, ((int)v1));
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int[] arr_v) {
        this.hTn.Wwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_v);
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long[] arr_v) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rational[] arr_rational) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short[] arr_v) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void aD(int v, int v1) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void aE(int v, int v1) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void aF(int v, int v1) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void ccP() {
    }

    private Directory cno() {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void pn(String s) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void po(String s) {
        this.cno().pr(s);
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void setDouble(int v, double f) {
    }

    @Override  // com.drew.imaging.tiff.TiffHandler
    public void setFloat(int v, float f) {
    }
}

