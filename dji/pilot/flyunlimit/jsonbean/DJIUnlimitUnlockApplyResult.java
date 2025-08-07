package dji.pilot.flyunlimit.jsonbean;

import java.util.List;

public class DJIUnlimitUnlockApplyResult {
    public static class AreaData {
        public int id;

    }

    public static class AreaExtra {
        public String msg;

    }

    public String areas_id;
    public String areas_type;
    public List data;
    public AreaExtra extra;
    public String signature;
    public long status;
    public boolean success;
    public long time;
    public String unlock_apply_id;

    public DJIUnlimitUnlockApplyResult() {
        this.areas_type = "";
        this.areas_id = "";
        this.unlock_apply_id = "";
        this.signature = "";
    }
}

