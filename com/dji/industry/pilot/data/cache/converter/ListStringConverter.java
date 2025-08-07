package com.dji.industry.pilot.data.cache.converter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

public class ListStringConverter implements PropertyConverter {
    private Gson cCN;

    public ListStringConverter() {
        this.cCN = new Gson();
    }

    public String Illlllllllllllllllllllllllll(List list0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToDatabaseValue(Object object0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToEntityProperty(Object object0) {
    }

    public List el(String s) {

        class com.dji.industry.pilot.data.cache.converter.ListStringConverter.1 extends TypeToken {
            final ListStringConverter cCQ;

            com.dji.industry.pilot.data.cache.converter.ListStringConverter.1() {
                ListStringConverter.this = listStringConverter0;
                super();
            }
        }

    }
}

