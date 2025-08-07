package net.tsz.afinal.db.sqlite;

import net.tsz.afinal.FinalDb;

public class ManyToOneLazyLoader {
    boolean hasLoaded;
    Class manyClazz;
    Object manyEntity;
    FinalDb nJU;
    Class oneClazz;
    Object oneEntity;

    public ManyToOneLazyLoader(Object object0, Class class0, Class class1, FinalDb finalDb0) {
    }

    public Object get() {
        if(this.oneEntity == null && !this.hasLoaded) {
            this.nJU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.manyEntity, this.manyClazz, new Class[]{this.oneClazz});
            this.hasLoaded = true;
        }
        return this.oneEntity;
    }

    public void set(Object object0) {
    }
}

