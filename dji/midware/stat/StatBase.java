package dji.midware.stat;

public abstract class StatBase {
    private final String name;

    public StatBase(String s) {
    }

    public abstract void addEvent(double arg1);

    @Override
    public boolean equals(Object object0) {
    }

    public String getName() {
    }

    public abstract double getValue();

    public abstract double getValueAndReset();

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
}

