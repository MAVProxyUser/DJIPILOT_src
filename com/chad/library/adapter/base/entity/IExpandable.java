package com.chad.library.adapter.base.entity;

import java.util.List;

public interface IExpandable {
    int getLevel();

    List getSubItems();

    boolean isExpanded();

    void setExpanded(boolean arg1);
}

