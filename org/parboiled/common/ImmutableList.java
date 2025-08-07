package org.parboiled.common;

import java.util.AbstractList;
import java.util.List;

public abstract class ImmutableList extends AbstractList {
    static class RegularList extends ImmutableList {
        private final Object[] elements;

        private RegularList(Object[] arr_object) {
        }

        RegularList(Object[] arr_object, org.parboiled.common.ImmutableList.1 immutableList$10) {
        }

        static Object[] access$500(RegularList immutableList$RegularList0) {
        }

        @Override  // org.parboiled.common.ImmutableList
        public ImmutableList append(Object object0) {
        }

        @Override
        public Object get(int v) {
        }

        @Override
        public int size() {
        }
    }

    static class SingleElementList extends ImmutableList {
        private final Object element;

        public SingleElementList(Object object0) {
        }

        static Object access$200(SingleElementList immutableList$SingleElementList0) {
            return immutableList$SingleElementList0.element;
        }

        @Override  // org.parboiled.common.ImmutableList
        public ImmutableList append(Object object0) {
        }

        @Override
        public Object get(int v) {
        }

        @Override
        public int size() {
        }
    }

    static class TwoElementList extends ImmutableList {
        private final Object element0;
        private final Object element1;

        private TwoElementList(Object object0, Object object1) {
            this.element0 = object0;
            this.element1 = object1;
        }

        TwoElementList(Object object0, Object object1, org.parboiled.common.ImmutableList.1 immutableList$10) {
        }

        static Object access$300(TwoElementList immutableList$TwoElementList0) {
            return immutableList$TwoElementList0.element0;
        }

        static Object access$400(TwoElementList immutableList$TwoElementList0) {
        }

        @Override  // org.parboiled.common.ImmutableList
        public ImmutableList append(Object object0) {
        }

        @Override
        public Object get(int v) {
        }

        @Override
        public int size() {
            return 2;
        }
    }

    private static final ImmutableList EMPTY_LIST;

    static {
    }

    public abstract ImmutableList append(Object arg1);

    public static ImmutableList copyOf(List list0) {
    }

    public static ImmutableList of() {
        return ImmutableList.EMPTY_LIST;
    }

    public static ImmutableList of(Object object0) {
    }

    public static ImmutableList of(Object object0, Object object1) {
    }

    public static ImmutableList of(Object object0, Object object1, Object object2) {
    }

    public static ImmutableList of(Object object0, ImmutableList immutableList0) {
    }

    public static ImmutableList of(Object object0, Object[] arr_object) {
    }

    public static ImmutableList of(ImmutableList immutableList0, Object object0) {
    }

    public static ImmutableList of(Object[] arr_object) {
    }

    public static ImmutableList of(Object[] arr_object, Object object0) {
        Preconditions.checkArgNotNull(arr_object, "first");
        return new RegularList(Utils.arrayOf(((Object[])arr_object.clone()), object0), null);
    }

    final class org.parboiled.common.ImmutableList.1 extends ImmutableList {
        org.parboiled.common.ImmutableList.1() {
            super();
        }

        @Override  // org.parboiled.common.ImmutableList
        public ImmutableList append(Object object0) {
        }

        @Override
        public Object get(int v) {
        }

        @Override
        public int size() {
        }
    }

}

