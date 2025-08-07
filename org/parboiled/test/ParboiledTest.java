package org.parboiled.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.parboiled.Rule;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Predicate;
import org.parboiled.parserunners.ReportingParseRunner;
import org.parboiled.support.ParseTreeUtils;
import org.parboiled.support.ParsingResult;

public abstract class ParboiledTest {
    public class TestResult {
        public final ParsingResult result;

        public TestResult(ParboiledTest parboiledTest0, ParsingResult parsingResult0) {
        }

        public TestResult hasErrors(String s) {
        }

        public TestResult hasNoErrors() {
        }

        public TestResult hasParseTree(String s) {
            String s1 = ParseTreeUtils.printNodeTree(this.result);
            ParboiledTest.this.assertEquals(s1, s);
            return this;
        }

        public TestResult hasParseTree(Predicate predicate0, Predicate predicate1, String s) {
        }

        public TestResult hasResult(Object[] arr_object) {
        }

        private List toListReversed(Iterable iterable0) {
            List list0 = new ArrayList();
            for(Object object0: iterable0) {
                list0.add(object0);
            }
            Collections.reverse(list0);
            return list0;
        }
    }

    protected abstract void assertEquals(Object arg1, Object arg2);

    protected abstract void fail(String arg1);

    public TestResult test(Rule rule0, String s) {
    }

    public TestResult test(Rule rule0, InputBuffer inputBuffer0) {
        return new TestResult(this, new ReportingParseRunner(rule0).run(inputBuffer0));
    }

    public TestResult testWithRecovery(Rule rule0, String s) {
    }

    public TestResult testWithRecovery(Rule rule0, InputBuffer inputBuffer0) {
    }
}

