package org.apache.commons.cli;

import java.io.Serializable;
import java.util.List;

public class Option implements Serializable, Cloneable {
    public static final int UNINITIALIZED;
    public static final int UNLIMITED_VALUES;
    private String argName;
    private String description;
    private String longOpt;
    private int numberOfArgs;
    private String opt;
    private boolean optionalArg;
    private boolean required;
    private static final long serialVersionUID;
    private Object type;
    private List values;
    private char valuesep;

    public Option(String s, String s1) throws IllegalArgumentException {
    }

    public Option(String s, String s1, boolean z, String s2) throws IllegalArgumentException {
    }

    public Option(String s, boolean z, String s1) throws IllegalArgumentException {
        this(s, null, z, s1);
    }

    private void add(String s) {
    }

    public boolean addValue(String s) {
    }

    void addValueForProcessing(String s) {
        if(this.numberOfArgs != -1) {
            this.processValue(s);
            return;
        }
        throw new RuntimeException("NO_ARGS_ALLOWED");
    }

    void clearValues() {
    }

    @Override
    public Object clone() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getArgName() {
    }

    public int getArgs() {
    }

    public String getDescription() {
    }

    public int getId() {
    }

    String getKey() {
    }

    public String getLongOpt() {
    }

    public String getOpt() {
    }

    public Object getType() {
        return this.type;
    }

    public String getValue() {
        return this.hasNoValues() ? null : ((String)this.values.get(0));
    }

    public String getValue(int v) throws IndexOutOfBoundsException {
    }

    public String getValue(String s) {
    }

    public char getValueSeparator() {
    }

    public String[] getValues() {
        return this.hasNoValues() ? null : ((String[])this.values.toArray(new String[this.values.size()]));
    }

    public List getValuesList() {
    }

    public boolean hasArg() {
    }

    public boolean hasArgName() {
    }

    public boolean hasArgs() {
    }

    public boolean hasLongOpt() {
        return this.longOpt != null;
    }

    private boolean hasNoValues() {
        return this.values.isEmpty();
    }

    public boolean hasOptionalArg() {
    }

    public boolean hasValueSeparator() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isRequired() {
    }

    private void processValue(String s) {
    }

    public void setArgName(String s) {
    }

    public void setArgs(int v) {
    }

    public void setDescription(String s) {
    }

    public void setLongOpt(String s) {
        this.longOpt = s;
    }

    public void setOptionalArg(boolean z) {
        this.optionalArg = z;
    }

    public void setRequired(boolean z) {
    }

    public void setType(Object object0) {
    }

    public void setValueSeparator(char c) {
        this.valuesep = c;
    }

    @Override
    public String toString() {
        StringBuffer stringBuffer0 = new StringBuffer();
        stringBuffer0.append("[ option: ");
        stringBuffer0.append(this.opt);
        if(this.longOpt != null) {
            stringBuffer0.append(" ");
            stringBuffer0.append(this.longOpt);
        }
        stringBuffer0.append(" ");
        if(this.hasArgs()) {
            stringBuffer0.append("[ARG...]");
        }
        else if(this.hasArg()) {
            stringBuffer0.append(" [ARG]");
        }
        stringBuffer0.append(" :: ");
        stringBuffer0.append(this.description);
        if(this.type != null) {
            stringBuffer0.append(" :: ");
            stringBuffer0.append(this.type);
        }
        stringBuffer0.append(" ]");
        return stringBuffer0.toString();
    }
}

