package org.dom4j.rule;

import org.dom4j.Node;

public class NullAction implements Action {
    public static final NullAction SINGLETON;

    static {
    }

    @Override  // org.dom4j.rule.Action
    public void run(Node node0) throws Exception {
    }
}

