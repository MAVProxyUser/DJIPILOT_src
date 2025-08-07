package dji.common.log;

public class LogExportProgress {
    public static class SingleProgress {
        public int doingPct;
        public String infoIdx;
        public String listId;
        public String logTag;
        public String moduleId;

    }

    private int doneCnt;
    private String logDir;
    private int logNums;
    private int senderId;
    private int senderTypeValue;
    private int startCnt;
    private int totalPct;

}

