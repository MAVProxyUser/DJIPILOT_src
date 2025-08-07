package org.apache.commons.cli;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class HelpFormatter {
    static class OptionComparator implements Comparator {
        private OptionComparator() {
        }

        OptionComparator(HelpFormatter.1 helpFormatter$10) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    public static final String DEFAULT_ARG_NAME;
    public static final int DEFAULT_DESC_PAD;
    public static final int DEFAULT_LEFT_PAD;
    public static final String DEFAULT_LONG_OPT_PREFIX;
    public static final String DEFAULT_OPT_PREFIX;
    public static final String DEFAULT_SYNTAX_PREFIX;
    public static final int DEFAULT_WIDTH;
    public String defaultArgName;
    public int defaultDescPad;
    public int defaultLeftPad;
    public String defaultLongOptPrefix;
    public String defaultNewLine;
    public String defaultOptPrefix;
    public String defaultSyntaxPrefix;
    public int defaultWidth;
    protected Comparator optionComparator;

    private static void appendOption(StringBuffer stringBuffer0, Option option0, boolean z) {
    }

    private void appendOptionGroup(StringBuffer stringBuffer0, OptionGroup optionGroup0) {
    }

    protected String createPadding(int v) {
        StringBuffer stringBuffer0 = new StringBuffer(v);
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuffer0.append(' ');
        }
        return stringBuffer0.toString();
    }

    protected int findWrapPos(String s, int v, int v1) {
    }

    public String getArgName() {
    }

    public int getDescPadding() {
    }

    public int getLeftPadding() {
        return this.defaultLeftPad;
    }

    public String getLongOptPrefix() {
    }

    public String getNewLine() {
        return this.defaultNewLine;
    }

    public String getOptPrefix() {
    }

    public Comparator getOptionComparator() {
    }

    public String getSyntaxPrefix() {
    }

    public int getWidth() {
    }

    public void printHelp(int v, String s, String s1, Options options0, String s2) {
        this.printHelp(v, s, s1, options0, s2, false);
    }

    public void printHelp(int v, String s, String s1, Options options0, String s2, boolean z) {
        PrintWriter printWriter0 = new PrintWriter(System.out);
        this.printHelp(printWriter0, v, s, s1, options0, this.defaultLeftPad, this.defaultDescPad, s2, z);
        printWriter0.flush();
    }

    public void printHelp(PrintWriter printWriter0, int v, String s, String s1, Options options0, int v1, int v2, String s2) {
    }

    public void printHelp(PrintWriter printWriter0, int v, String s, String s1, Options options0, int v1, int v2, String s2, boolean z) {
        if(s != null && s.length() != 0) {
            if(z) {
                this.printUsage(printWriter0, v, s, options0);
            }
            else {
                this.printUsage(printWriter0, v, s);
            }
            if(s1 != null && s1.trim().length() > 0) {
                this.printWrapped(printWriter0, v, s1);
            }
            this.printOptions(printWriter0, v, options0, v1, v2);
            if(s2 != null && s2.trim().length() > 0) {
                this.printWrapped(printWriter0, v, s2);
            }
            return;
        }
        throw new IllegalArgumentException("cmdLineSyntax not provided");
    }

    public void printHelp(String s, String s1, Options options0, String s2) {
    }

    public void printHelp(String s, String s1, Options options0, String s2, boolean z) {
    }

    public void printHelp(String s, Options options0) {
        this.printHelp(this.defaultWidth, s, null, options0, null, false);
    }

    public void printHelp(String s, Options options0, boolean z) {
    }

    public void printOptions(PrintWriter printWriter0, int v, Options options0, int v1, int v2) {
        StringBuffer stringBuffer0 = new StringBuffer();
        this.renderOptions(stringBuffer0, v, options0, v1, v2);
        printWriter0.println(stringBuffer0.toString());
    }

    public void printUsage(PrintWriter printWriter0, int v, String s) {
    }

    public void printUsage(PrintWriter printWriter0, int v, String s, Options options0) {
    }

    public void printWrapped(PrintWriter printWriter0, int v, int v1, String s) {
    }

    public void printWrapped(PrintWriter printWriter0, int v, String s) {
    }

    protected StringBuffer renderOptions(StringBuffer stringBuffer0, int v, Options options0, int v1, int v2) {
        String s = this.createPadding(v1);
        String s1 = this.createPadding(v2);
        ArrayList arrayList0 = new ArrayList();
        List list0 = options0.helpOptions();
        Collections.sort(list0, this.getOptionComparator());
        int v4 = 0;
        for(Object object0: list0) {
            Option option0 = (Option)object0;
            StringBuffer stringBuffer1 = new StringBuffer(8);
            if(option0.getOpt() == null) {
                stringBuffer1.append(s);
                stringBuffer1.append("   " + this.defaultLongOptPrefix);
                stringBuffer1.append(option0.getLongOpt());
            }
            else {
                stringBuffer1.append(s);
                stringBuffer1.append(this.defaultOptPrefix);
                stringBuffer1.append(option0.getOpt());
                if(option0.hasLongOpt()) {
                    stringBuffer1.append(',');
                    stringBuffer1.append(this.defaultLongOptPrefix);
                    stringBuffer1.append(option0.getLongOpt());
                }
            }
            if(option0.hasArg()) {
                if(option0.hasArgName()) {
                    stringBuffer1.append(" <");
                    stringBuffer1.append(option0.getArgName());
                    stringBuffer1.append(">");
                }
                else {
                    stringBuffer1.append(' ');
                }
            }
            arrayList0.add(stringBuffer1);
            if(stringBuffer1.length() <= v4) {
                continue;
            }
            v4 = stringBuffer1.length();
        }
        Iterator iterator1 = list0.iterator();
        for(int v3 = 0; iterator1.hasNext(); ++v3) {
            Object object1 = iterator1.next();
            Option option1 = (Option)object1;
            StringBuffer stringBuffer2 = new StringBuffer(arrayList0.get(v3).toString());
            if(stringBuffer2.length() < v4) {
                stringBuffer2.append(this.createPadding(v4 - stringBuffer2.length()));
            }
            stringBuffer2.append(s1);
            if(option1.getDescription() != null) {
                stringBuffer2.append(option1.getDescription());
            }
            this.renderWrappedText(stringBuffer0, v, v4 + v2, stringBuffer2.toString());
            if(iterator1.hasNext()) {
                stringBuffer0.append(this.defaultNewLine);
            }
        }
        return stringBuffer0;
    }

    protected StringBuffer renderWrappedText(StringBuffer stringBuffer0, int v, int v1, String s) {
        int v2 = this.findWrapPos(s, v, 0);
        if(v2 == -1) {
            stringBuffer0.append(this.rtrim(s));
            return stringBuffer0;
        }
        stringBuffer0.append(this.rtrim(s.substring(0, v2)));
        stringBuffer0.append(this.defaultNewLine);
        if(v1 >= v) {
            v1 = 1;
        }
        String s1 = this.createPadding(v1);
        while(true) {
            s = s1 + s.substring(v2).trim();
            v2 = this.findWrapPos(s, v, 0);
            if(v2 == -1) {
                break;
            }
            if(s.length() > v && v2 == v1 - 1) {
                v2 = v;
            }
            stringBuffer0.append(this.rtrim(s.substring(0, v2)));
            stringBuffer0.append(this.defaultNewLine);
        }
        stringBuffer0.append(s);
        return stringBuffer0;
    }

    protected String rtrim(String s) {
    }

    public void setArgName(String s) {
        this.defaultArgName = s;
    }

    public void setDescPadding(int v) {
        this.defaultDescPad = v;
    }

    public void setLeftPadding(int v) {
    }

    public void setLongOptPrefix(String s) {
    }

    public void setNewLine(String s) {
    }

    public void setOptPrefix(String s) {
    }

    public void setOptionComparator(Comparator comparator0) {
        if(comparator0 == null) {
            this.optionComparator = new OptionComparator(null);
            return;
        }
        this.optionComparator = comparator0;
    }

    public void setSyntaxPrefix(String s) {
        this.defaultSyntaxPrefix = s;
    }

    public void setWidth(int v) {
    }
}

