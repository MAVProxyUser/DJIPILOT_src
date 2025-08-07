package dji.pilot.flyunlimit.jsonbean;

import dji.midware.data.forbid.model.FlyfrbLicenseInfo;
import java.io.Serializable;
import java.util.List;

public class SDKUnlockListItem implements Serializable {
    public int area_id;
    public String areas_type;
    public String begin_at;
    public String end_at;
    public String flycsn;
    public int height;
    public int id;
    public double latitude;
    public int level;
    public int license_id;
    public double longitude;
    public String name;
    public int radius;
    public String status;
    public int unlock_type;

    public SDKUnlockListItem() {
        this.begin_at = "";
        this.end_at = "";
        this.status = "";
        this.areas_type = "";
        this.flycsn = "";
    }

    public SDKUnlockListItem(int v, String s, String s1, String s2, String s3, String s4) {
        this.begin_at = "";
        this.end_at = "";
        this.status = "";
        this.areas_type = "";
        this.flycsn = "";
        this.area_id = v;
        this.begin_at = s;
        this.end_at = s1;
        this.status = s2;
        this.areas_type = s3;
        this.flycsn = s4;
    }

    public static List convertFromFlyfrbLicenseInfo(List list0) {
    }

    public SDKUnlockListItem extractData(String s, FlyfrbLicenseInfo flyfrbLicenseInfo0) {
    }

    private static String timestampToDate(String s) {
    }
}

