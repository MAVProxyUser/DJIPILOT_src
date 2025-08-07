package com.chad.library.adapter.base.entity;

import java.io.Serializable;

public abstract class SectionMultiEntity implements MultiItemEntity, Serializable {
    public String header;
    public boolean isHeader;
    public Object t;

    public SectionMultiEntity(Object object0) {
    }

    public SectionMultiEntity(boolean z, String s) {
        this.isHeader = z;
        this.header = s;
        this.t = null;
    }
}

