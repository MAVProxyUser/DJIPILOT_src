package dji.nfz.jsonbean;

import dji.midware.data.forbid.model.IFlyfrbInfoDbTable;
import java.util.List;

public class DJIFlyUnlimitArea implements IFlyfrbInfoDbTable {
    public String account;
    public int area_id;
    public String create_at;
    public String device_code;
    public boolean disable;
    public int id;
    public String key;
    private List mPilotVersion;
    private List mUnlimitData;
    public String name;
    public String pilot_version_db_jstring;
    public String unlimit_data_db_jstring;
    public String updated_at;

    public void addPilotSN(String s) {
        this.mPilotVersion.add(s);
    }

    public void addUnlimitData(String s) {
        this.mUnlimitData.add(s);
    }

    public List getPilotSN() {
        return this.mPilotVersion;
    }

    public List getUnlimitData() {
    }

    public void setPilotVersion(List list0) {
    }

    public void setUnlimitData(List list0) {
    }
}

