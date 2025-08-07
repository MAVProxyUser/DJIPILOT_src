package com.chad.library.adapter.base.entity;

import java.util.List;

public abstract class AbstractExpandableItem implements IExpandable {
    protected boolean mExpandable;
    protected List mSubItems;

    public AbstractExpandableItem() {
        this.mExpandable = false;
    }

    public void addSubItem(int v, Object object0) {
    }

    public void addSubItem(Object object0) {
    }

    public boolean contains(Object object0) {
    }

    public Object getSubItem(int v) {
        return !this.hasSubItem() || v >= this.mSubItems.size() ? null : this.mSubItems.get(v);
    }

    public int getSubItemPosition(Object object0) {
    }

    @Override  // com.chad.library.adapter.base.entity.IExpandable
    public List getSubItems() {
    }

    public boolean hasSubItem() {
        return this.mSubItems != null && this.mSubItems.size() > 0;
    }

    @Override  // com.chad.library.adapter.base.entity.IExpandable
    public boolean isExpanded() {
        return this.mExpandable;
    }

    public boolean removeSubItem(int v) {
    }

    public boolean removeSubItem(Object object0) {
    }

    @Override  // com.chad.library.adapter.base.entity.IExpandable
    public void setExpanded(boolean z) {
        this.mExpandable = z;
    }

    public void setSubItems(List list0) {
    }
}

