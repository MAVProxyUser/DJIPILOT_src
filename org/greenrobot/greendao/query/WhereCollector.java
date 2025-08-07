package org.greenrobot.greendao.query;

import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;

class WhereCollector {
    private final AbstractDao dao;
    private final String tablePrefix;
    private final List whereConditions;

    WhereCollector(AbstractDao abstractDao0, String s) {
    }

    void add(WhereCondition whereCondition0, WhereCondition[] arr_whereCondition) {
    }

    void addCondition(StringBuilder stringBuilder0, List list0, WhereCondition whereCondition0) {
    }

    void appendWhereClause(StringBuilder stringBuilder0, String s, List list0) {
        ListIterator listIterator0 = this.whereConditions.listIterator();
        while(listIterator0.hasNext()) {
            if(listIterator0.hasPrevious()) {
                stringBuilder0.append(" AND ");
            }
            WhereCondition whereCondition0 = (WhereCondition)listIterator0.next();
            whereCondition0.appendTo(stringBuilder0, s);
            whereCondition0.appendValuesTo(list0);
        }
    }

    void checkCondition(WhereCondition whereCondition0) {
    }

    void checkProperty(Property property0) {
    }

    WhereCondition combineWhereConditions(String s, WhereCondition whereCondition0, WhereCondition whereCondition1, WhereCondition[] arr_whereCondition) {
    }

    boolean isEmpty() {
    }
}

