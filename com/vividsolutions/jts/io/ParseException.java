package com.vividsolutions.jts.io;

public class ParseException extends Exception {
    public ParseException(Exception exception0) {
        this(exception0.toString());
    }

    public ParseException(String s) {
        super(s);
    }
}

