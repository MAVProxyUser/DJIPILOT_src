package com.vividsolutions.jts.index.bintree;

import java.util.Collection;
import java.util.List;

public abstract class NodeBase {
    protected Node[] iES;
    protected List items;

    protected abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Interval arg1);

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interval interval0, double f) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interval interval0, Collection collection0) {
    }

    public void add(Object object0) {
    }

    int cHG() {
        int v = 0;
        for(int v1 = 0; v1 < 2; ++v1) {
            Node[] arr_node = this.iES;
            if(arr_node[v1] != null) {
                int v2 = arr_node[v1].cHG();
                if(v2 > v) {
                    v = v2;
                }
            }
        }
        return v + 1;
    }

    int cHH() {
    }

    public List ek(List list0) {
    }

    public List getItems() {
    }

    int size() {
    }
}

