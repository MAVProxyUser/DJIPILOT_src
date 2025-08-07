package org.apache.commons.cli;

public class MissingArgumentException extends ParseException {
    private Option option;

    public MissingArgumentException(String s) {
        super(s);
    }

    public MissingArgumentException(Option option0) {
    }

    public Option getOption() {
    }
}

