package dji.common.payload;

public class ActivateInfo {
    public static final class Builder {
        private int day;
        private int hour;
        private boolean isActivated;
        private int minute;
        private int month;
        private int second;
        private int year;

        public static Builder anActivateInfo() {
        }

        public ActivateInfo build() {
        }

        public Builder day(int v) {
        }

        public Builder hour(int v) {
        }

        public Builder isActivated(boolean z) {
        }

        public Builder minute(int v) {
        }

        public Builder month(int v) {
            this.month = v;
            return this;
        }

        public Builder second(int v) {
        }

        public Builder year(int v) {
        }
    }

    private int day;
    private int hour;
    private boolean isActivated;
    private int minute;
    private int month;
    private int second;
    private int year;

    private ActivateInfo() {
    }

    ActivateInfo(dji.common.payload.ActivateInfo.1 activateInfo$10) {
    }

    static boolean access$102(ActivateInfo activateInfo0, boolean z) {
    }

    static int access$202(ActivateInfo activateInfo0, int v) {
    }

    static int access$302(ActivateInfo activateInfo0, int v) {
    }

    static int access$402(ActivateInfo activateInfo0, int v) {
    }

    static int access$502(ActivateInfo activateInfo0, int v) {
        activateInfo0.hour = v;
        return v;
    }

    static int access$602(ActivateInfo activateInfo0, int v) {
    }

    static int access$702(ActivateInfo activateInfo0, int v) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.isActivated != ((ActivateInfo)object0).isActivated) {
                return false;
            }
            if(this.year != ((ActivateInfo)object0).year) {
                return false;
            }
            if(this.month != ((ActivateInfo)object0).month) {
                return false;
            }
            if(this.day != ((ActivateInfo)object0).day) {
                return false;
            }
            if(this.hour != ((ActivateInfo)object0).hour) {
                return false;
            }
            return this.minute != ((ActivateInfo)object0).minute ? false : this.second == ((ActivateInfo)object0).second;
        }
        return false;
    }

    public int getDay() {
        return this.day;
    }

    public int getHour() {
    }

    public int getMinute() {
    }

    public int getMonth() {
    }

    public int getSecond() {
        return this.second;
    }

    public int getYear() {
        return this.year;
    }

    @Override
    public int hashCode() {
    }

    public boolean isActivated() {
    }

    class dji.common.payload.ActivateInfo.1 {
    }

}

