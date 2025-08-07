package dji.pilot.flyunlimit.jsonbean;

import java.util.List;

public class OfflineLicenseListResult {
    public static class LicensesData {
        public List description;
        public String license;
        public int license_count;
        public String platform;
        public String sn;

    }

    public String msg;
    public List result;
    public int status;
    public int total;

}

