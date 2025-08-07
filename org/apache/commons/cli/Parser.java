package org.apache.commons.cli;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Properties;

public abstract class Parser implements CommandLineParser {
    protected CommandLine cmd;
    private Options options;
    private List requiredOptions;

    protected void checkRequiredOptions() throws MissingOptionException {
        if(this.getRequiredOptions().isEmpty()) {
            return;
        }
        throw new MissingOptionException(this.getRequiredOptions());
    }

    protected abstract String[] flatten(Options arg1, String[] arg2, boolean arg3);

    protected Options getOptions() {
    }

    protected List getRequiredOptions() {
    }

    @Override  // org.apache.commons.cli.CommandLineParser
    public CommandLine parse(Options options0, String[] arr_s) throws ParseException {
    }

    public CommandLine parse(Options options0, String[] arr_s, Properties properties0) throws ParseException {
    }

    public CommandLine parse(Options options0, String[] arr_s, Properties properties0, boolean z) throws ParseException {
    }

    @Override  // org.apache.commons.cli.CommandLineParser
    public CommandLine parse(Options options0, String[] arr_s, boolean z) throws ParseException {
    }

    public void processArgs(Option option0, ListIterator listIterator0) throws ParseException {
    }

    protected void processOption(String s, ListIterator listIterator0) throws ParseException {
    }

    protected void processProperties(Properties properties0) {
    }

    protected void setOptions(Options options0) {
        this.options = options0;
        this.requiredOptions = new ArrayList(options0.getRequiredOptions());
    }
}

