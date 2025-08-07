package org.parboiled;

public interface Rule {
    Rule label(String arg1);

    Rule memoMismatches();

    Rule skipNode();

    Rule suppressNode();

    Rule suppressSubnodes();
}

