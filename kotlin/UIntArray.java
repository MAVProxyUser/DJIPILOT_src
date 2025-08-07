package kotlin;

import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.collections.UIntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class UIntArray implements Collection, KMappedMarker {
    static final class Iterator extends UIntIterator {
        private final int[] array;
        private int index;

        public Iterator(int[] arr_v) {
        }

        @Override  // kotlin.collections.UIntIterator
        public int eor() {
        }

        @Override
        public boolean hasNext() {
        }
    }

    private final int[] nvS;

    private UIntArray(int[] arr_v) {
    }

    public static int Illlllllllllllllllllllllllll(int[] arr_v) {
    }

    public static String Illllllllllllllllllllllllllll(int[] arr_v) {
    }

    public static final UIntArray Kk(int[] arr_v) {
    }

    public static int[] Kkk(int[] arr_v) {
    }

    public static boolean Kkkk(int[] arr_v) {
    }

    public static UIntIterator Kkkkk(int[] arr_v) {
    }

    public static int Kkkkkk(int[] arr_v) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
        return ArraysKt.contains(arr_v, v);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object object0) {
        return ((object0 instanceof UIntArray)) && (Intrinsics.areEqual(arr_v, ((UIntArray)object0).eoq()));
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Collection collection0) {
    }

    public boolean Xt(int v) {
    }

    public static int[] Xu(int v) {
    }

    public boolean Xv(int v) {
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
    }

    public static void eok() {
    }

    public UIntIterator eop() {
    }

    public final int[] eoq() {
        return this.nvS;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getSize() {
        return UIntArray.Kkkkkk(this.nvS);
    }

    @Override
    public int hashCode() {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public java.util.Iterator iterator() {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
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

