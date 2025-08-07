package org.greenrobot.greendao.converter;

public interface PropertyConverter {
    Object convertToDatabaseValue(Object arg1);

    Object convertToEntityProperty(Object arg1);
}

