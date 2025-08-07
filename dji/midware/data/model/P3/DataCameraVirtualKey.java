package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;
import dji.midware.interfaces.DJIDataCallBack;

public class DataCameraVirtualKey extends DataBase implements DJIDataAsync2Listener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class KEY extends Enum {
        private static final KEY[] $VALUES;
        public static final enum KEY BACK;
        public static final enum KEY Cancel;
        public static final enum KEY DEL;
        public static final enum KEY DOWN;
        public static final enum KEY Download;
        public static final enum KEY EnterMultiDisplay;
        public static final enum KEY LEFT;
        public static final enum KEY MODE;
        public static final enum KEY OK;
        public static final enum KEY OTHER;
        public static final enum KEY PageNext;
        public static final enum KEY PagePrev;
        public static final enum KEY REC;
        public static final enum KEY RIGHT;
        public static final enum KEY S1;
        public static final enum KEY S2;
        public static final enum KEY UP;
        public static final enum KEY ZOOMIN;
        public static final enum KEY ZOOMOUT;
        private int data;

        static {
            KEY.S1 = new KEY("S1", 0, 1);
            KEY.S2 = new KEY("S2", 1, 2);
            KEY.REC = new KEY("REC", 2, 3);
            KEY.DEL = new KEY("DEL", 3, 4);
            KEY.MODE = new KEY("MODE", 4, 5);
            KEY.UP = new KEY("UP", 5, 6);
            KEY.DOWN = new KEY("DOWN", 6, 7);
            KEY.LEFT = new KEY("LEFT", 7, 8);
            KEY.RIGHT = new KEY("RIGHT", 8, 9);
            KEY.OK = new KEY("OK", 9, 10);
            KEY.BACK = new KEY("BACK", 10, 11);
            KEY.ZOOMIN = new KEY("ZOOMIN", 11, 12);
            KEY.ZOOMOUT = new KEY("ZOOMOUT", 12, 13);
            KEY.EnterMultiDisplay = new KEY("EnterMultiDisplay", 13, 14);
            KEY.PagePrev = new KEY("PagePrev", 14, 15);
            KEY.PageNext = new KEY("PageNext", 15, 16);
            KEY.Cancel = new KEY("Cancel", 16, 17);
            KEY.Download = new KEY("Download", 17, 18);
            KEY.OTHER = new KEY("OTHER", 18, 100);
            KEY.$VALUES = new KEY[]{KEY.S1, KEY.S2, KEY.REC, KEY.DEL, KEY.MODE, KEY.UP, KEY.DOWN, KEY.LEFT, KEY.RIGHT, KEY.OK, KEY.BACK, KEY.ZOOMIN, KEY.ZOOMOUT, KEY.EnterMultiDisplay, KEY.PagePrev, KEY.PageNext, KEY.Cancel, KEY.Download, KEY.OTHER};
        }

        private KEY(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static KEY find(int v) {
        }

        public int value() {
        }

        public static KEY valueOf(String s) {
        }

        public static KEY[] values() {
            return (KEY[])KEY.$VALUES.clone();
        }
    }

    private static DataCameraVirtualKey instance;
    private KEY key;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraVirtualKey getInstance() {
    }

    public DataCameraVirtualKey setKey(KEY dataCameraVirtualKey$KEY0) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }

    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

