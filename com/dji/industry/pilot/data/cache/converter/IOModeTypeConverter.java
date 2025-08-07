package com.dji.industry.pilot.data.cache.converter;

import dji.common.flightcontroller.IOMode;
import org.greenrobot.greendao.converter.PropertyConverter;

public class IOModeTypeConverter implements PropertyConverter {
    public IOMode Wwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
    }

    public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOMode iOMode0) {
        if(iOMode0 == null) {
            iOMode0 = IOMode.OTHER;
        }
        return iOMode0.ordinal();
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToDatabaseValue(Object object0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToEntityProperty(Object object0) {
    }
}

