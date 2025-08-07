package org.parboiled.errors;

public class ParsingException extends RuntimeException {
    public ParsingException() {
    }

    public ParsingException(String s) {
    }

    public ParsingException(String s, Throwable throwable0) {
    }

    public ParsingException(String s, Object[] arr_object) {
    }

    public ParsingException(Throwable throwable0) {
    }

    public ParsingException(Throwable throwable0, String s, Object[] arr_object) {
        super(String.format(s, arr_object), throwable0);
    }
}

