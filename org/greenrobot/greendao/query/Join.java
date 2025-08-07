package org.greenrobot.greendao.query;

import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;

public class Join {
    final AbstractDao daoDestination;
    final Property joinPropertyDestination;
    final Property joinPropertySource;
    final String sourceTablePrefix;
    final String tablePrefix;
    final WhereCollector whereCollector;

    public Join(String s, Property property0, AbstractDao abstractDao0, Property property1, String s1) {
        this.sourceTablePrefix = s;
        this.joinPropertySource = property0;
        this.daoDestination = abstractDao0;
        this.joinPropertyDestination = property1;
        this.tablePrefix = s1;
        this.whereCollector = new WhereCollector(abstractDao0, s1);
    }

    public WhereCondition and(WhereCondition whereCondition0, WhereCondition whereCondition1, WhereCondition[] arr_whereCondition) {
    }

    public String getTablePrefix() {
    }

    public WhereCondition or(WhereCondition whereCondition0, WhereCondition whereCondition1, WhereCondition[] arr_whereCondition) {
    }

    public Join where(WhereCondition whereCondition0, WhereCondition[] arr_whereCondition) {
    }

    public Join whereOr(WhereCondition whereCondition0, WhereCondition whereCondition1, WhereCondition[] arr_whereCondition) {
    }
}

