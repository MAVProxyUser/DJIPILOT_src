package net.tsz.afinal.utils;

import java.lang.reflect.Field;
import java.util.List;
import net.tsz.afinal.annotation.sqlite.Table;

public class ClassUtils {
    public static List getManyToOneList(Class class0) {
    }

    public static List getOneToManyList(Class class0) {
    }

    public static String getPrimaryKeyColumn(Class class0) {
    }

    public static Field getPrimaryKeyField(Class class0) {
    }

    public static String getPrimaryKeyFieldName(Class class0) {
    }

    public static Object getPrimaryKeyValue(Object object0) {
    }

    public static List getPropertyList(Class class0) {
    }

    public static String getTableName(Class class0) {
        Table table0 = (Table)class0.getAnnotation(Table.class);
        return table0 == null || table0.name().trim().length() == 0 ? class0.getName().replace('.', '_') : table0.name();
    }
}

