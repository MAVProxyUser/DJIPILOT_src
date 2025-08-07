package org.parboiled;

import java.util.List;
import java.util.Set;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.ImmutableLinkedList;
import org.parboiled.matchers.Matcher;
import org.parboiled.matchers.TestMatcher;
import org.parboiled.matchers.TestNotMatcher;
import org.parboiled.support.IndexRange;
import org.parboiled.support.MatcherPath.Element;
import org.parboiled.support.MatcherPath;
import org.parboiled.support.MatcherPosition;
import org.parboiled.support.Position;
import org.parboiled.support.ValueStack;

public class MatcherContext implements Context {
    private char currentChar;
    private int currentIndex;
    private final boolean fastStringMatching;
    private boolean hasError;
    private boolean inErrorRecovery;
    private final InputBuffer inputBuffer;
    private int intTag;
    private final int level;
    private final MatchHandler matchHandler;
    private Matcher matcher;
    private final Set memoizedMismatches;
    private Node node;
    private boolean nodeSuppressed;
    private final MatcherContext parent;
    private final List parseErrors;
    private MatcherPath path;
    private int startIndex;
    private MatcherContext subContext;
    private ImmutableLinkedList subNodes;
    private final ValueStack valueStack;

    private MatcherContext(InputBuffer inputBuffer0, ValueStack valueStack0, List list0, MatchHandler matchHandler0, MatcherContext matcherContext0, int v, boolean z, Set set0) {
    }

    public MatcherContext(InputBuffer inputBuffer0, ValueStack valueStack0, List list0, MatchHandler matchHandler0, Matcher matcher0, boolean z) {
    }

    public void advanceIndex(int v) {
        this.currentIndex += v;
        this.currentChar = this.inputBuffer.charAt(this.currentIndex);
    }

    private void checkActionContext() {
    }

    public void createNode() {
    }

    @Override  // org.parboiled.Context
    public boolean fastStringMatching() {
        return this.fastStringMatching;
    }

    public final MatcherContext getBasicSubContext() {
    }

    @Override  // org.parboiled.Context
    public char getCurrentChar() {
    }

    @Override  // org.parboiled.Context
    public int getCurrentIndex() {
        return this.currentIndex;
    }

    @Override  // org.parboiled.Context
    public char getFirstMatchChar() {
    }

    @Override  // org.parboiled.Context
    public InputBuffer getInputBuffer() {
        return this.inputBuffer;
    }

    public int getIntTag() {
    }

    @Override  // org.parboiled.Context
    public int getLevel() {
        return this.level;
    }

    @Override  // org.parboiled.Context
    public String getMatch() {
    }

    @Override  // org.parboiled.Context
    public int getMatchEndIndex() {
    }

    @Override  // org.parboiled.Context
    public int getMatchLength() {
    }

    @Override  // org.parboiled.Context
    public IndexRange getMatchRange() {
    }

    @Override  // org.parboiled.Context
    public int getMatchStartIndex() {
    }

    @Override  // org.parboiled.Context
    public Matcher getMatcher() {
        return this.matcher;
    }

    public Node getNode() {
        return this.node;
    }

    @Override  // org.parboiled.Context
    public Context getParent() {
    }

    public MatcherContext getParent() {
    }

    @Override  // org.parboiled.Context
    public List getParseErrors() {
        return this.parseErrors;
    }

    @Override  // org.parboiled.Context
    public MatcherPath getPath() {
        if(this.path == null) {
            this.path = new MatcherPath(new Element(this.matcher, this.startIndex, this.level), (this.parent == null ? null : this.parent.getPath()));
        }
        return this.path;
    }

    @Override  // org.parboiled.Context
    public Position getPosition() {
        return this.inputBuffer.getPosition(this.currentIndex);
    }

    @Override  // org.parboiled.Context
    public int getStartIndex() {
        return this.startIndex;
    }

    public final MatcherContext getSubContext(Matcher matcher0) {
        MatcherContext matcherContext0 = this.getBasicSubContext();
        matcherContext0.matcher = matcher0;
        int v = this.currentIndex;
        matcherContext0.currentIndex = v;
        matcherContext0.startIndex = v;
        matcherContext0.currentChar = this.currentChar;
        matcherContext0.node = null;
        matcherContext0.subNodes = ImmutableLinkedList.nil();
        matcherContext0.nodeSuppressed = (this.nodeSuppressed) || (this.matcher.areSubnodesSuppressed()) || (matcher0.isNodeSuppressed());
        matcherContext0.hasError = false;
        return matcherContext0;
    }

    private static ImmutableLinkedList getSubNodes(ImmutableLinkedList immutableLinkedList0, ImmutableLinkedList immutableLinkedList1) {
    }

    @Override  // org.parboiled.Context
    public List getSubNodes() {
        return this.getSubNodes();
    }

    public ImmutableLinkedList getSubNodes() {
    }

    @Override  // org.parboiled.Context
    public ValueStack getValueStack() {
    }

    @Override  // org.parboiled.Context
    public boolean hasError() {
    }

    public Boolean hasMismatched() {
        MatcherPosition matcherPosition0 = MatcherPosition.at(this.matcher, Integer.valueOf(this.currentIndex));
        return Boolean.valueOf(this.memoizedMismatches.contains(matcherPosition0));
    }

    @Override  // org.parboiled.Context
    public boolean inErrorRecovery() {
        return this.inErrorRecovery;
    }

    @Override  // org.parboiled.Context
    public boolean inPredicate() {
        return ((this.matcher instanceof TestMatcher)) || ((this.matcher instanceof TestNotMatcher)) || this.parent != null && (this.parent.inPredicate());
    }

    @Override  // org.parboiled.Context
    public boolean isNodeSuppressed() {
    }

    public void markError() {
    }

    public void memoizeMismatch() {
    }

    public boolean runMatcher() {
    }

    public void setCurrentIndex(int v) {
    }

    public void setInErrorRecovery(boolean z) {
    }

    public void setIntTag(int v) {
        this.intTag = v;
    }

    public void setMatcher(Matcher matcher0) {
    }

    public void setStartIndex(int v) {
    }

    @Override
    public String toString() {
    }
}

