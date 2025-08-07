package kotlin;

import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.collections.UShortIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class UShortArray implements Collection, KMappedMarker {
    static final class Iterator extends UShortIterator {
        private int index;
        private final short[] nvZ;

        public Iterator(short[] arr_v) {
        }

        @Override  // kotlin.collections.UShortIterator
        public short eoA() {
        }

        @Override
        public boolean hasNext() {
        }
    }

    private final short[] nvY;

    private UShortArray(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "storage");
        super();
        this.nvY = arr_v;
    }

    public boolean Illlllllllll(short v) {
    }

    public boolean Illllllllllll(short v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    public static final UShortArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    public static short[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_v, "storage");
        return arr_v;
    }

    public static final short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    public static UShortIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, int v, short v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Object object0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        if(!collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(((object0 instanceof UShort)) && (ArraysKt.contains(arr_v, ((UShort)object0).eox()))) {
                    continue;
                }
                return false;
            }
        }
        return true;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short v) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short[] arr_v, short[] arr_v1) {
    }

    public static short[] XF(int v) {
        return UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new short[v]);
    }

    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public final boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nvY, collection0);
    }

    public static void eok() {
    }

    public UShortIterator eoy() {
    }

    public final short[] eoz() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getSize() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public boolean isEmpty() {
        return UShortArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nvY);
    }

    @Override
    public java.util.Iterator iterator() {
    }

    @Override
    public boolean remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }

    @Override
    public final int size() {
    }

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }

    @Override
    public String toString() {
    }
}

