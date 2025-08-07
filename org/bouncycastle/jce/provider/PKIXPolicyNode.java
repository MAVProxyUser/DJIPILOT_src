package org.bouncycastle.jce.provider;

import java.security.cert.PolicyNode;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class PKIXPolicyNode implements PolicyNode {
    protected List children;
    protected boolean critical;
    protected int depth;
    protected Set expectedPolicies;
    protected PolicyNode parent;
    protected Set policyQualifiers;
    protected String validPolicy;

    public PKIXPolicyNode(List list0, int v, Set set0, PolicyNode policyNode0, Set set1, String s, boolean z) {
    }

    public void addChild(PKIXPolicyNode pKIXPolicyNode0) {
    }

    @Override
    public Object clone() {
    }

    public PKIXPolicyNode copy() {
    }

    @Override
    public Iterator getChildren() {
        return this.children.iterator();
    }

    @Override
    public int getDepth() {
    }

    @Override
    public Set getExpectedPolicies() {
    }

    @Override
    public PolicyNode getParent() {
    }

    @Override
    public Set getPolicyQualifiers() {
    }

    @Override
    public String getValidPolicy() {
    }

    public boolean hasChildren() {
    }

    @Override
    public boolean isCritical() {
    }

    public void removeChild(PKIXPolicyNode pKIXPolicyNode0) {
    }

    public void setCritical(boolean z) {
    }

    public void setExpectedPolicies(Set set0) {
    }

    public void setParent(PKIXPolicyNode pKIXPolicyNode0) {
    }

    @Override
    public String toString() {
    }

    public String toString(String s) {
    }
}

