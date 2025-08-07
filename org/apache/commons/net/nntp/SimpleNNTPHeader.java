package org.apache.commons.net.nntp;

public class SimpleNNTPHeader {
    private final String __from;
    private final StringBuilder __headerFields;
    private int __newsgroupCount;
    private final StringBuilder __newsgroups;
    private final String __subject;

    public SimpleNNTPHeader(String s, String s1) {
        this.__from = s;
        this.__subject = s1;
        this.__newsgroups = new StringBuilder();
        this.__headerFields = new StringBuilder();
        this.__newsgroupCount = 0;
    }

    public void addHeaderField(String s, String s1) {
    }

    public void addNewsgroup(String s) {
    }

    public String getFromAddress() {
    }

    public String getNewsgroups() {
    }

    public String getSubject() {
    }

    @Override
    public String toString() {
    }
}

