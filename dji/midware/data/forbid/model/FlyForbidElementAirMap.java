package dji.midware.data.forbid.model;

public class FlyForbidElementAirMap implements IFlyfrbAreaTable, IFlyfrbBaseDb {
    public int area_id;
    public long begin_at;
    public String city;
    public int country;
    public int disable;
    public long end_at;
    public int id;
    public double lat;
    public int level;
    public double lng;
    public String name;
    public String points;
    public int radius;
    public int shape;
    public int type;
    public long updated_at;
    public int warning;

    @Override  // dji.midware.data.forbid.model.IFlyfrbAreaTable
    public double getLat() {
        return this.lat;
    }

    @Override  // dji.midware.data.forbid.model.IFlyfrbAreaTable
    public double getLng() {
    }

    @Override  // dji.midware.data.forbid.model.IFlyfrbBaseDb
    public void handleNullField() {
    }
}

