package dji.thirdparty.afinal.utils;

import dji.thirdparty.afinal.db.sqlite.ManyToOneLazyLoader;
import dji.thirdparty.afinal.db.table.ManyToOne;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;

public class ClassUtils {
    public static List customGetFields(Class class0) {
    }

    public static List getManyToOneList(Class class0) {
        List list0 = new ArrayList();
        try {
            for(Object object0: ClassUtils.customGetFields(class0)) {
                Field field0 = (Field)object0;
                if((FieldUtils.isTransient(field0)) || !FieldUtils.isManyToOne(field0)) {
                    continue;
                }
                ManyToOne manyToOne0 = new ManyToOne();
                if(field0.getType() == ManyToOneLazyLoader.class) {
                    Class class1 = (Class)((ParameterizedType)field0.getGenericType()).getActualTypeArguments()[1];
                    if(class1 != null) {
                        manyToOne0.setManyClass(class1);
                    }
                }
                else {
                    manyToOne0.setManyClass(field0.getType());
                }
                manyToOne0.setColumn(FieldUtils.getColumnByField(field0));
                manyToOne0.setFieldName(field0.getName());
                manyToOne0.setDataType(field0.getType());
                manyToOne0.setSet(FieldUtils.getFieldSetMethod(class0, field0));
                manyToOne0.setGet(FieldUtils.getFieldGetMethod(class0, field0));
                list0.add(manyToOne0);
            }
        }
        catch(Exception exception0) {
            throw new RuntimeException(exception0.getMessage(), exception0);
        }
        return list0;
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
    }

    public static boolean isInheritPropertyFromParents(Class class0) {
    }
}

