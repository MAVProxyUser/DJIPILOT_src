package org.parboiled.matchervisitors;

import org.parboiled.matchers.ActionMatcher;
import org.parboiled.matchers.AnyMatcher;
import org.parboiled.matchers.AnyOfMatcher;
import org.parboiled.matchers.CharIgnoreCaseMatcher;
import org.parboiled.matchers.CharMatcher;
import org.parboiled.matchers.CharRangeMatcher;
import org.parboiled.matchers.CustomMatcher;
import org.parboiled.matchers.EmptyMatcher;
import org.parboiled.matchers.FirstOfMatcher;
import org.parboiled.matchers.NothingMatcher;
import org.parboiled.matchers.OneOrMoreMatcher;
import org.parboiled.matchers.OptionalMatcher;
import org.parboiled.matchers.SequenceMatcher;
import org.parboiled.matchers.TestMatcher;
import org.parboiled.matchers.TestNotMatcher;
import org.parboiled.matchers.ZeroOrMoreMatcher;

public interface MatcherVisitor {
    Object visit(ActionMatcher arg1);

    Object visit(AnyMatcher arg1);

    Object visit(AnyOfMatcher arg1);

    Object visit(CharIgnoreCaseMatcher arg1);

    Object visit(CharMatcher arg1);

    Object visit(CharRangeMatcher arg1);

    Object visit(CustomMatcher arg1);

    Object visit(EmptyMatcher arg1);

    Object visit(FirstOfMatcher arg1);

    Object visit(NothingMatcher arg1);

    Object visit(OneOrMoreMatcher arg1);

    Object visit(OptionalMatcher arg1);

    Object visit(SequenceMatcher arg1);

    Object visit(TestMatcher arg1);

    Object visit(TestNotMatcher arg1);

    Object visit(ZeroOrMoreMatcher arg1);
}

