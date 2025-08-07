package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsyncListener;
import java.util.Timer;

public class DataCameraSetPhoto extends DataBase implements DJIDataAsyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TYPE extends Enum {
        public static final enum TYPE AEB;
        public static final enum TYPE APP_FULLVIEW;
        public static final enum TYPE BOKEH;
        public static final enum TYPE BURST;
        public static final enum TYPE FULLVIEW;
        public static final enum TYPE HDR;
        public static final enum TYPE HDR_PLUS;
        public static final enum TYPE HIGH_RESOLUTION;
        public static final enum TYPE HYPER_LAPSE;
        public static final enum TYPE HYPER_NIGHT;
        public static final enum TYPE OTHER;
        public static final enum TYPE PANORAMA;
        public static final enum TYPE PANORAMA_TRUE;
        public static final enum TYPE RAWBURST;
        public static final enum TYPE SINGLE;
        public static final enum TYPE SMART_CAPTURE;
        public static final enum TYPE STOP;
        public static final enum TYPE SUPER_RESOLUTION;
        public static final enum TYPE TIME;
        public static final enum TYPE TRACKING;
        private int data;
        private static final TYPE[] klZ;

        static {
            TYPE.STOP = new TYPE("STOP", 0, 0);
            TYPE.SINGLE = new TYPE("SINGLE", 1, 1);
            TYPE.HDR = new TYPE("HDR", 2, 2);
            TYPE.FULLVIEW = new TYPE("FULLVIEW", 3, 3);
            TYPE.BURST = new TYPE("BURST", 4, 4);
            TYPE.AEB = new TYPE("AEB", 5, 5);
            TYPE.TIME = new TYPE("TIME", 6, 6);
            TYPE.APP_FULLVIEW = new TYPE("APP_FULLVIEW", 7, 7);
            TYPE.TRACKING = new TYPE("TRACKING", 8, 8);
            TYPE.RAWBURST = new TYPE("RAWBURST", 9, 9);
            TYPE.HDR_PLUS = new TYPE("HDR_PLUS", 10, 10);
            TYPE.HYPER_NIGHT = new TYPE("HYPER_NIGHT", 11, 11);
            TYPE.HYPER_LAPSE = new TYPE("HYPER_LAPSE", 12, 12);
            TYPE.PANORAMA_TRUE = new TYPE("PANORAMA_TRUE", 13, 13);
            TYPE.SUPER_RESOLUTION = new TYPE("SUPER_RESOLUTION", 14, 14);
            TYPE.HIGH_RESOLUTION = new TYPE("HIGH_RESOLUTION", 15, 15);
            TYPE.SMART_CAPTURE = new TYPE("SMART_CAPTURE", 16, 17);
            TYPE.BOKEH = new TYPE("BOKEH", 17, 98);
            TYPE.PANORAMA = new TYPE("PANORAMA", 18, 99);
            TYPE.OTHER = new TYPE("OTHER", 19, 0xFF);
            TYPE.klZ = new TYPE[]{TYPE.STOP, TYPE.SINGLE, TYPE.HDR, TYPE.FULLVIEW, TYPE.BURST, TYPE.AEB, TYPE.TIME, TYPE.APP_FULLVIEW, TYPE.TRACKING, TYPE.RAWBURST, TYPE.HDR_PLUS, TYPE.HYPER_NIGHT, TYPE.HYPER_LAPSE, TYPE.PANORAMA_TRUE, TYPE.SUPER_RESOLUTION, TYPE.HIGH_RESOLUTION, TYPE.SMART_CAPTURE, TYPE.BOKEH, TYPE.PANORAMA, TYPE.OTHER};
        }

        private TYPE(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static TYPE find(int v) {
            TYPE dataCameraSetPhoto$TYPE0 = TYPE.OTHER;
            for(int v1 = 0; v1 < TYPE.values().length; ++v1) {
                if(TYPE.values()[v1]._equals(v)) {
                    return TYPE.values()[v1];
                }
            }
            return dataCameraSetPhoto$TYPE0;
        }

        public int value() {
        }

        public static TYPE valueOf(String s) {
            return (TYPE)Enum.valueOf(TYPE.class, s);
        }

        public static TYPE[] values() {
        }
    }

    private Timer cou;
    private static DataCameraSetPhoto klY;
    private TYPE type;

    static {
    }

    public DataCameraSetPhoto Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetPhoto$TYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetPhoto getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataAsyncListener
    public void start(long v) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsyncListener
    public void stop() {
    }
}

