package com.drew.metadata;

import java.util.HashMap;

public final class ErrorDirectory extends Directory {
    public ErrorDirectory() {
    }

    public ErrorDirectory(String s) {
    }

    @Override  // com.drew.metadata.Directory
    protected HashMap cdd() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }

    @Override  // com.drew.metadata.Directory
    public String getTagName(int v) {
    }

    @Override  // com.drew.metadata.Directory
    public void setObject(int v, Object object0) {
        throw new UnsupportedOperationException(String.format("Cannot add value to %s.", ErrorDirectory.class.getName()));
    }

    @Override  // com.drew.metadata.Directory
    public boolean zK(int v) {
    }
}

