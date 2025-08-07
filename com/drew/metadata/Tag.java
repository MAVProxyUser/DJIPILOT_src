package com.drew.metadata;

public class Tag {
    private final int hrj;
    private final Directory hrk;

    public Tag(int v, Directory directory0) {
        this.hrj = v;
        this.hrk = directory0;
    }

    public int cdm() {
    }

    public String cdn() {
        return String.format("0x%04x", ((int)this.hrj));
    }

    public boolean cdo() {
        return this.hrk.zK(this.hrj);
    }

    public String cdp() {
    }

    public String getDescription() {
    }

    public String getTagName() {
    }

    @Override
    public String toString() {
    }
}

