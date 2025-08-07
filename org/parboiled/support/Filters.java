package org.parboiled.support;

import java.util.Set;
import org.parboiled.Context;
import org.parboiled.Node;
import org.parboiled.Rule;
import org.parboiled.common.Predicate;
import org.parboiled.common.Predicates;
import org.parboiled.common.Tuple2;
import org.parboiled.matchers.Matcher;

public class Filters {
    public static final Predicate SKIP_EMPTY_OPTS;
    public static final Predicate SKIP_EMPTY_OPTS_AND_ZOMS;
    public static final Predicate SKIP_EMPTY_ZOMS;

    static {
        Filters.SKIP_EMPTY_OPTS = new Predicate() {
            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(Node node0) {
            }
        };
        Filters.SKIP_EMPTY_ZOMS = new Predicate() {
            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
                return this.apply(((Node)object0));
            }

            public boolean apply(Node node0) {
            }
        };
        Filters.SKIP_EMPTY_OPTS_AND_ZOMS = Predicates.and(Filters.SKIP_EMPTY_OPTS, Filters.SKIP_EMPTY_ZOMS);
    }

    public static Predicate fromLine(int v) {
        return new Predicate(v) {
            final int val$firstLine;

            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
                return this.apply(((Tuple2)object0));
            }

            public boolean apply(Tuple2 tuple20) {
                return ((Context)tuple20.a).getInputBuffer().getPosition(((Context)tuple20.a).getCurrentIndex()).line >= this.val$firstLine;
            }
        };
    }

    public static Predicate lines(int v, int v1) {

        final class org.parboiled.support.Filters.4 implements Predicate {
            final int val$firstLine;
            final int val$lastLine;

            org.parboiled.support.Filters.4(int v, int v1) {
                this.val$firstLine = v;
                this.val$lastLine = v1;
                super();
            }

            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(Tuple2 tuple20) {
            }
        }

    }

    public static Predicate onlyMatches() {

        final class org.parboiled.support.Filters.10 implements Predicate {
            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(Tuple2 tuple20) {
            }
        }

    }

    public static Predicate onlyMismatches() {

        final class org.parboiled.support.Filters.11 implements Predicate {
            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(Tuple2 tuple20) {
                return ((Boolean)tuple20.b).booleanValue() ^ 1;
            }
        }

    }

    public static Predicate onlyRules(Rule[] arr_rule) {

        final class org.parboiled.support.Filters.8 implements Predicate {
            final Rule[] val$rules;

            org.parboiled.support.Filters.8(Rule[] arr_rule) {
            }

            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(Tuple2 tuple20) {
            }
        }

    }

    public static Predicate preventLoops() {

        final class org.parboiled.support.Filters.3 implements Predicate {
            private final Set visited;

            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(Matcher matcher0) {
            }
        }

    }

    public static Predicate rules(Rule[] arr_rule) {

        final class org.parboiled.support.Filters.7 implements Predicate {
            final Rule[] val$rules;

            org.parboiled.support.Filters.7(Rule[] arr_rule) {
            }

            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
                return this.apply(((Tuple2)object0));
            }

            public boolean apply(Tuple2 tuple20) {
            }
        }

    }

    public static Predicate rulesBelow(Rule[] arr_rule) {

        final class org.parboiled.support.Filters.9 implements Predicate {
            final Rule[] val$rules;

            org.parboiled.support.Filters.9(Rule[] arr_rule) {
            }

            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(Tuple2 tuple20) {
            }
        }

    }

    public static Predicate untilLine(int v) {
        return new Predicate(v) {
            final int val$lastLine;

            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(Tuple2 tuple20) {
            }
        };
    }
}

