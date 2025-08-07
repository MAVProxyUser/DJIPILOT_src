package dji.thirdparty.io.reactivex.schedulers;

import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;

public final class Timed {
    final long time;
    final TimeUnit unit;
    final Object value;

    public Timed(Object object0, long v, TimeUnit timeUnit0) {
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof Timed)) && (ObjectHelper.equals(this.value, ((Timed)object0).value)) && this.time == ((Timed)object0).time && (ObjectHelper.equals(this.unit, ((Timed)object0).unit));
    }

    @Override
    public int hashCode() {
    }

    public long time() {
    }

    public long time(TimeUnit timeUnit0) {
    }

    @Override
    public String toString() {
    }

    public TimeUnit unit() {
    }

    public Object value() {
    }
}

