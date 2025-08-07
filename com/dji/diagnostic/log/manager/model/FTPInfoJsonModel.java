package com.dji.diagnostic.log.manager.model;

import java.util.List;

public class FTPInfoJsonModel {
    public class FTPInfoJsonCommonModel {
        public String bXK;
        public String bXL;
        public String bXM;
        public String bXN;
        public String bXO;
        public String bXP;
        final FTPInfoJsonModel bXQ;
        public String time;

        public FTPInfoJsonCommonModel(FTPInfoJsonModel fTPInfoJsonModel0) {
        }
    }

    public class FTPInfoJsonHMSErrorModel {
        public String alarmId;
        public String bXF;
        final FTPInfoJsonModel bXQ;
        public int index;
        public int level;
        public String sn;
        public long timestamp;
        public String version;

    }

    public class FTPInfoJsonLogModel {
        final FTPInfoJsonModel bXQ;
        public FTPSortiePathModel bXR;
        public String host;
        public String ip;

        public FTPInfoJsonLogModel(FTPInfoJsonModel fTPInfoJsonModel0) {
        }
    }

    public boolean bXG;
    public FTPInfoJsonCommonModel bXH;
    public List bXI;
    public List bXJ;
    public String fileName;
    public int infoIdx;

}

