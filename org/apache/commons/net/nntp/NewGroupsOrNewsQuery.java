package org.apache.commons.net.nntp;

import java.util.Calendar;

public final class NewGroupsOrNewsQuery {
    private final String __date;
    private StringBuffer __distributions;
    private final boolean __isGMT;
    private StringBuffer __newsgroups;
    private final String __time;

    public NewGroupsOrNewsQuery(Calendar calendar0, boolean z) {
    }

    public void addDistribution(String s) {
    }

    public void addNewsgroup(String s) {
        StringBuffer stringBuffer0 = this.__newsgroups;
        if(stringBuffer0 == null) {
            this.__newsgroups = new StringBuffer();
        }
        else {
            stringBuffer0.append(',');
        }
        this.__newsgroups.append(s);
    }

    public String getDate() {
    }

    public String getDistributions() {
        return this.__distributions == null ? null : this.__distributions.toString();
    }

    public String getNewsgroups() {
    }

    public String getTime() {
    }

    public boolean isGMT() {
    }

    public void omitNewsgroup(String s) {
    }
}

