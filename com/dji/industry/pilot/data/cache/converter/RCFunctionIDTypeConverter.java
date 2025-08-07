package com.dji.industry.pilot.data.cache.converter;

import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import org.greenrobot.greendao.converter.PropertyConverter;

public class RCFunctionIDTypeConverter implements PropertyConverter {
    public ButtonAction Wwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
        return ButtonAction.find(integer0.intValue());
    }

    public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction professionalRC$ButtonAction0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToDatabaseValue(Object object0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToEntityProperty(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwww(((Integer)object0));
    }
}

