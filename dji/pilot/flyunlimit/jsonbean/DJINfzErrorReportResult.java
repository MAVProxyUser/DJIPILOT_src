package dji.pilot.flyunlimit.jsonbean;

import java.util.List;

public class DJINfzErrorReportResult {
    public static class ErrorData {
        public int id;

    }

    public static class ErrorExtra {
        public String msg;

    }

    public List data;
    public ErrorExtra extra;
    public String signature;
    public int status;
    public boolean success;
    public long time;

}

