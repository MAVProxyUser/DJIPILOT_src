package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorSimulateFlightCommend extends DataBase implements DJIDataSyncListener {
    private double altitude;
    private int kEA;
    private int kEB;
    private int kEC;
    private int kED;
    private int kEE;
    private int kEF;
    private int kEG;
    private int kEH;
    private int kEI;
    private int kEJ;
    private int kEK;
    private int kEL;
    private int kEM;
    private int kEN;
    private int kEO;
    private static DataSimulatorSimulateFlightCommend kEy;
    private int kEz;
    private double latitude;
    private double longitude;

    private double Degree(double f) {
    }

    public DataSimulatorSimulateFlightCommend PL(int v) {
    }

    public DataSimulatorSimulateFlightCommend PM(int v) {
    }

    public DataSimulatorSimulateFlightCommend QQOOOOO(double f) {
    }

    public DataSimulatorSimulateFlightCommend QQOOOOOO(double f) {
    }

    public DataSimulatorSimulateFlightCommend QQOOOOOOO(double f) {
    }

    private double Radian(double f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataSimulatorSimulateFlightCommend dxm() {
    }

    public DataSimulatorSimulateFlightCommend dxn() {
    }

    public static DataSimulatorSimulateFlightCommend getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataSimulatorSimulateFlightCommend tA(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tB(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tC(boolean z) {
        if(z) {
            this.kEL |= this.kEG;
            return this;
        }
        this.kEL = (this.kEL | this.kEG) - this.kEG;
        return this;
    }

    public DataSimulatorSimulateFlightCommend tD(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tE(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tF(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tG(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tH(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tI(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tJ(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tK(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tL(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tM(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tN(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tO(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tP(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tQ(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tR(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tS(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tT(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tU(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tV(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tW(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tX(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend ts(boolean z) {
        if(z) {
            this.kEH |= 1;
            return this;
        }
        this.kEH = this.kEH;
        return this;
    }

    public DataSimulatorSimulateFlightCommend tt(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tu(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tv(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tw(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tx(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend ty(boolean z) {
    }

    public DataSimulatorSimulateFlightCommend tz(boolean z) {
        if(z) {
            this.kEL |= this.kED;
            return this;
        }
        this.kEL = (this.kEL | this.kED) - this.kED;
        return this;
    }
}

