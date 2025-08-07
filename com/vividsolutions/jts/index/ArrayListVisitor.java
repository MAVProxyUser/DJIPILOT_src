package com.vividsolutions.jts.index;

import java.util.ArrayList;

public class ArrayListVisitor implements ItemVisitor {
    private ArrayList items;

    @Override  // com.vividsolutions.jts.index.ItemVisitor
    public void eB(Object object0) {
        this.items.add(object0);
    }

    public ArrayList getItems() {
        return this.items;
    }
}

