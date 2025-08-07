package com.facebook.stetho.dumpapp;

public interface DumperPlugin {
    void dump(DumperContext arg1) throws DumpException;

    String getName();
}

