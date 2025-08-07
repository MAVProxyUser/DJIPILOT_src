package kotlin.collections;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class ArrayDeque extends AbstractMutableList {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final int ed(int v, int v1) {
        }
    }

    private Object[] elementData;
    private int head;
    private static final int maxArraySize;
    private static final Object[] nwp;
    private static final int nwq;
    public static final Companion nwr;
    private int size;

    static {
    }

    public ArrayDeque() {
    }

    public ArrayDeque(int v) {
        Object[] arr_object;
        if(v == 0) {
            arr_object = ArrayDeque.nwp;
            this.elementData = arr_object;
            return;
        }
        if(v > 0) {
            arr_object = new Object[v];
            this.elementData = arr_object;
            return;
        }
        throw new IllegalArgumentException("Illegal Capacity: " + v);
    }

    public ArrayDeque(Collection collection0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0, int v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0, int v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0, int v) {
    }

    private final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function1 function10) {
        int v = 0;
        if(!this.isEmpty() && ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).length != 0) {
            int v1 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this) + this.size());
            int v2 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            if(ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this) < v1) {
                for(int v3 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this); v3 < v1; ++v3) {
                    Object object0 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v3];
                    if(((Boolean)function10.invoke(object0)).booleanValue()) {
                        ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v2] = object0;
                        ++v2;
                    }
                    else {
                        v = 1;
                    }
                }
                ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this), null, v2, v1);
            }
            else {
                int v4 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                int v5 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).length;
                int v6 = 0;
                while(v4 < v5) {
                    Object object1 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v4];
                    ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v4] = null;
                    if(((Boolean)function10.invoke(object1)).booleanValue()) {
                        ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v2] = object1;
                        ++v2;
                    }
                    else {
                        v6 = 1;
                    }
                    ++v4;
                }
                v2 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v2);
                while(v < v1) {
                    Object object2 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v];
                    ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v] = null;
                    if(((Boolean)function10.invoke(object2)).booleanValue()) {
                        ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v2] = object2;
                        v2 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v2);
                    }
                    else {
                        v6 = 1;
                    }
                    ++v;
                }
                v = v6;
            }
            if(v) {
                ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v2 - ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)));
            }
        }
        return v != 0;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0, int v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0, int v) {
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Collection collection0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0, Object[] arr_object) {
        arrayDeque0.elementData = arr_object;
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function2 function20) {
    }

    private final void XI(int v) {
        Object[] arr_object = new Object[v];
        ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elementData, arr_object, 0, this.head, this.elementData.length);
        ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elementData, arr_object, this.elementData.length - this.head, 0, this.head);
        this.head = 0;
        this.elementData = arr_object;
    }

    private final Object XJ(int v) {
        return ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v];
    }

    private final int XK(int v) {
    }

    private final int XL(int v) {
    }

    private final int XM(int v) {
    }

    private final int XN(int v) {
    }

    private final int XO(int v) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public void add(int v, Object object0) {
    }

    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    public final void addFirst(Object object0) {
    }

    public final void addLast(Object object0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean contains(Object object0) {
    }

    private final void ensureCapacity(int v) {
        if(v >= 0) {
            Object[] arr_object = this.elementData;
            if(v <= arr_object.length) {
                return;
            }
            if(arr_object == ArrayDeque.nwp) {
                this.elementData = new Object[RangesKt.eA(v, 10)];
                return;
            }
            this.XI(ArrayDeque.nwr.ed(arr_object.length, v));
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    public final Object eoG() {
    }

    public final Object eoH() {
    }

    public final Object eoI() {
    }

    public final Object eoJ() {
    }

    public final Object first() {
    }

    @Override
    public Object get(int v) {
        AbstractList.nwg.eb(v, this.size());
        return ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this) + v)];
    }

    @Override  // kotlin.collections.AbstractMutableList
    public int getSize() {
        return this.size;
    }

    @Override
    public int indexOf(Object object0) {
    }

    @Override
    public boolean isEmpty() {
    }

    public final Object last() {
    }

    @Override
    public int lastIndexOf(Object object0) {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public Object removeAt(int v) {
        AbstractList.nwg.eb(v, this.size());
        if(v == CollectionsKt.gG(this)) {
            return this.removeLast();
        }
        if(v == 0) {
            return this.removeFirst();
        }
        int v1 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.head + v);
        Object object0 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v1];
        if(v < this.size() >> 1) {
            int v2 = this.head;
            if(v1 >= v2) {
                ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elementData, this.elementData, v2 + 1, v2, v1);
            }
            else {
                ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elementData, this.elementData, 1, 0, v1);
                Object[] arr_object = this.elementData;
                arr_object[0] = arr_object[arr_object.length - 1];
                ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, arr_object, this.head + 1, this.head, arr_object.length - 1);
            }
            int v3 = this.head;
            this.elementData[v3] = null;
            this.head = this.XN(v3);
        }
        else {
            int v4 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.head + CollectionsKt.gG(this));
            if(v1 <= v4) {
                ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elementData, this.elementData, v1, v1 + 1, v4 + 1);
            }
            else {
                ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elementData, this.elementData, v1, v1 + 1, this.elementData.length);
                Object[] arr_object1 = this.elementData;
                arr_object1[arr_object1.length - 1] = arr_object1[0];
                ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_object1, arr_object1, 0, 1, v4 + 1);
            }
            this.elementData[v4] = null;
        }
        this.size = this.size() - 1;
        return object0;
    }

    public final Object removeFirst() {
    }

    public final Object removeLast() {
    }

    @Override
    public boolean retainAll(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        int v = 0;
        if(!this.isEmpty() && ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).length != 0) {
            int v1 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.head + this.size());
            int v2 = this.head;
            if(this.head < v1) {
                for(int v3 = this.head; v3 < v1; ++v3) {
                    Object object0 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v3];
                    if(collection0.contains(object0)) {
                        ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v2] = object0;
                        ++v2;
                    }
                    else {
                        v = 1;
                    }
                }
                ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this), null, v2, v1);
            }
            else {
                int v4 = this.head;
                int v5 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).length;
                int v6 = 0;
                while(v4 < v5) {
                    Object object1 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v4];
                    ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v4] = null;
                    if(collection0.contains(object1)) {
                        ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v2] = object1;
                        ++v2;
                    }
                    else {
                        v6 = 1;
                    }
                    ++v4;
                }
                v2 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v2);
                while(v < v1) {
                    Object object2 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v];
                    ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v] = null;
                    if(collection0.contains(object2)) {
                        ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)[v2] = object2;
                        v2 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v2);
                    }
                    else {
                        v6 = 1;
                    }
                    ++v;
                }
                v = v6;
            }
            if(v) {
                ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v2 - this.head));
            }
        }
        return v != 0;
    }

    @Override  // kotlin.collections.AbstractMutableList
    public Object set(int v, Object object0) {
    }
}

