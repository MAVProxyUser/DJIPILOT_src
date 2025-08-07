package org.parboiled.common;

import java.util.Collection;

public final class Predicates {
    static class AlwaysFalsePredicate implements Predicate {
        private static final Predicate INSTANCE;

        static {
        }

        static Predicate access$100() {
            return AlwaysFalsePredicate.INSTANCE;
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    static class AlwaysTruePredicate implements Predicate {
        private static final Predicate INSTANCE;

        static {
            AlwaysTruePredicate.INSTANCE = new AlwaysTruePredicate();
        }

        static Predicate access$000() {
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    static class AndPredicate implements Predicate {
        private final Collection components;

        private AndPredicate(Collection collection0) {
        }

        AndPredicate(Collection collection0, org.parboiled.common.Predicates.1 predicates$10) {
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
            for(Object object1: this.components) {
                if(((Predicate)object1).apply(object0)) {
                    continue;
                }
                return false;
            }
            return true;
        }

        @Override
        public String toString() {
        }
    }

    static class InPredicate implements Predicate {
        private final Collection target;

        private InPredicate(Collection collection0) {
        }

        InPredicate(Collection collection0, org.parboiled.common.Predicates.1 predicates$10) {
            this(collection0);
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    static class InstanceOfPredicate implements Predicate {
        private final Class clazz;

        private InstanceOfPredicate(Class class0) {
        }

        InstanceOfPredicate(Class class0, org.parboiled.common.Predicates.1 predicates$10) {
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
            return this.clazz.isInstance(object0);
        }

        @Override
        public String toString() {
            return "IsInstanceOf(" + this.clazz.getName() + ")";
        }
    }

    static class IsEqualToPredicate implements Predicate {
        private final Object target;

        private IsEqualToPredicate(Object object0) {
        }

        IsEqualToPredicate(Object object0, org.parboiled.common.Predicates.1 predicates$10) {
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    static class IsNullPredicate implements Predicate {
        private static final Predicate INSTANCE;

        static {
        }

        static Predicate access$200() {
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    static class NotNullPredicate implements Predicate {
        private static final Predicate INSTANCE;

        static {
        }

        static Predicate access$300() {
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    static class NotPredicate implements Predicate {
        private final Predicate predicate;

        private NotPredicate(Predicate predicate0) {
        }

        NotPredicate(Predicate predicate0, org.parboiled.common.Predicates.1 predicates$10) {
            this(predicate0);
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    static class OrPredicate implements Predicate {
        private final Collection components;

        private OrPredicate(Collection collection0) {
        }

        OrPredicate(Collection collection0, org.parboiled.common.Predicates.1 predicates$10) {
        }

        @Override  // org.parboiled.common.Predicate
        public boolean apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    public static Predicate alwaysFalse() {
    }

    public static Predicate alwaysTrue() {
        return AlwaysTruePredicate.access$000();
    }

    public static Predicate and(Collection collection0) {
        return new AndPredicate(collection0, null);
    }

    public static Predicate and(Predicate predicate0, Predicate predicate1) {
        Preconditions.checkArgNotNull(predicate0, "first");
        Preconditions.checkArgNotNull(predicate1, "second");
        return new AndPredicate(ImmutableList.of(predicate0, predicate1), null);
    }

    public static Predicate and(Predicate[] arr_predicate) {
    }

    public static Predicate equalTo(Object object0) {
        return object0 == null ? Predicates.isNull() : new IsEqualToPredicate(object0, null);
    }

    public static Predicate in(Collection collection0) {
    }

    public static Predicate instanceOf(Class class0) {
    }

    public static Predicate isNull() {
    }

    public static Predicate not(Predicate predicate0) {
    }

    public static Predicate notNull() {
    }

    public static Predicate or(Collection collection0) {
    }

    public static Predicate or(Predicate predicate0, Predicate predicate1) {
    }

    public static Predicate or(Predicate[] arr_predicate) {
        return new OrPredicate(ImmutableList.of(arr_predicate), null);
    }

    class org.parboiled.common.Predicates.1 {
    }

}

