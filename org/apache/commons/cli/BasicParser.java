package org.apache.commons.cli;

public class BasicParser extends Parser {
    @Override  // org.apache.commons.cli.Parser
    protected String[] flatten(Options options0, String[] arr_s, boolean z) {
        return arr_s;
    }
}

