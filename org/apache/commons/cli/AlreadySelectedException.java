package org.apache.commons.cli;

public class AlreadySelectedException extends ParseException {
    private OptionGroup group;
    private Option option;

    public AlreadySelectedException(String s) {
        super(s);
    }

    public AlreadySelectedException(OptionGroup optionGroup0, Option option0) {
    }

    public Option getOption() {
    }

    public OptionGroup getOptionGroup() {
    }
}

