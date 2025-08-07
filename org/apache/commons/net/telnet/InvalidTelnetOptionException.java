package org.apache.commons.net.telnet;

public class InvalidTelnetOptionException extends Exception {
    private final String msg;
    private final int optionCode;
    private static final long serialVersionUID;

    public InvalidTelnetOptionException(String s, int v) {
    }

    @Override
    public String getMessage() {
    }
}

