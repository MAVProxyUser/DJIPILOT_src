package com.dji.industry.pilot.data.cache.converter;

import org.greenrobot.greendao.converter.PropertyConverter;

public class MissionTypeConverter implements PropertyConverter {
    public MissionType Wwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
    }

    public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
        if(missionType0 == null) {
            missionType0 = MissionType.Waypoint;
        }
        return missionType0.value();
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToDatabaseValue(Object object0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToEntityProperty(Object object0) {
    }
}

