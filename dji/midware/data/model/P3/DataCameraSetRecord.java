package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataAsyncListener;
import java.util.Timer;
import java.util.TimerTask;

public class DataCameraSetRecord extends DataBase implements DJIDataAsyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TYPE extends Enum {
        public static final enum TYPE OTHER;
        public static final enum TYPE PAUSE;
        public static final enum TYPE RESUME;
        public static final enum TYPE START;
        public static final enum TYPE STOP;
        private int data;
        private static final TYPE[] kmC;

        static {
            TYPE.STOP = new TYPE("STOP", 0, 0);
            TYPE.START = new TYPE("START", 1, 1);
            TYPE.PAUSE = new TYPE("PAUSE", 2, 2);
            TYPE.RESUME = new TYPE("RESUME", 3, 3);
            TYPE.OTHER = new TYPE("OTHER", 4, 7);
            TYPE.kmC = new TYPE[]{TYPE.STOP, TYPE.START, TYPE.PAUSE, TYPE.RESUME, TYPE.OTHER};
        }

        private TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public int value() {
        }

        public static TYPE valueOf(String s) {
        }

        public static TYPE[] values() {
        }
    }

    private Timer cou;
    private TYPE kmA;
    private static DataCameraSetRecord kmz;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraSetRecord dataCameraSetRecord0, SendPack sendPack0) {
    }

    public DataCameraSetRecord Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetRecord$TYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetRecord getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataAsyncListener
    public void start(long v) {

        class dji.midware.data.model.P3.DataCameraSetRecord.1 extends TimerTask {
            final SendPack kgn;
            final DataCameraSetRecord kmB;

            dji.midware.data.model.P3.DataCameraSetRecord.1(DataCameraSetRecord dataCameraSetRecord0, SendPack sendPack0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.midware.interfaces.DJIDataAsyncListener
    public void stop() {
        Timer timer0 = this.cou;
        if(timer0 != null) {
            timer0.cancel();
            this.cou = null;
        }
    }
}

