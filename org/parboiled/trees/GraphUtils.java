package org.parboiled.trees;

import java.util.Collection;
import org.parboiled.common.Formatter;
import org.parboiled.common.Preconditions;
import org.parboiled.common.Predicate;

public final class GraphUtils {
    public static Collection collectAllNodes(GraphNode graphNode0, Collection collection0) {
        Preconditions.checkArgNotNull(collection0, "collection");
        if(graphNode0 != null && !collection0.contains(graphNode0)) {
            collection0.add(graphNode0);
            for(Object object0: graphNode0.getChildren()) {
                GraphUtils.collectAllNodes(((GraphNode)object0), collection0);
            }
        }
        return collection0;
    }

    public static int countAllDistinct(GraphNode graphNode0) {
    }

    public static GraphNode getFirstChild(GraphNode graphNode0) {
    }

    public static GraphNode getLastChild(GraphNode graphNode0) {
        return GraphUtils.hasChildren(graphNode0) ? ((GraphNode)graphNode0.getChildren().get(graphNode0.getChildren().size() - 1)) : null;
    }

    public static boolean hasChildren(GraphNode graphNode0) {
    }

    public static String printTree(GraphNode graphNode0, Formatter formatter0) {
    }

    public static String printTree(GraphNode graphNode0, Formatter formatter0, Predicate predicate0, Predicate predicate1) {
    }

    private static StringBuilder printTree(GraphNode graphNode0, Formatter formatter0, String s, StringBuilder stringBuilder0, Predicate predicate0, Predicate predicate1) {
    }
}

