package dji.pilot.flyunlimit.jsonbean;

import android.content.Context;
import dji.flyforbid.R.string;
import dji.midware.data.forbid.model.FlyfrbLicenseInfo;
import java.io.Serializable;
import java.util.List;

public class UnlockDetailShowItem implements Serializable {
    public String begin_at;
    public String end_at;
    public String flycsn;
    public int id;
    public String location;
    public String os;
    public String places;
    public static final long serialVersionUID;
    public String status;
    public int unlock_type;

    public static List convertFromFlyfrbLicenseInfo(List list0) {
    }

    public static List convertFromUnlockListItem(List list0) {
    }

    public UnlockDetailShowItem extractData(FlyfrbLicenseInfo flyfrbLicenseInfo0) {
    }

    public UnlockDetailShowItem extractData(UnlockListItem unlockListItem0) {
        this.id = unlockListItem0.id;
        this.places = unlockListItem0.places;
        this.location = unlockListItem0.location;
        this.status = unlockListItem0.status;
        this.begin_at = unlockListItem0.begin_at;
        this.end_at = unlockListItem0.end_at;
        this.unlock_type = 0;
        this.os = unlockListItem0.os;
        this.flycsn = unlockListItem0.flycsn;
        return this;
    }

    public static String getUnlockTypeStr(Context context0, int v) {
        return v == 1 ? context0.getString(string.v2_nfz_unlock_white_list_type) : context0.getString(string.v2_nfz_unlock_geo_type);
    }

    private static String timestampToDate(String s) {
    }
}

