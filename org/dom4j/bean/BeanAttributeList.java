package org.dom4j.bean;

import java.util.AbstractList;
import org.dom4j.QName;

public class BeanAttributeList extends AbstractList {
    private BeanAttribute[] attributes;
    private BeanMetaData beanMetaData;
    private BeanElement parent;

    public BeanAttributeList(BeanElement beanElement0) {
    }

    public BeanAttributeList(BeanElement beanElement0, BeanMetaData beanMetaData0) {
    }

    public void add(int v, BeanAttribute beanAttribute0) {
    }

    public boolean add(BeanAttribute beanAttribute0) {
        throw new UnsupportedOperationException("add(Object) unsupported");
    }

    public BeanAttribute attribute(int v) {
    }

    public BeanAttribute attribute(String s) {
    }

    public BeanAttribute attribute(QName qName0) {
    }

    @Override
    public void clear() {
    }

    protected BeanAttribute createAttribute(BeanElement beanElement0, int v) {
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public BeanAttribute get(int v) {
    }

    public Object getData(int v) {
    }

    public BeanElement getParent() {
    }

    public QName getQName(int v) {
    }

    @Override
    public Object remove(int v) {
        return this.remove(v);
    }

    public BeanAttribute remove(int v) {
    }

    @Override
    public boolean remove(Object object0) {
        return false;
    }

    public BeanAttribute set(int v, BeanAttribute beanAttribute0) {
    }

    public void setData(int v, Object object0) {
    }

    @Override
    public int size() {
        return this.attributes.length;
    }
}

