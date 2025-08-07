package dji.pilot.flyunlimit.jsonbean;

import dji.midware.data.forbid.model.IFlyfrbInfoDbTable;
import java.io.Serializable;

public class UnlockListItem implements IFlyfrbInfoDbTable, Serializable {
    public String areas_type;
    public String begin_at;
    public String end_at;
    public String flycsn;
    public int id;
    public String location;
    public String os;
    public String places;
    public static final long serialVersionUID;
    public String status;

    public UnlockListItem() {
        this.places = "";
        this.location = "";
        this.begin_at = "";
        this.end_at = "";
        this.status = "";
        this.areas_type = "";
        this.os = "";
        this.flycsn = "";
    }

    public UnlockListItem(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7) {
    }

    public UnlockListItem(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7) {
    }
}

