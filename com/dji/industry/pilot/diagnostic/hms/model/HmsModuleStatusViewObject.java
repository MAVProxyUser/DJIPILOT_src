package com.dji.industry.pilot.diagnostic.hms.model;

import java.util.Objects;

public class HmsModuleStatusViewObject extends HmsModule {
    private final int ddZ;
    private final int dea;
    private final int mId;

    public HmsModuleStatusViewObject(int v, int v1, int v2, int v3) {
    }

    public HmsModuleStatusViewObject(int v, int v1, int v2, int v3, int v4) {
    }

    public int alA() {
    }

    public int alB() {
        return this.dea;
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.HmsModule
    public boolean equals(Object object0) {
    }

    public int getId() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.model.HmsModule
    public int hashCode() {
        return Objects.hash(new Object[]{super.hashCode(), this.getId(), this.alA(), this.alB()});
    }
}

