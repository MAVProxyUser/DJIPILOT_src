package dji.pilot.flyunlimit.jsonbean;

import dji.midware.data.forbid.model.IFlyfrbInfoDbTable;

public class UnlockV3UserInfo implements IFlyfrbInfoDbTable {
    public static final String DB_WHERE_ID_FORMAT;
    private static final String JSON_KEY_ONBOARD_TOKEN;
    public long id;
    public String onboard_token;
    public int table_id;

    public static UnlockV3UserInfo parseFromJson(String s) {
    }
}

