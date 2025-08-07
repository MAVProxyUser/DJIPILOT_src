package org.apache.commons.cli;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

public class CommandLine implements Serializable {
    private List args;
    private List options;
    private static final long serialVersionUID;

    void addArg(String s) {
    }

    void addOption(Option option0) {
    }

    public List getArgList() {
        return this.args;
    }

    public String[] getArgs() {
        String[] arr_s = new String[this.args.size()];
        this.args.toArray(arr_s);
        return arr_s;
    }

    public Object getOptionObject(char c) {
    }

    public Object getOptionObject(String s) {
        try {
            return this.getParsedOptionValue(s);
        }
        catch(ParseException parseException0) {
            System.err.println("Exception found converting " + s + " to desired type: " + parseException0.getMessage());
            return null;
        }
    }

    public Properties getOptionProperties(String s) {
    }

    public String getOptionValue(char c) {
    }

    public String getOptionValue(char c, String s) {
    }

    public String getOptionValue(String s) {
        String[] arr_s = this.getOptionValues(s);
        return arr_s == null ? null : arr_s[0];
    }

    public String getOptionValue(String s, String s1) {
    }

    public String[] getOptionValues(char c) {
        return this.getOptionValues(String.valueOf(c));
    }

    public String[] getOptionValues(String s) {
    }

    public Option[] getOptions() {
    }

    public Object getParsedOptionValue(String s) throws ParseException {
        String s1 = this.getOptionValue(s);
        Option option0 = this.resolveOption(s);
        if(option0 == null) {
            return null;
        }
        return s1 == null ? null : TypeHandler.createValue(s1, option0.getType());
    }

    public boolean hasOption(char c) {
    }

    public boolean hasOption(String s) {
        return this.options.contains(this.resolveOption(s));
    }

    public Iterator iterator() {
    }

    private Option resolveOption(String s) {
    }
}

