package org.greenrobot.greendao;

import java.util.Collection;
import org.greenrobot.greendao.query.WhereCondition.PropertyCondition;
import org.greenrobot.greendao.query.WhereCondition;

public class Property {
    public final String columnName;
    public final String name;
    public final int ordinal;
    public final boolean primaryKey;
    public final Class type;

    public Property(int v, Class class0, String s, boolean z, String s1) {
    }

    public WhereCondition between(Object object0, Object object1) {
    }

    public WhereCondition eq(Object object0) {
    }

    public WhereCondition ge(Object object0) {
        return new PropertyCondition(this, ">=?", object0);
    }

    public WhereCondition gt(Object object0) {
    }

    public WhereCondition in(Collection collection0) {
    }

    public WhereCondition in(Object[] arr_object) {
    }

    public WhereCondition isNotNull() {
    }

    public WhereCondition isNull() {
        return new PropertyCondition(this, " IS NULL");
    }

    public WhereCondition le(Object object0) {
    }

    public WhereCondition like(String s) {
    }

    public WhereCondition lt(Object object0) {
    }

    public WhereCondition notEq(Object object0) {
    }

    public WhereCondition notIn(Collection collection0) {
    }

    public WhereCondition notIn(Object[] arr_object) {
    }
}

