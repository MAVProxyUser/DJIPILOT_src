package dji.midware.stat;

public class StatMax extends StatBase {
    double iEP;
    private static final double lju;

    public StatMax(String s) {
        super(s);
        this.iEP = -1000000.0;
    }

    @Override  // dji.midware.stat.StatBase
    public void addEvent(double f) {
        __monitor_enter(this);
        if((f > this.iEP)) {
            this.iEP = f;
        }
        __monitor_exit(this);
    }

    @Override  // dji.midware.stat.StatBase
    public double getValue() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.iEP;
    }

    @Override  // dji.midware.stat.StatBase
    public double getValueAndReset() {
    }
}

