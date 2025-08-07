package com.google.firebase.crashlytics.internal.ndk;

class ProcMapEntry {
    public final long address;
    public final String path;
    public final String perms;
    public final long size;

    public ProcMapEntry(long v, long v1, String s, String s1) {
        this.address = v;
        this.size = v1;
        this.perms = s;
        this.path = s1;
    }
}

