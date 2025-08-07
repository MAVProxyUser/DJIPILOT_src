package org.greenrobot.greendao.query;

import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.rx.RxQuery;

public class QueryBuilder {
    public static boolean LOG_SQL;
    public static boolean LOG_VALUES;
    private final AbstractDao dao;
    private boolean distinct;
    private final List joins;
    private Integer limit;
    private Integer offset;
    private StringBuilder orderBuilder;
    private String stringOrderCollation;
    private final String tablePrefix;
    private final List values;
    private final WhereCollector whereCollector;

    protected QueryBuilder(AbstractDao abstractDao0) {
        this(abstractDao0, "T");
    }

    protected QueryBuilder(AbstractDao abstractDao0, String s) {
    }

    private Join addJoin(String s, Property property0, AbstractDao abstractDao0, Property property1) {
    }

    public WhereCondition and(WhereCondition whereCondition0, WhereCondition whereCondition1, WhereCondition[] arr_whereCondition) {
    }

    protected StringBuilder append(StringBuilder stringBuilder0, Property property0) {
    }

    private void appendJoinsAndWheres(StringBuilder stringBuilder0, String s) {
    }

    public Query build() {
    }

    public CountQuery buildCount() {
    }

    public CursorQuery buildCursor() {
    }

    public DeleteQuery buildDelete() {
    }

    private int checkAddLimit(StringBuilder stringBuilder0) {
    }

    private int checkAddOffset(StringBuilder stringBuilder0) {
    }

    private void checkLog(String s) {
    }

    private void checkOrderBuilder() {
    }

    public long count() {
    }

    private StringBuilder createSelectBuilder() {
    }

    public QueryBuilder distinct() {
    }

    public static QueryBuilder internalCreate(AbstractDao abstractDao0) {
    }

    public Join join(Class class0, Property property0) {
    }

    public Join join(Property property0, Class class0) {
    }

    public Join join(Property property0, Class class0, Property property1) {
    }

    public Join join(Join join0, Property property0, Class class0, Property property1) {
    }

    public QueryBuilder limit(int v) {
    }

    public List list() {
    }

    public CloseableListIterator listIterator() {
    }

    public LazyList listLazy() {
    }

    public LazyList listLazyUncached() {
    }

    public QueryBuilder offset(int v) {
    }

    public WhereCondition or(WhereCondition whereCondition0, WhereCondition whereCondition1, WhereCondition[] arr_whereCondition) {
    }

    public QueryBuilder orderAsc(Property[] arr_property) {
    }

    private void orderAscOrDesc(String s, Property[] arr_property) {
    }

    public QueryBuilder orderCustom(Property property0, String s) {
    }

    public QueryBuilder orderDesc(Property[] arr_property) {
    }

    public QueryBuilder orderRaw(String s) {
    }

    public QueryBuilder preferLocalizedStringOrder() {
        if((this.dao.getDatabase().getRawDatabase() instanceof SQLiteDatabase)) {
            this.stringOrderCollation = " COLLATE LOCALIZED";
        }
        return this;
    }

    public RxQuery rx() {
        return this.build().__InternalRx();
    }

    public RxQuery rxPlain() {
    }

    public QueryBuilder stringOrderCollation(String s) {
    }

    public Object unique() {
    }

    public Object uniqueOrThrow() {
    }

    public QueryBuilder where(WhereCondition whereCondition0, WhereCondition[] arr_whereCondition) {
    }

    public QueryBuilder whereOr(WhereCondition whereCondition0, WhereCondition whereCondition1, WhereCondition[] arr_whereCondition) {
    }
}

