package org.dom4j.bean;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.Map;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;

public class BeanMetaData {
    private static final DocumentFactory DOCUMENT_FACTORY;
    protected static final Object[] NULL_ARGS;
    private Class beanClass;
    private Map nameMap;
    private PropertyDescriptor[] propertyDescriptors;
    private QName[] qNames;
    private Method[] readMethods;
    private static Map singletonCache;
    private Method[] writeMethods;

    static {
    }

    public BeanMetaData(Class class0) {
    }

    public int attributeCount() {
    }

    public BeanAttributeList createAttributeList(BeanElement beanElement0) {
    }

    public static BeanMetaData get(Class class0) {
        BeanMetaData beanMetaData0 = (BeanMetaData)BeanMetaData.singletonCache.get(class0);
        if(beanMetaData0 == null) {
            beanMetaData0 = new BeanMetaData(class0);
            BeanMetaData.singletonCache.put(class0, beanMetaData0);
        }
        return beanMetaData0;
    }

    public Object getData(int v, Object object0) {
        try {
            return this.readMethods[v].invoke(object0, BeanMetaData.NULL_ARGS);
        }
        catch(Exception exception0) {
            return null;
        }
    }

    public int getIndex(String s) {
    }

    public int getIndex(QName qName0) {
    }

    public QName getQName(int v) {
    }

    protected void handleException(Exception exception0) {
    }

    public void setData(int v, Object object0, Object object1) {
    }
}

