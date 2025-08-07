package dji.midware.data.forbid;

public class DJISetFlyForbidAreaModel {
    public int contryCode;
    public int id;
    public int latitude;
    public int longitude;
    public int radius;
    public int type;

    @Override
    public boolean equals(Object object0) {
        return object0 != null && ((object0 instanceof DJISetFlyForbidAreaModel)) && ((DJISetFlyForbidAreaModel)object0).latitude == this.latitude && ((DJISetFlyForbidAreaModel)object0).longitude == this.longitude && ((DJISetFlyForbidAreaModel)object0).radius == this.radius && ((DJISetFlyForbidAreaModel)object0).contryCode == this.contryCode && ((DJISetFlyForbidAreaModel)object0).type == this.type && ((DJISetFlyForbidAreaModel)object0).id == this.id;
    }

    public static DJISetFlyForbidAreaModel generateEmptyFlushModel() {
    }

    @Override
    public int hashCode() {
    }
}

