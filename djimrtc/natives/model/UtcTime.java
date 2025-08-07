package djimrtc.natives.model;

import java.util.Calendar;

public class UtcTime {
    private static Calendar calendar;
    private final int day;
    private final int hour;
    private final int minutes;
    private final int month;
    private final int nanoseconds;
    private final int seconds;
    private final int year;

    static {
    }

    public UtcTime(long v) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof UtcTime) ? false : this.getYear() == ((UtcTime)object0).getYear() && this.getMonth() == ((UtcTime)object0).getMonth() && this.getDay() == ((UtcTime)object0).getDay() && this.getHour() == ((UtcTime)object0).getHour() && this.getMinutes() == ((UtcTime)object0).getMinutes() && this.getSeconds() == ((UtcTime)object0).getSeconds() && this.getNanoseconds() == ((UtcTime)object0).getNanoseconds();
    }

    public int getDay() {
    }

    public int getHour() {
    }

    public int getMinutes() {
    }

    public int getMonth() {
    }

    public int getNanoseconds() {
    }

    public int getSeconds() {
    }

    public int getYear() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "UtcTime{year=" + this.getYear() + ", month=" + this.getMonth() + ", day=" + this.getDay() + ", hour=" + this.getHour() + ", minutes=" + this.getMinutes() + ", seconds=" + this.getSeconds() + ", nanoseconds=" + this.getNanoseconds() + '}';
    }
}

