package com.chad.library.adapter.base.entity;

import java.io.Serializable;

public abstract class SectionEntity implements Serializable {
    public String header;
    public boolean isHeader;
    public Object t;

    public SectionEntity(Object object0) {
    }

    public SectionEntity(boolean z, String s) {
        this.isHeader = z;
        this.header = s;
        this.t = null;
    }
}

