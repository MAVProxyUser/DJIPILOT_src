package org.parboiled.parserunners;

import java.util.Iterator;
import java.util.List;
import org.parboiled.MatchHandler;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.buffers.MutableInputBuffer;
import org.parboiled.common.ImmutableLinkedList;
import org.parboiled.common.ImmutableList;
import org.parboiled.common.Preconditions;
import org.parboiled.errors.InvalidInputError;
import org.parboiled.errors.ParseError;
import org.parboiled.matchers.AbstractMatcher;
import org.parboiled.matchers.ActionMatcher;
import org.parboiled.matchers.EmptyMatcher;
import org.parboiled.matchers.FirstOfMatcher;
import org.parboiled.matchers.Matcher;
import org.parboiled.matchers.OneOrMoreMatcher;
import org.parboiled.matchers.SequenceMatcher;
import org.parboiled.matchers.TestMatcher;
import org.parboiled.matchervisitors.DefaultMatcherVisitor;
import org.parboiled.matchervisitors.GetStarterCharVisitor;
import org.parboiled.matchervisitors.IsSingleCharMatcherVisitor;
import org.parboiled.support.MatcherPath;
import org.parboiled.support.ParsingResult;

public class RecoveringParseRunner extends AbstractParseRunner {
    static class CollectResyncActionsVisitor extends DefaultMatcherVisitor {
        private ImmutableLinkedList path;

        private CollectResyncActionsVisitor() {
        }

        CollectResyncActionsVisitor(org.parboiled.parserunners.RecoveringParseRunner.1 recoveringParseRunner$10) {
        }

        @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
        public Object defaultValue(AbstractMatcher abstractMatcher0) {
        }

        public List defaultValue(AbstractMatcher abstractMatcher0) {
        }

        @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
        public Object visit(ActionMatcher actionMatcher0) {
        }

        @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
        public Object visit(FirstOfMatcher firstOfMatcher0) {
        }

        @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
        public Object visit(OneOrMoreMatcher oneOrMoreMatcher0) {
        }

        @Override  // org.parboiled.matchervisitors.DefaultMatcherVisitor
        public Object visit(SequenceMatcher sequenceMatcher0) {
        }

        public List visit(ActionMatcher actionMatcher0) {
            return ImmutableList.of(actionMatcher0);
        }

        public List visit(FirstOfMatcher firstOfMatcher0) {
        }

        public List visit(OneOrMoreMatcher oneOrMoreMatcher0) {
        }

        public List visit(SequenceMatcher sequenceMatcher0) {
        }
    }

    class Handler implements MatchHandler {
        private int fringeIndex;
        private final IsSingleCharMatcherVisitor isSingleCharMatcherVisitor;
        private MatcherPath lastMatchPath;

        private Handler(RecoveringParseRunner recoveringParseRunner0) {
        }

        Handler(RecoveringParseRunner recoveringParseRunner0, org.parboiled.parserunners.RecoveringParseRunner.1 recoveringParseRunner$10) {
        }

        private int gobbleIllegalCharacters(MatcherContext matcherContext0, List list0) {
        }

        @Override  // org.parboiled.MatchHandler
        public boolean match(MatcherContext matcherContext0) {
            Matcher matcher0 = matcherContext0.getMatcher();
            if(((Boolean)matcher0.accept(this.isSingleCharMatcherVisitor)).booleanValue()) {
                if((this.prepareErrorLocation(matcherContext0)) && (matcher0.match(matcherContext0))) {
                    if(this.fringeIndex < matcherContext0.getCurrentIndex()) {
                        this.fringeIndex = matcherContext0.getCurrentIndex();
                        this.lastMatchPath = matcherContext0.getPath();
                    }
                    return true;
                }
                return false;
            }
            if(matcher0.match(matcherContext0)) {
                return true;
            }
            if((matcher0 instanceof SequenceMatcher)) {
                switch(matcherContext0.getCurrentChar()) {
                    case 65004: 
                    case 65005: 
                    case 0xFDEF: {
                        break;
                    }
                    default: {
                        if(System.currentTimeMillis() - RecoveringParseRunner.access$100(RecoveringParseRunner.this) <= RecoveringParseRunner.access$200(RecoveringParseRunner.this)) {
                            return false;
                        }
                        throw new TimeoutException(RecoveringParseRunner.this.getRootMatcher(), RecoveringParseRunner.access$300(RecoveringParseRunner.this), RecoveringParseRunner.access$400(RecoveringParseRunner.this));
                    }
                }
                return (this.qualifiesForResync(matcherContext0)) && (this.resynchronize(matcherContext0));
            }
            return false;
        }

        private boolean prepareErrorLocation(MatcherContext matcherContext0) {
            switch(matcherContext0.getCurrentChar()) {
                case 65002: {
                    return this.willMatchDelError(matcherContext0);
                }
                case 65003: {
                    return this.willMatchInsError(matcherContext0);
                }
                case 65004: 
                case 65005: 
                case 0xFDEF: {
                    return false;
                }
                default: {
                    return true;
                }
            }
        }

        private boolean qualifiesForResync(MatcherContext matcherContext0) {
        }

        private void rerunAndExecuteErrorActions(MatcherContext matcherContext0) {
            int v = matcherContext0.getCurrentIndex();
            matcherContext0.setCurrentIndex(matcherContext0.getStartIndex());
            Iterator iterator0 = matcherContext0.getMatcher().getChildren().iterator();
            int v1 = 1;
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                Matcher matcher0 = (Matcher)object0;
                if(v1 != 0 && !matcher0.getSubContext(matcherContext0).runMatcher()) {
                    new EmptyMatcher().getSubContext(matcherContext0).runMatcher();
                    matcherContext0.setIntTag(1);
                    v1 = 0;
                }
                if(v1 != 0) {
                    continue;
                }
                matcherContext0.setInErrorRecovery(true);
                List list0 = (List)matcher0.accept(new CollectResyncActionsVisitor(null));
                Preconditions.checkState(list0 != null);
                for(Object object1: list0) {
                    ((ActionMatcher)object1).getSubContext(matcherContext0).runMatcher();
                }
                matcherContext0.setInErrorRecovery(false);
            }
            matcherContext0.setCurrentIndex(v);
        }

        private boolean resynchronize(MatcherContext matcherContext0) {
        }

        private boolean runTestMatch(MatcherContext matcherContext0) {
            MatcherContext matcherContext1 = new TestMatcher(matcherContext0.getMatcher()).getSubContext(matcherContext0);
            return (this.prepareErrorLocation(matcherContext1)) && (matcherContext1.runMatcher());
        }

        private boolean willMatchDelError(MatcherContext matcherContext0) {
        }

        private boolean willMatchInsError(MatcherContext matcherContext0) {
        }
    }

    public static class TimeoutException extends RuntimeException {
        public final InputBuffer inputBuffer;
        public final ParsingResult lastParsingResult;
        public final Rule rule;

        public TimeoutException(Rule rule0, InputBuffer inputBuffer0, ParsingResult parsingResult0) {
        }
    }

    private MutableInputBuffer buffer;
    private InvalidInputError currentError;
    private int errorIndex;
    private ParsingResult lastParsingResult;
    private Matcher rootMatcherWithoutPTB;
    private long startTimeStamp;
    private final long timeout;

    public RecoveringParseRunner(Rule rule0) {
    }

    public RecoveringParseRunner(Rule rule0, long v) {
    }

    static long access$100(RecoveringParseRunner recoveringParseRunner0) {
    }

    static long access$200(RecoveringParseRunner recoveringParseRunner0) {
        return recoveringParseRunner0.timeout;
    }

    static MutableInputBuffer access$300(RecoveringParseRunner recoveringParseRunner0) {
    }

    static ParsingResult access$400(RecoveringParseRunner recoveringParseRunner0) {
    }

    static InvalidInputError access$500(RecoveringParseRunner recoveringParseRunner0) {
    }

    private Character findBestSingleCharInsertion(int v) {
        GetStarterCharVisitor getStarterCharVisitor0 = new GetStarterCharVisitor();
        Character character0 = Character.valueOf('\u0000');
        Iterator iterator0 = this.currentError.getFailedMatchers().iterator();
        int v1 = -1;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Character character1 = (Character)((MatcherPath)object0).element.matcher.accept(getStarterCharVisitor0);
            Preconditions.checkState(character1 != null);
            if(character1.charValue() == 0xFFFF) {
                continue;
            }
            this.buffer.insertChar(v, character1.charValue());
            this.buffer.insertChar(v, '﷫');
            if(this.performLocatingRun(this.buffer)) {
                this.currentError.shiftIndexDeltaBy(2);
                return null;
            }
            this.buffer.undoCharInsertion(v);
            this.buffer.undoCharInsertion(v);
            this.errorIndex = Math.max(this.errorIndex - 2, 0);
            int v2 = this.errorIndex;
            if(v1 >= v2) {
                continue;
            }
            character0 = character1;
            v1 = v2;
        }
        this.errorIndex = v1;
        return character0;
    }

    private Character findBestSingleCharReplacement(int v) {
        this.buffer.insertChar(v, '﷪');
        Character character0 = this.findBestSingleCharInsertion(v + 2);
        if(character0 == null) {
            this.currentError.shiftIndexDeltaBy(-1);
            return null;
        }
        this.buffer.undoCharInsertion(v);
        this.errorIndex = Math.max(this.errorIndex - 3, 0);
        return character0;
    }

    private boolean fixError(int v) {
        if(this.tryFixBySingleCharDeletion(v)) {
            return true;
        }
        int v1 = this.errorIndex;
        Character character0 = this.findBestSingleCharInsertion(v);
        if(character0 == null) {
            return true;
        }
        int v2 = this.errorIndex;
        Character character1 = this.findBestSingleCharReplacement(v);
        if(character1 == null) {
            return true;
        }
        int v3 = this.errorIndex;
        int v4 = Math.max(Math.max(v1, v2), v3);
        if(v4 > v) {
            if(v4 == v1) {
                this.buffer.insertChar(v, '﷪');
                this.errorIndex = v1 + 1;
                this.currentError.shiftIndexDeltaBy(1);
                return this.errorIndex == -1;
            }
            if(v4 == v2) {
                this.buffer.insertChar(v, character0.charValue());
                this.buffer.insertChar(v, '﷫');
                this.errorIndex = v2 + 2;
                this.currentError.shiftIndexDeltaBy(2);
                return this.errorIndex == -1;
            }
            this.buffer.insertChar(v + 1, character1.charValue());
            this.buffer.insertChar(v + 1, '﷫');
            this.buffer.insertChar(v, '﷪');
            this.errorIndex = v3 + 5;
            this.currentError.shiftIndexDeltaBy(1);
            return this.errorIndex == -1;
        }
        if(this.buffer.charAt(v) == 0xFFFF) {
            this.buffer.insertChar(v, '﷯');
            this.currentError.shiftIndexDeltaBy(1);
            return true;
        }
        this.buffer.insertChar(v, '﷬');
        this.currentError.shiftIndexDeltaBy(1);
        this.performLocatingRun(this.buffer);
        return this.errorIndex == -1;
    }

    private MatchHandler getInnerHandler() {
    }

    private void performFinalRun() {
    }

    private boolean performLocatingRun(InputBuffer inputBuffer0) {
        this.resetValueStack();
        this.lastParsingResult = new ErrorLocatingParseRunner(this.rootMatcherWithoutPTB, this.getInnerHandler()).withParseErrors(this.getParseErrors()).withValueStack(this.getValueStack()).run(inputBuffer0);
        this.errorIndex = this.lastParsingResult.matched ? -1 : ((ParseError)this.getParseErrors().remove(this.getParseErrors().size() - 1)).getStartIndex();
        return this.lastParsingResult.matched;
    }

    private void performReportingRun() {
        this.resetValueStack();
        Preconditions.checkState(((boolean)(new ErrorReportingParseRunner(this.rootMatcherWithoutPTB, this.errorIndex, this.getInnerHandler()).withParseErrors(this.getParseErrors()).withValueStack(this.getValueStack()).run(this.buffer).matched ^ 1)));
        this.currentError = (InvalidInputError)this.getParseErrors().get(this.getParseErrors().size() - 1);
    }

    public static ParsingResult run(Rule rule0, String s) {
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParsingResult run(InputBuffer inputBuffer0) {
    }

    private boolean tryFixBySingleCharDeletion(int v) {
    }

    class org.parboiled.parserunners.RecoveringParseRunner.1 {
    }

}

