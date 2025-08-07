package org.apache.commons.cli;

public final class OptionBuilder {
    private static String argName;
    private static String description;
    private static OptionBuilder instance;
    private static String longopt;
    private static int numberOfArgs;
    private static boolean optionalArg;
    private static boolean required;
    private static Object type;
    private static char valuesep;

    static {
    }

    public static Option create() throws IllegalArgumentException {
    }

    public static Option create(char c) throws IllegalArgumentException {
    }

    public static Option create(String s) throws IllegalArgumentException {
    }

    public static OptionBuilder hasArg() {
    }

    public static OptionBuilder hasArg(boolean z) {
    }

    public static OptionBuilder hasArgs() {
        OptionBuilder.numberOfArgs = -2;
        return OptionBuilder.instance;
    }

    public static OptionBuilder hasArgs(int v) {
        OptionBuilder.numberOfArgs = v;
        return OptionBuilder.instance;
    }

    public static OptionBuilder hasOptionalArg() {
    }

    public static OptionBuilder hasOptionalArgs() {
        OptionBuilder.numberOfArgs = -2;
        OptionBuilder.optionalArg = true;
        return OptionBuilder.instance;
    }

    public static OptionBuilder hasOptionalArgs(int v) {
    }

    public static OptionBuilder isRequired() {
    }

    public static OptionBuilder isRequired(boolean z) {
    }

    private static void reset() {
    }

    public static OptionBuilder withArgName(String s) {
    }

    public static OptionBuilder withDescription(String s) {
    }

    public static OptionBuilder withLongOpt(String s) {
    }

    public static OptionBuilder withType(Object object0) {
    }

    public static OptionBuilder withValueSeparator() {
    }

    public static OptionBuilder withValueSeparator(char c) {
    }
}

