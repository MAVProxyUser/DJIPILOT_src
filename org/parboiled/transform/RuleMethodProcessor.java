package org.parboiled.transform;

interface RuleMethodProcessor {
    boolean appliesTo(ParserClassNode arg1, RuleMethod arg2);

    void process(ParserClassNode arg1, RuleMethod arg2) throws Exception;
}

