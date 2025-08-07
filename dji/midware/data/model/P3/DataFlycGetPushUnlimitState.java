package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import java.util.List;

public class DataFlycGetPushUnlimitState extends DataBase {
    public static class UnlimitArea {
        public double lat;
        public double lng;
        public double radius;
        public long startTime;
        public long stopTime;
        public int type;

    }

    private static DataFlycGetPushUnlimitState instance;
    private List mUnlimitAreas;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycGetPushUnlimitState getInstance() {
    }

    public int getUnlimitAreasAction() {
    }

    public int getUnlimitAreasEnabled() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public List getUnlimitAreasList() {
    }

    public int getUnlimitAreasSize() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public int isInUnlimitArea() {
    }

    public boolean isUnlimitDisable() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

