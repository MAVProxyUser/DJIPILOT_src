package org.dom4j.rule;

import org.dom4j.Node;

public class Rule implements Comparable {
    private Action action;
    private int appearenceCount;
    private int importPrecedence;
    private String mode;
    private Pattern pattern;
    private double priority;

    public Rule() {
    }

    public Rule(Pattern pattern0) {
    }

    public Rule(Pattern pattern0, Action action0) {
    }

    public Rule(Rule rule0, Pattern pattern0) {
    }

    private static int compareInt(int v, int v1) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public int compareTo(Rule rule0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Action getAction() {
    }

    public int getAppearenceCount() {
        return this.appearenceCount;
    }

    public int getImportPrecedence() {
    }

    public final short getMatchType() {
    }

    public final String getMatchesNodeName() {
    }

    public String getMode() {
    }

    public Pattern getPattern() {
    }

    public double getPriority() {
    }

    public Rule[] getUnionRules() {
    }

    @Override
    public int hashCode() {
    }

    public final boolean matches(Node node0) {
    }

    public void setAction(Action action0) {
    }

    public void setAppearenceCount(int v) {
    }

    public void setImportPrecedence(int v) {
        this.importPrecedence = v;
    }

    public void setMode(String s) {
        this.mode = s;
    }

    public void setPattern(Pattern pattern0) {
    }

    public void setPriority(double f) {
    }

    @Override
    public String toString() {
    }
}

