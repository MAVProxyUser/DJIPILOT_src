package com.vividsolutions.jts.geomgraph;

public class Label {
    TopologyLocation[] iEf;

    public Label(int v) {
    }

    public Label(int v, int v1) {
    }

    public Label(int v, int v1, int v2) {
        this.iEf = new TopologyLocation[2];
        TopologyLocation[] arr_topologyLocation = this.iEf;
        arr_topologyLocation[0] = new TopologyLocation(v, v1, v2);
        TopologyLocation[] arr_topologyLocation1 = this.iEf;
        arr_topologyLocation1[1] = new TopologyLocation(v, v1, v2);
    }

    public Label(int v, int v1, int v2, int v3) {
    }

    public Label(Label label0) {
    }

    public boolean DA(int v) {
    }

    public boolean DB(int v) {
    }

    public void DC(int v) {
    }

    public int Dx(int v) {
    }

    public void Dy(int v) {
    }

    public boolean Dz(int v) {
        return this.iEf[v].cHw();
    }

    public void Kkk(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0) {
    }

    public static Label Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0, int v) {
    }

    public int bm(int v, int v1) {
    }

    public void bq(int v, int v1) {
    }

    public void br(int v, int v1) {
    }

    public void bs(int v, int v1) {
        this.iEf[v].Dy(v1);
    }

    public boolean bt(int v, int v1) {
    }

    public void cHn() {
    }

    public int cHo() {
        int v = this.iEf[0].isNull() ? 0 : 1;
        return this.iEf[1].isNull() ? v : v + 1;
    }

    public boolean cHp() {
    }

    public boolean isNull(int v) {
    }

    @Override
    public String toString() {
    }
}

