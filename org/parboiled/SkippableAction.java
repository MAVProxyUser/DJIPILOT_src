package org.parboiled;

public interface SkippableAction extends Action {
    boolean skipInPredicates();
}

