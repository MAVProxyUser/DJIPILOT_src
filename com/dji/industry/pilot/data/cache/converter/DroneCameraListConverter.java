package com.dji.industry.pilot.data.cache.converter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

public class DroneCameraListConverter implements PropertyConverter {
    private Gson cCN;

    public String Illlllllllllllllllllllllllll(List list0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToDatabaseValue(Object object0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToEntityProperty(Object object0) {
        return this.el(((String)object0));
    }

    public List el(String s) {

        class com.dji.industry.pilot.data.cache.converter.DroneCameraListConverter.1 extends TypeToken {
            final DroneCameraListConverter cCO;

            com.dji.industry.pilot.data.cache.converter.DroneCameraListConverter.1(DroneCameraListConverter droneCameraListConverter0) {
            }
        }

    }
}

