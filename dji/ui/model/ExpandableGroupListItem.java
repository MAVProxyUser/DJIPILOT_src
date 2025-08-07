package dji.ui.model;

import java.util.ArrayList;

public class ExpandableGroupListItem {
    public boolean enabled;
    public String mKT;
    public static final int mKZ;
    public static final int mLa;
    public static final int mLb;
    public int mLc;
    public String mLd;
    public int mLe;
    public int mLf;
    public final ArrayList mLg;
    public int mto;
    private boolean selected;

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return this.mLc;
    }

    public boolean isSelected() {
    }

    public void setSelected(boolean z) {
    }

    @Override
    public String toString() {
        return "group[" + this.mLd + "]" + "child[" + this.mLg.size() + "]";
    }
}

