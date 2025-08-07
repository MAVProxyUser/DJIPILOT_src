package dji.thirdparty.rx.schedulers;

public final class Timestamped {
    private final long timestampMillis;
    private final Object value;

    public Timestamped(long v, Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof Timestamped)) {
            return false;
        }
        if(this.timestampMillis != ((Timestamped)object0).timestampMillis) {
            return false;
        }
        Object object1 = this.value;
        return object1 == null ? ((Timestamped)object0).value == null : object1.equals(((Timestamped)object0).value);
    }

    public long getTimestampMillis() {
    }

    public Object getValue() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

