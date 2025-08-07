package dji.midware.stat;

public class StatRate extends StatBase {
    long kNY;
    float ljw;

    public StatRate(String s) {
        super(s);
        this.ljw = 0.0f;
        this.kNY = System.currentTimeMillis();
    }

    @Override  // dji.midware.stat.StatBase
    public void addEvent(double f) {
    }

    @Override  // dji.midware.stat.StatBase
    public double getValue() {
        __monitor_enter(this);
        long v = System.currentTimeMillis() - this.kNY;
        if(v == 0L) {
            __monitor_exit(this);
            return 0.0;
        }
        __monitor_exit(this);
        return (double)(this.ljw / ((float)(v / 1000L)));
    }

    @Override  // dji.midware.stat.StatBase
    public double getValueAndReset() {
    }
}

