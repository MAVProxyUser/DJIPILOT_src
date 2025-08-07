package org.parboiled.support;

import java.util.Collection;
import java.util.List;
import org.parboiled.Node;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Preconditions;
import org.parboiled.common.Predicate;
import org.parboiled.common.Predicates;
import org.parboiled.common.StringUtils;
import org.parboiled.trees.GraphUtils;

public final class ParseTreeUtils {
    public static Collection collectNodes(List list0, Predicate predicate0, Collection collection0) {
    }

    public static Collection collectNodes(Node node0, Predicate predicate0, Collection collection0) {
    }

    public static Collection collectNodesByPath(List list0, String s, Collection collection0) {
    }

    public static Collection collectNodesByPath(Node node0, String s, Collection collection0) {
    }

    public static Node findLastNode(List list0, Predicate predicate0) {
        Preconditions.checkArgNotNull(predicate0, "predicate");
        if(list0 != null && !list0.isEmpty()) {
            for(int v = list0.size() - 1; v >= 0; --v) {
                Node node0 = ParseTreeUtils.findLastNode(((Node)list0.get(v)), predicate0);
                if(node0 != null) {
                    return node0;
                }
            }
        }
        return null;
    }

    public static Node findLastNode(Node node0, Predicate predicate0) {
        Preconditions.checkArgNotNull(predicate0, "predicate");
        if(node0 != null) {
            if(predicate0.apply(node0)) {
                return node0;
            }
            if(GraphUtils.hasChildren(node0)) {
                Node node1 = ParseTreeUtils.findLastNode(node0.getChildren(), predicate0);
                return node1 == null ? null : node1;
            }
        }
        return null;
    }

    public static Node findNode(List list0, Predicate predicate0) {
        Preconditions.checkArgNotNull(predicate0, "predicate");
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                Node node0 = ParseTreeUtils.findNode(((Node)object0), predicate0);
                if(node0 == null) {
                    continue;
                }
                return node0;
            }
        }
        return null;
    }

    public static Node findNode(Node node0, Predicate predicate0) {
        Preconditions.checkArgNotNull(predicate0, "predicate");
        if(node0 != null) {
            if(predicate0.apply(node0)) {
                return node0;
            }
            if(GraphUtils.hasChildren(node0)) {
                Node node1 = ParseTreeUtils.findNode(node0.getChildren(), predicate0);
                return node1 == null ? null : node1;
            }
        }
        return null;
    }

    public static Node findNodeByLabel(List list0, String s) {
    }

    public static Node findNodeByLabel(Node node0, String s) {
    }

    public static Node findNodeByPath(List list0, String s) {
        int v2;
        Preconditions.checkArgNotNull(s, "path");
        if(list0 != null && !list0.isEmpty()) {
            int v = s.indexOf(0x2F);
            int v1 = 0;
            String s1 = v == -1 ? s : s.substring(0, v);
            if(s1.startsWith("last:")) {
                s1 = s1.substring(5);
                v1 = list0.size() - 1;
                v2 = -1;
            }
            else {
                v2 = 1;
            }
            while(v1 >= 0 && v1 < list0.size()) {
                Node node0 = (Node)list0.get(v1);
                if(StringUtils.startsWith(node0.getLabel(), s1)) {
                    return v == -1 ? node0 : ParseTreeUtils.findNodeByPath(node0, s.substring(v + 1));
                }
                v1 += v2;
            }
        }
        return null;
    }

    public static Node findNodeByPath(Node node0, String s) {
    }

    public static String getNodeText(Node node0, InputBuffer inputBuffer0) {
    }

    public static String printNodeTree(ParsingResult parsingResult0) {
        Preconditions.checkArgNotNull(parsingResult0, "parsingResult");
        return ParseTreeUtils.printNodeTree(parsingResult0, Predicates.alwaysTrue(), Predicates.alwaysTrue());
    }

    public static String printNodeTree(ParsingResult parsingResult0, Predicate predicate0, Predicate predicate1) {
        Preconditions.checkArgNotNull(parsingResult0, "parsingResult");
        Preconditions.checkArgNotNull(predicate0, "nodeFilter");
        Preconditions.checkArgNotNull(predicate1, "subTreeFilter");
        NodeFormatter nodeFormatter0 = new NodeFormatter(parsingResult0.inputBuffer);
        return GraphUtils.printTree(parsingResult0.parseTreeRoot, nodeFormatter0, predicate0, predicate1);
    }
}

