package com.dji.industry.pilot.data.cache.converter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import org.greenrobot.greendao.converter.PropertyConverter;

public class ListIntegerConverter implements PropertyConverter {
    private Gson cCN;

    public ListIntegerConverter() {
        this.cCN = new Gson();
    }

    public String Illlllllllllllllllllllllllll(List list0) {
        return this.cCN.toJson(list0);
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToDatabaseValue(Object object0) {
    }

    @Override  // org.greenrobot.greendao.converter.PropertyConverter
    public Object convertToEntityProperty(Object object0) {
        return this.el(((String)object0));
    }

    public List el(String s) {

        class com.dji.industry.pilot.data.cache.converter.ListIntegerConverter.1 extends TypeToken {
            final ListIntegerConverter cCP;

            com.dji.industry.pilot.data.cache.converter.ListIntegerConverter.1(ListIntegerConverter listIntegerConverter0) {
            }
        }

    }
}

