package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Predicate;
import org.reactivestreams.Subscriber;

public class AppendOnlyLinkedArrayList {
    public interface NonThrowingPredicate extends Predicate {
        @Override  // io.reactivex.functions.Predicate
        boolean test(Object arg1);
    }

    final int capacity;
    final Object[] head;
    int offset;
    Object[] tail;

    public AppendOnlyLinkedArrayList(int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        Object[] arr_object = this.head;
        int v = this.capacity;
        while(true) {
            if(arr_object == null) {
                return false;
            }
            for(int v1 = 0; v1 < v; ++v1) {
                Object object0 = arr_object[v1];
                if(object0 == null) {
                    break;
                }
                if(NotificationLite.acceptFull(object0, subscriber0)) {
                    return true;
                }
            }
            arr_object = (Object[])arr_object[v];
        }
        return false;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, BiPredicate biPredicate0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NonThrowingPredicate appendOnlyLinkedArrayList$NonThrowingPredicate0) {
    }

    public void add(Object object0) {
    }

    public void setFirst(Object object0) {
    }
}

