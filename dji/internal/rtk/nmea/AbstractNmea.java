package dji.internal.rtk.nmea;

import dji.internal.rtk.GNSS.Datetime;
import java.util.ArrayList;

public class AbstractNmea {
    public class NmeaConstField extends NmeaField {
        public final String jJJ;
        final AbstractNmea jJK;

        public NmeaConstField(String s) {
            this.jJJ = s;
        }

        @Override  // dji.internal.rtk.nmea.AbstractNmea$NmeaField
        public String dfG() {
        }
    }

    public class NmeaDatetimeField extends NmeaValueField {
        final AbstractNmea jJK;
        private final String jJL;

        public NmeaDatetimeField(String s) {
            this.jJL = s;
        }

        protected String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Datetime datetime0) {
        }

        @Override  // dji.internal.rtk.nmea.AbstractNmea$NmeaValueField
        protected String valueToString(Object object0) {
        }
    }

    public abstract class NmeaField {
        final AbstractNmea jJK;

        public NmeaField(AbstractNmea abstractNmea0) {
        }

        public abstract String dfG();
    }

    public class NmeaFormatField extends NmeaValueField {
        final AbstractNmea jJK;
        private final String jJL;

        public NmeaFormatField(AbstractNmea abstractNmea0, String s) {
        }

        @Override  // dji.internal.rtk.nmea.AbstractNmea$NmeaValueField
        public String valueToString(Object object0) {
        }
    }

    public class NmeaLatLonField extends NmeaValueField {
        final AbstractNmea jJK;
        private final char jJM;
        private final char jJN;
        private final String jJO;

        public NmeaLatLonField(AbstractNmea abstractNmea0, char c, char c1, String s) {
        }

        protected String Wwwwwwwwwwwwwwwwwww(Double double0) {
        }

        @Override  // dji.internal.rtk.nmea.AbstractNmea$NmeaValueField
        public String dfG() {
        }

        @Override  // dji.internal.rtk.nmea.AbstractNmea$NmeaValueField
        protected String valueToString(Object object0) {
        }
    }

    public abstract class NmeaValueField extends NmeaField {
        final AbstractNmea jJK;
        protected Object value;

        public NmeaValueField(AbstractNmea abstractNmea0) {
        }

        @Override  // dji.internal.rtk.nmea.AbstractNmea$NmeaField
        public String dfG() {
            return this.value == null ? "" : this.valueToString(this.value);
        }

        public Object get() {
            return this.value;
        }

        public void set(Object object0) {
        }

        protected abstract String valueToString(Object arg1);
    }

    protected final ArrayList jJH;
    public final String jJI;
    public final String message;

    public AbstractNmea(String s, String s1) {
    }

    public String dfG() {
    }
}

