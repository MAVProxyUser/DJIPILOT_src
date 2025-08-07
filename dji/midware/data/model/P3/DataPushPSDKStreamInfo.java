package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;
import java.util.List;

public class DataPushPSDKStreamInfo extends DJICommonDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataType extends Enum {
        public static final enum DataType STREAM;
        public static final enum DataType UNKNOWN;
        public static final enum DataType VIDEO;
        private static final DataType[] kBd;
        public int value;

        static {
        }

        private DataType(String s, int v, int v1) {
        }

        public static DataType find(int v) {
        }

        public static DataType valueOf(String s) {
        }

        public static DataType[] values() {
        }
    }

    static class Singleton {
        private static final DataPushPSDKStreamInfo kBe;

        static {
        }

        static DataPushPSDKStreamInfo dwy() {
        }
    }

    public static class StreamInfo {
        public byte[] data;
        public int kBf;
        public DataType kBg;
        public boolean kBh;
        public int kBi;

        public void init() {
        }
    }

    private DataPushPSDKStreamInfo() {
    }

    DataPushPSDKStreamInfo(dji.midware.data.model.P3.DataPushPSDKStreamInfo.1 dataPushPSDKStreamInfo$10) {
    }

    public int OV(int v) {
    }

    public int OW(int v) {
    }

    public int OX(int v) {
    }

    public List OY(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int ez(int v) {
        return (int)(((Integer)this.get(1, 1, Integer.class, v)));
    }

    public static DataPushPSDKStreamInfo getInstance() {
    }

    class dji.midware.data.model.P3.DataPushPSDKStreamInfo.1 {
    }

}

