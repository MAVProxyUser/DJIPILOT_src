package dji.midware.stat;

public class StatSum extends StatBase {
    double ljy;

    public StatSum(String s) {
        super(s);
        this.ljy = 0.0;
    }

    @Override  // dji.midware.stat.StatBase
    public void addEvent(double f) {
    }

    @Override  // dji.midware.stat.StatBase
    public double getValue() {
    }

    @Override  // dji.midware.stat.StatBase
    public double getValueAndReset() {
    }
}

