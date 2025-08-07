package com.facebook.stetho.inspector.console;

public interface RuntimeRepl {
    Object evaluate(String arg1) throws Throwable;
}

