package dji.common.log;

import java.util.List;

public class LogExportSelect {
    public static final int CMD_GET_LISTS;
    public static final int CMD_GET_SIZE;
    public static final int CMD_START_COMPRESS;
    private String SN;
    private List actions;
    private int cmd;
    private List infoIdx;
    private boolean isNeedSendCmdToE1E;
    private LogCmdReceiver logCmdReceiver;
    private int msgVer;

    public LogExportSelect addAction(String s) {
        if(!this.actions.contains(s)) {
            this.actions.add(s);
        }
        return this;
    }

    public LogExportSelect addInfoIdx(int v) {
    }

    public int getCmd() {
    }

    public int getInfoCnt() {
    }

    public int[] getInfoIdx() {
    }

    public LogCmdReceiver getLogCmdReceiver() {
    }

    public int getModuleCnt() {
    }

    public List getModules() {
    }

    public int getMsgVer() {
    }

    public String getSN() {
    }

    public boolean isNeedSendCmdToE1E() {
        return this.isNeedSendCmdToE1E;
    }

    public LogExportSelect setCmd(int v) {
    }

    public LogExportSelect setLogCmdReceiver(LogCmdReceiver logCmdReceiver0) {
    }

    public LogExportSelect setMsgVer(int v) {
    }

    public LogExportSelect setNeedSendCmdToE1EFlag(boolean z) {
        this.isNeedSendCmdToE1E = z;
        return this;
    }

    public LogExportSelect setSN(String s) {
    }
}

