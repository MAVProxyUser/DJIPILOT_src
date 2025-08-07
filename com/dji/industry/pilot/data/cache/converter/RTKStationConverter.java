package com.dji.industry.pilot.data.cache.converter;

import dji.common.flightcontroller.rtk.ReferenceStationSource;
import org.greenrobot.greendao.converter.PropertyConverter;

public class RTKStationConverter implements PropertyConverter {
    public ReferenceStationSource Wwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
        return integer0 == null ? ReferenceStationSource.NONE : ReferenceStationSource.find(integer0.intValue());
    }

    public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToDatabaseValue(Object object0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToEntityProperty(Object object0) {
    }
}

