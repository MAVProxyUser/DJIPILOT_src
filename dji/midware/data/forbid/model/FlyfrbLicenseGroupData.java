package dji.midware.data.forbid.model;

public class FlyfrbLicenseGroupData implements IFlyfrbBaseDb, IFlyfrbInfoDbTable {
    public String data;
    public String fc_sn;
    public int id;
    public String user_id;

    @Override  // dji.midware.data.forbid.model.IFlyfrbBaseDb
    public void handleNullField() {
    }
}

