package org.apache.commons.cli;

public interface CommandLineParser {
    CommandLine parse(Options arg1, String[] arg2) throws ParseException;

    CommandLine parse(Options arg1, String[] arg2, boolean arg3) throws ParseException;
}

