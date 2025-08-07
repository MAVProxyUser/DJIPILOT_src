package dji.midware.data.forbid.model;

import com.google.gson.reflect.TypeToken;
import dji.flysafe.v3.LicenseModel;
import java.util.ArrayList;
import java.util.List;

public class FlyfrbLicenseV3Info implements IFlyfrbBaseDb, IFlyfrbInfoDbTable {
    public static final String DB_WHERE_GROUP_ID_FORMAT;
    public static final String DB_WHERE_USER_ID_FORMAT;
    private List area_ids;
    public String country;
    public int country_number;
    public String description;
    public long end_at;
    public int group_id;
    public int height;
    public int id;
    public float lat;
    public float lng;
    public List mFormatPolygonPoints;
    public String points;
    public int radius;
    public String save_area_ids;
    public String sn;
    public long start_at;
    public int table_id;
    public int type;
    public long user_id;

    public FlyfrbLicenseV3Info() {
        this.description = "";
        this.area_ids = new ArrayList();
        this.save_area_ids = "";
        this.country = "";
        this.points = "";
        this.mFormatPolygonPoints = new ArrayList();
        this.sn = "";
    }

    public boolean containsGeoAreaIds(List list0) {
    }

    public static FlyfrbLicenseV3Info convertFromProtobuf(LicenseModel licenseModel0, FlyfrbLicenseV3GroupData flyfrbLicenseV3GroupData0) {
    }

    public List getAreaIds() {

        class dji.midware.data.forbid.model.FlyfrbLicenseV3Info.1 extends TypeToken {
            dji.midware.data.forbid.model.FlyfrbLicenseV3Info.1(FlyfrbLicenseV3Info flyfrbLicenseV3Info0) {
            }
        }

    }

    public String getAreaIdsStr() {
    }

    @Override  // dji.midware.data.forbid.model.IFlyfrbBaseDb
    public void handleNullField() {
    }

    public void handlePreSaveDb() {
    }
}

