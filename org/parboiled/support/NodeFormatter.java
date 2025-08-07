package org.parboiled.support;

import org.parboiled.Node;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Formatter;

public class NodeFormatter implements Formatter {
    private final InputBuffer inputBuffer;

    public NodeFormatter(InputBuffer inputBuffer0) {
    }

    @Override  // org.parboiled.common.Formatter
    public String format(Object object0) {
        return this.format(((Node)object0));
    }

    public String format(Node node0) {
    }
}

