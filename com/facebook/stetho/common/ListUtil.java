package com.facebook.stetho.common;

import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public final class ListUtil {
    static final class FiveItemImmutableList extends AbstractList implements ImmutableList {
        private final Object mItem0;
        private final Object mItem1;
        private final Object mItem2;
        private final Object mItem3;
        private final Object mItem4;

        public FiveItemImmutableList(Object object0, Object object1, Object object2, Object object3, Object object4) {
        }

        @Override
        public Object get(int v) {
        }

        @Override
        public int size() {
        }
    }

    static final class FourItemImmutableList extends AbstractList implements ImmutableList {
        private final Object mItem0;
        private final Object mItem1;
        private final Object mItem2;
        private final Object mItem3;

        public FourItemImmutableList(Object object0, Object object1, Object object2, Object object3) {
        }

        @Override
        public Object get(int v) {
        }

        @Override
        public int size() {
        }
    }

    static final class ImmutableArrayList extends AbstractList implements ImmutableList {
        private final Object[] mArray;

        public ImmutableArrayList(Object[] arr_object) {
        }

        @Override
        public Object get(int v) {
            return this.mArray[v];
        }

        @Override
        public int size() {
        }
    }

    interface ImmutableList extends List, RandomAccess {
    }

    static final class OneItemImmutableList extends AbstractList implements ImmutableList {
        private final Object mItem;

        public OneItemImmutableList(Object object0) {
        }

        @Override
        public Object get(int v) {
            if(v == 0) {
                return this.mItem;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override
        public int size() {
        }
    }

    static final class ThreeItemImmutableList extends AbstractList implements ImmutableList {
        private final Object mItem0;
        private final Object mItem1;
        private final Object mItem2;

        public ThreeItemImmutableList(Object object0, Object object1, Object object2) {
        }

        @Override
        public Object get(int v) {
        }

        @Override
        public int size() {
        }
    }

    static final class TwoItemImmutableList extends AbstractList implements ImmutableList {
        private final Object mItem0;
        private final Object mItem1;

        public TwoItemImmutableList(Object object0, Object object1) {
        }

        @Override
        public Object get(int v) {
        }

        @Override
        public int size() {
        }
    }

    public static List copyToImmutableList(List list0) {
        if((list0 instanceof ImmutableList)) {
            return list0;
        }
        switch(list0.size()) {
            case 0: {
                return Collections.emptyList();
            }
            case 1: {
                return new OneItemImmutableList(list0.get(0));
            }
            case 2: {
                return new TwoItemImmutableList(list0.get(0), list0.get(1));
            }
            case 3: {
                return new ThreeItemImmutableList(list0.get(0), list0.get(1), list0.get(2));
            }
            case 4: {
                return new FourItemImmutableList(list0.get(0), list0.get(1), list0.get(2), list0.get(3));
            }
            case 5: {
                return new FiveItemImmutableList(list0.get(0), list0.get(1), list0.get(2), list0.get(3), list0.get(4));
            }
            default: {
                return new ImmutableArrayList(list0.toArray());
            }
        }
    }

    public static boolean identityEquals(List list0, List list1) {
    }

    public static List newImmutableList(Object object0) {
        return new OneItemImmutableList(object0);
    }

    public static List newImmutableList(Object object0, Object object1) {
    }
}

