package dji.thirdparty.afinal.db.sqlite;

import dji.thirdparty.afinal.FinalDb;

public class ManyToOneLazyLoader {
    FinalDb db;
    private Object fieldValue;
    boolean hasLoaded;
    Class manyClazz;
    Object manyEntity;
    Class oneClazz;
    Object oneEntity;

    public ManyToOneLazyLoader(Object object0, Class class0, Class class1, FinalDb finalDb0) {
    }

    public Object get() {
        if(this.oneEntity == null && !this.hasLoaded) {
            this.db.loadManyToOne(null, this.manyEntity, this.manyClazz, new Class[]{this.oneClazz});
            this.hasLoaded = true;
        }
        return this.oneEntity;
    }

    public Object getFieldValue() {
    }

    public void set(Object object0) {
    }

    public void setFieldValue(Object object0) {
    }
}

