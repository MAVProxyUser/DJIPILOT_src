package dji.midware.data.forbid.model;

import com.google.gson.reflect.TypeToken;
import dji.flysafe.v3.LicenseGroupInfo;
import dji.flysafe.v3.LicenseGroupModel;
import dji.flysafe.v3.LicenseModel;
import dji.fscore.jni.util.ProtobufHelper;
import dji.pilot.flyunlimit.util.FUUtils;
import dji.pilot.flyunlimit.util.HttpJsonParseHelper;
import java.util.ArrayList;
import java.util.List;

public class FlyfrbLicenseV3GroupData implements IFlyfrbBaseDb, IFlyfrbInfoDbTable {
    public static final String DB_WHERE_ID_FORMAT;
    public static final String DB_WHERE_USER_ID_FORMAT;
    public static final String JSON_KEY_LICENSE_V3;
    public int id;
    public String onboard_license_v2;
    public transient String onboard_license_v3;
    public String sn;
    public int table_id;
    public List unlock_licenses;
    public int unlock_licenses_count;
    public long updated_at;
    public long user_id;

    public FlyfrbLicenseV3GroupData() {
        this.sn = "";
        this.onboard_license_v2 = "";
        this.onboard_license_v3 = "";
        this.unlock_licenses = new ArrayList();
    }

    public static FlyfrbLicenseV3GroupData convertFromProtobuf(LicenseGroupModel licenseGroupModel0) {
        FlyfrbLicenseV3GroupData flyfrbLicenseV3GroupData0 = new FlyfrbLicenseV3GroupData();
        LicenseGroupInfo licenseGroupInfo0 = licenseGroupModel0.group_info;
        if(licenseGroupInfo0 != null) {
            flyfrbLicenseV3GroupData0.id = ProtobufHelper.toInt(licenseGroupInfo0.id);
            flyfrbLicenseV3GroupData0.user_id = ProtobufHelper.toLong(licenseGroupInfo0.user_id);
            if(licenseGroupInfo0.sn != null) {
                flyfrbLicenseV3GroupData0.sn = licenseGroupInfo0.sn.utf8();
            }
            flyfrbLicenseV3GroupData0.updated_at = (long)ProtobufHelper.toInt(licenseGroupInfo0.timestamp);
            flyfrbLicenseV3GroupData0.unlock_licenses_count = ProtobufHelper.toInt(licenseGroupInfo0.licenses_count);
        }
        for(Object object0: licenseGroupModel0.license_models) {
            flyfrbLicenseV3GroupData0.unlock_licenses.add(FlyfrbLicenseV3Info.convertFromProtobuf(((LicenseModel)object0), flyfrbLicenseV3GroupData0));
        }
        return flyfrbLicenseV3GroupData0;
    }

    public void fillUnlockLicenses() {
    }

    public String getLicenseDataByVersion() {
        return FUUtils.dLI() ? this.onboard_license_v2 : HttpJsonParseHelper.X(this.onboard_license_v3, FUUtils.dLL());
    }

    @Override  // dji.midware.data.forbid.model.IFlyfrbBaseDb
    public void handleNullField() {
    }

    public void injectData2LicenseInfos() {
    }

    public boolean isInvalid() {
    }

    public static FlyfrbLicenseV3GroupData parseFromJson(String s) {
    }

    public static List parseGroupFromJson(String s) {

        final class dji.midware.data.forbid.model.FlyfrbLicenseV3GroupData.1 extends TypeToken {
            dji.midware.data.forbid.model.FlyfrbLicenseV3GroupData.1() {
                super();
            }
        }

    }
}

