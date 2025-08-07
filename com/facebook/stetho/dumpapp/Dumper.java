package com.facebook.stetho.dumpapp;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Map;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.GnuParser;
import org.apache.commons.cli.ParseException;

public class Dumper {
    private final Map mDumperPlugins;
    private final GlobalOptions mGlobalOptions;
    private final CommandLineParser mParser;

    public Dumper(Iterable iterable0) {
        this(iterable0, new GnuParser());
    }

    public Dumper(Iterable iterable0, CommandLineParser commandLineParser0) {
    }

    private int doDump(InputStream inputStream0, PrintStream printStream0, PrintStream printStream1, String[] arr_s) throws ParseException, DumpException {
    }

    public int dump(InputStream inputStream0, PrintStream printStream0, PrintStream printStream1, String[] arr_s) {
    }

    private void dumpAvailablePlugins(PrintStream printStream0) {
    }

    private void dumpPluginOutput(InputStream inputStream0, PrintStream printStream0, PrintStream printStream1, CommandLine commandLine0) throws DumpException {
    }

    private void dumpUsage(PrintStream printStream0) {
    }

    private static Map generatePluginMap(Iterable iterable0) {
    }
}

