package org.greenrobot.greendao.query;

import java.util.Date;
import java.util.List;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.Property;

public interface WhereCondition {
    public static abstract class AbstractCondition implements WhereCondition {
        protected final boolean hasSingleValue;
        protected final Object value;
        protected final Object[] values;

        public AbstractCondition() {
        }

        public AbstractCondition(Object object0) {
        }

        public AbstractCondition(Object[] arr_object) {
        }

        @Override  // org.greenrobot.greendao.query.WhereCondition
        public void appendValuesTo(List list0) {
        }
    }

    public static class PropertyCondition extends AbstractCondition {
        public final String op;
        public final Property property;

        public PropertyCondition(Property property0, String s) {
        }

        public PropertyCondition(Property property0, String s, Object object0) {
        }

        public PropertyCondition(Property property0, String s, Object[] arr_object) {
        }

        @Override  // org.greenrobot.greendao.query.WhereCondition
        public void appendTo(StringBuilder stringBuilder0, String s) {
        }

        private static Object checkValueForType(Property property0, Object object0) {
            if(object0 != null && (object0.getClass().isArray())) {
                throw new DaoException("Illegal value: found array, but simple object required");
            }
            if(property0.type == Date.class) {
                if((object0 instanceof Date)) {
                    return ((Date)object0).getTime();
                }
                if((object0 instanceof Long)) {
                    return object0;
                }
                throw new DaoException("Illegal date value: expected java.util.Date or Long for value " + object0);
            }
            if(property0.type == Boolean.TYPE || property0.type == Boolean.class) {
                if((object0 instanceof Boolean)) {
                    return (int)((Boolean)object0).booleanValue();
                }
                if((object0 instanceof Number)) {
                    switch(((Number)object0).intValue()) {
                        case 0: 
                        case 1: {
                            return object0;
                        }
                        default: {
                            throw new DaoException("Illegal boolean value: numbers must be 0 or 1, but was " + object0);
                        }
                    }
                }
                else if((object0 instanceof String)) {
                    if("TRUE".equalsIgnoreCase(((String)object0))) {
                        return (int)1;
                    }
                    if("FALSE".equalsIgnoreCase(((String)object0))) {
                        return (int)0;
                    }
                    throw new DaoException("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + object0);
                }
            }
            return object0;
        }

        private static Object[] checkValuesForType(Property property0, Object[] arr_object) {
        }
    }

    public static class StringCondition extends AbstractCondition {
        protected final String string;

        public StringCondition(String s) {
        }

        public StringCondition(String s, Object object0) {
        }

        public StringCondition(String s, Object[] arr_object) {
            super(arr_object);
            this.string = s;
        }

        @Override  // org.greenrobot.greendao.query.WhereCondition
        public void appendTo(StringBuilder stringBuilder0, String s) {
        }
    }

    void appendTo(StringBuilder arg1, String arg2);

    void appendValuesTo(List arg1);
}

