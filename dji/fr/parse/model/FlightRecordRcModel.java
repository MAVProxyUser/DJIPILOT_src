package dji.fr.parse.model;

public class FlightRecordRcModel {
    private int jhu;
    private int jhv;
    private int jhw;
    private int jhx;
    private boolean jhy;
    private int jhz;

    public void FL(int v) {
    }

    public void FM(int v) {
    }

    public void FN(int v) {
    }

    public void FO(int v) {
    }

    public void FP(int v) {
    }

    public boolean cUg() {
    }

    public int cUh() {
    }

    public int getAileron() {
    }

    public int getElevator() {
        return this.jhv;
    }

    public int getRudder() {
    }

    public int getThrottle() {
    }

    public void pF(boolean z) {
        this.jhy = z;
    }
}

