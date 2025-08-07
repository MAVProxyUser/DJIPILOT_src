package dji.midware.data.forbid.model;

import java.util.List;

public class FlyfrbLicenseInfo implements IFlyfrbBaseDb, IFlyfrbInfoDbTable {
    public String city;
    public String country;
    public String description;
    public boolean disable;
    public String end_at;
    public String fc_sn;
    public int height;
    public int id;
    public double latitude;
    public int level;
    public int license_id;
    public double longitude;
    public int param_type;
    public int param_value;
    public int radius;
    public String start_at;
    public int type;
    public String unlock_area_ids;
    public String user_id;

    public boolean containsGeoAreaIds(List list0) {
    }

    @Override  // dji.midware.data.forbid.model.IFlyfrbBaseDb
    public void handleNullField() {
    }
}

