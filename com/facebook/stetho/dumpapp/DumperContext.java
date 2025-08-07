package com.facebook.stetho.dumpapp;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import org.apache.commons.cli.CommandLineParser;

public class DumperContext {
    private final List mArgs;
    private final CommandLineParser mParser;
    private final PrintStream mStderr;
    private final InputStream mStdin;
    private final PrintStream mStdout;

    protected DumperContext(DumperContext dumperContext0, List list0) {
    }

    public DumperContext(InputStream inputStream0, PrintStream printStream0, PrintStream printStream1, CommandLineParser commandLineParser0, List list0) {
    }

    public List getArgsAsList() {
        return this.mArgs;
    }

    public CommandLineParser getParser() {
    }

    public PrintStream getStderr() {
    }

    public InputStream getStdin() {
    }

    public PrintStream getStdout() {
    }
}

