package dji.midware.data.model.litchis;

import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;

public class DataRequestList extends DataAppRequest {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Filter extends Enum {
        public static final enum Filter NONE;
        public static final enum Filter PHOTO;
        public static final enum Filter VIDEO;
        private static final Filter[] kIb;
        int value;

        static {
        }

        private Filter(String s, int v, int v1) {
        }

        public boolean equals(int v) {
            return this.value == v;
        }

        public static Filter find(int v) {
        }

        public static Filter valueOf(String s) {
        }

        public static Filter[] values() {
        }
    }

    private int index;
    private int jPH;
    private int jPI;
    private Filter jPJ;
    private SubType jQe;
    private boolean kHZ;
    private int num;
    private Storage storage;

    public DataRequestList QB(int v) {
    }

    public DataRequestList QC(int v) {
    }

    public DataRequestList QD(int v) {
        this.jPH = v;
        return this;
    }

    public DataRequestList QE(int v) {
    }

    public DataRequestList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType dataConfig$SubType0) {
    }

    public DataRequestList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Storage dataCameraSetStorageInfo$Storage0) {
        this.storage = dataCameraSetStorageInfo$Storage0;
        return this;
    }

    public DataRequestList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Filter dataRequestList$Filter0) {
        this.jPJ = dataRequestList$Filter0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataRequestList dyj() {
    }

    private byte[] dyk() {
    }

    private byte[] dyl() {
    }
}

