package dji.thirdparty.io.reactivex.internal.util;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.org.reactivestreams.Subscriber;

public class AppendOnlyLinkedArrayList {
    public interface NonThrowingPredicate extends Predicate {
        @Override  // dji.thirdparty.io.reactivex.functions.Predicate
        boolean test(Object arg1);
    }

    final int capacity;
    final Object[] head;
    int offset;
    Object[] tail;

    public AppendOnlyLinkedArrayList(int v) {
    }

    public boolean accept(Observer observer0) {
    }

    public boolean accept(Subscriber subscriber0) {
    }

    public void add(Object object0) {
        int v = this.capacity;
        int v1 = this.offset;
        if(v1 == v) {
            Object[] arr_object = new Object[v + 1];
            this.tail[v] = arr_object;
            this.tail = arr_object;
            v1 = 0;
        }
        this.tail[v1] = object0;
        this.offset = v1 + 1;
    }

    public void forEachWhile(NonThrowingPredicate appendOnlyLinkedArrayList$NonThrowingPredicate0) {
    }

    public void forEachWhile(Object object0, BiPredicate biPredicate0) throws Exception {
    }

    public void setFirst(Object object0) {
    }
}

