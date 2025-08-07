package dji.thirdparty.rx.internal.util;

import java.util.ArrayList;
import java.util.List;

public class LinkedArrayList {
    final int capacityHint;
    Object[] head;
    int indexInTail;
    volatile int size;
    Object[] tail;

    public LinkedArrayList(int v) {
    }

    public void add(Object object0) {
        if(this.size == 0) {
            this.head = new Object[this.capacityHint + 1];
            this.tail = this.head;
            this.head[0] = object0;
            this.indexInTail = 1;
            this.size = 1;
            return;
        }
        int v = this.indexInTail;
        int v1 = this.capacityHint;
        if(v == v1) {
            Object[] arr_object = new Object[v1 + 1];
            arr_object[0] = object0;
            this.tail[v1] = arr_object;
            this.tail = arr_object;
            this.indexInTail = 1;
            ++this.size;
            return;
        }
        this.tail[v] = object0;
        this.indexInTail = v + 1;
        ++this.size;
    }

    public int capacityHint() {
    }

    public Object[] head() {
    }

    public int indexInTail() {
    }

    public int size() {
    }

    public Object[] tail() {
    }

    List toList() {
        int v = this.capacityHint;
        int v1 = this.size;
        List list0 = new ArrayList(v1 + 1);
        Object[] arr_object = this.head();
        int v2 = 0;
        int v3 = 0;
        while(v2 < v1) {
            list0.add(arr_object[v3]);
            ++v2;
            ++v3;
            if(v3 != v) {
                continue;
            }
            arr_object = (Object[])arr_object[v];
            v3 = 0;
        }
        return list0;
    }

    @Override
    public String toString() {
    }
}

