package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.List;

public class DataNarrowBandGetPushDeviceList extends DataBase {
    public static class DeviceInfo {
        private int connectionState;
        private String id;

        public DeviceInfo(String s, int v) {
        }

        public boolean getConnectState(int v) {
        }

        public String getId() {
        }

        public boolean isFull() {
        }

        public void setId(String s) {
        }

        @Override
        public String toString() {
        }
    }

    private static DataNarrowBandGetPushDeviceList instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public List getDeviceList() {
    }

    public static DataNarrowBandGetPushDeviceList getInstance() {
    }
}

