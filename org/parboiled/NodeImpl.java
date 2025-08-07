package org.parboiled;

import org.parboiled.common.ImmutableLinkedList;
import org.parboiled.common.StringUtils;
import org.parboiled.matchers.Matcher;
import org.parboiled.trees.ImmutableTreeNode;

class NodeImpl extends ImmutableTreeNode implements Node {
    private final int endIndex;
    private final boolean hasError;
    private final Matcher matcher;
    private final int startIndex;
    private final Object value;

    public NodeImpl(Matcher matcher0, ImmutableLinkedList immutableLinkedList0, int v, int v1, Object object0, boolean z) {
    }

    @Override  // org.parboiled.Node
    public int getEndIndex() {
    }

    @Override  // org.parboiled.Node
    public String getLabel() {
    }

    @Override  // org.parboiled.Node
    public Matcher getMatcher() {
        return this.matcher;
    }

    @Override  // org.parboiled.Node
    public int getStartIndex() {
        return this.startIndex;
    }

    @Override  // org.parboiled.Node
    public Object getValue() {
    }

    @Override  // org.parboiled.Node
    public boolean hasError() {
        return this.hasError;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append('[');
        stringBuilder0.append(this.getLabel());
        if(this.value != null) {
            stringBuilder0.append(", {");
            stringBuilder0.append(this.value);
            stringBuilder0.append('}');
        }
        stringBuilder0.append(']');
        if(this.hasError) {
            stringBuilder0.append('E');
        }
        return StringUtils.escape(stringBuilder0.toString());
    }
}

