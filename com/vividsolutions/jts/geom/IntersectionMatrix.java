package com.vividsolutions.jts.geom;

public class IntersectionMatrix implements Cloneable {
    private int[][] matrix;

    public IntersectionMatrix() {
    }

    public IntersectionMatrix(IntersectionMatrix intersectionMatrix0) {
    }

    public IntersectionMatrix(String s) {
    }

    public void Dk(int v) {
    }

    public void Kkkkkkk(int v, int v1, int v2) {
    }

    public void Kkkkkkkk(int v, int v1, int v2) {
        int[][] arr2_v = this.matrix;
        if(arr2_v[v][v1] < v2) {
            arr2_v[v][v1] = v2;
        }
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, char c) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntersectionMatrix intersectionMatrix0) {
    }

    public boolean bh(int v, int v1) {
    }

    public boolean bi(int v, int v1) {
    }

    public boolean bj(int v, int v1) {
    }

    public boolean bk(int v, int v1) {
        if(v == 0 && v1 == 0 || v == 2 && v1 == 2) {
            return (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[0][0], 'T')) && (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[0][2], 'T')) && (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[2][0], 'T'));
        }
        return v == 1 && v1 == 1 ? this.matrix[0][0] == 1 && (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[0][2], 'T')) && (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[2][0], 'T')) : false;
    }

    public boolean cFW() {
    }

    public boolean cFX() {
        return this.cFW() ^ 1;
    }

    public boolean cFY() {
    }

    public boolean cFZ() {
    }

    public boolean cGa() {
        return ((IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[0][0], 'T')) || (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[0][1], 'T')) || (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[1][0], 'T')) || (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[1][1], 'T'))) && (this.matrix[0][2] == -1 && this.matrix[1][2] == -1);
    }

    public IntersectionMatrix cGb() {
    }

    public int get(int v, int v1) {
    }

    public boolean isContains() {
        return (IntersectionMatrix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.matrix[0][0], 'T')) && (this.matrix[2][0] == -1 && this.matrix[2][1] == -1);
    }

    public boolean matches(String s) {
    }

    public void sR(String s) {
    }

    public void set(int v, int v1, int v2) {
        this.matrix[v][v1] = v2;
    }

    public void set(String s) {
        for(int v = 0; v < s.length(); ++v) {
            int[] arr_v = this.matrix[v / 3];
            arr_v[v % 3] = Dimension.Wwwwwwwwwwwwwwwwwwwwwwwww(s.charAt(v));
        }
    }

    @Override
    public String toString() {
    }
}

