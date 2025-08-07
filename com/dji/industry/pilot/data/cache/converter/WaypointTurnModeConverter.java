package com.dji.industry.pilot.data.cache.converter;

import org.greenrobot.greendao.converter.PropertyConverter;

public class WaypointTurnModeConverter implements PropertyConverter {
    public PointTurnMode Wwwwwwwwwwwwwww(Integer integer0) {
    }

    public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointTurnMode pointTurnMode0) {
        if(pointTurnMode0 == null) {
            pointTurnMode0 = PointTurnMode.CLOCKWISE;
        }
        return pointTurnMode0.value();
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToDatabaseValue(Object object0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToEntityProperty(Object object0) {
        return this.Wwwwwwwwwwwwwww(((Integer)object0));
    }
}

