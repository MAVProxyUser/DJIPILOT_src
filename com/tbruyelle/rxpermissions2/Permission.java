package com.tbruyelle.rxpermissions2;

public class Permission {
    public final boolean iAV;
    public final boolean iAW;
    public final String name;

    public Permission(String s, boolean z) {
        this(s, z, false);
    }

    public Permission(String s, boolean z, boolean z1) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.iAV != ((Permission)object0).iAV) {
                return false;
            }
            return this.iAW == ((Permission)object0).iAW ? this.name.equals(((Permission)object0).name) : false;
        }
        return false;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

