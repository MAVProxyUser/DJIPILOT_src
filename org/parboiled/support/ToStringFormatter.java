package org.parboiled.support;

import org.parboiled.common.Formatter;

public class ToStringFormatter implements Formatter {
    private final String nullString;

    public ToStringFormatter() {
    }

    public ToStringFormatter(String s) {
        this.nullString = s;
    }

    @Override  // org.parboiled.common.Formatter
    public String format(Object object0) {
    }
}

