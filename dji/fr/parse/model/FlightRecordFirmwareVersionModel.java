package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import java.util.List;

public class FlightRecordFirmwareVersionModel extends DataBase {
    public class FirmwareVersion {
        final FlightRecordFirmwareVersionModel jgo;
        public int senderType;
        public int subSenderType;
        public int[] version;

        public FirmwareVersion() {
            this.version = new int[4];
        }
    }

    private List jgn;

    public FlightRecordFirmwareVersionModel(boolean z) {
    }

    public void add(int v, int v1, String s) {
    }

    public List cTT() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

