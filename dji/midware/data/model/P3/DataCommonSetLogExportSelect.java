package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;
import java.util.Map;

public class DataCommonSetLogExportSelect extends DataBase implements DJIDataSyncListener {
    static class Holder {
        private static DataCommonSetLogExportSelect kpt;

        static {
            Holder.kpt = new DataCommonSetLogExportSelect(null);
        }

        static DataCommonSetLogExportSelect dst() {
        }
    }

    public static class InfoxModule {
        public int kpu;
        public int moduleId;

    }

    private String SN;
    private int cmd;
    private int deviceType;
    private int kpp;
    private int[] kpq;
    private int kpr;
    private List kps;
    private int msgVer;
    private int receiverId;

    private DataCommonSetLogExportSelect() {
    }

    DataCommonSetLogExportSelect(dji.midware.data.model.P3.DataCommonSetLogExportSelect.1 dataCommonSetLogExportSelect$10) {
    }

    public DataCommonSetLogExportSelect Kkkkkkkkkkkkk(int[] arr_v) {
    }

    public DataCommonSetLogExportSelect LA(int v) {
    }

    public DataCommonSetLogExportSelect Lx(int v) {
    }

    public DataCommonSetLogExportSelect Ly(int v) {
    }

    public DataCommonSetLogExportSelect Lz(int v) {
    }

    public DataCommonSetLogExportSelect cy(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dsq() {
    }

    public int dsr() {
    }

    public Map dss() {
    }

    public DataCommonSetLogExportSelect fR(List list0) {
        this.kps = list0;
        return this;
    }

    public static DataCommonSetLogExportSelect getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataCommonSetLogExportSelect xU(String s) {
    }

    class dji.midware.data.model.P3.DataCommonSetLogExportSelect.1 {
    }

}

