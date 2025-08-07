package org.bouncycastle.util.test;

import java.io.PrintStream;

public abstract class SimpleTest implements Test {
    protected boolean areEqual(byte[] arr_b, byte[] arr_b1) {
    }

    protected boolean areEqual(byte[][] arr2_b, byte[][] arr2_b1) {
    }

    protected void fail(String s) {
    }

    protected void fail(String s, Object object0, Object object1) {
    }

    protected void fail(String s, Throwable throwable0) {
        throw new TestFailedException(SimpleTestResult.failed(this, s, throwable0));
    }

    @Override  // org.bouncycastle.util.test.Test
    public abstract String getName();

    protected void isEquals(int v, int v1) {
        if(v == v1) {
            return;
        }
        throw new TestFailedException(SimpleTestResult.failed(this, "no message"));
    }

    protected void isEquals(Object object0, Object object1) {
    }

    protected void isEquals(String s, long v, long v1) {
    }

    protected void isEquals(String s, Object object0, Object object1) {
    }

    protected void isEquals(String s, boolean z, boolean z1) {
    }

    protected void isTrue(String s, boolean z) {
    }

    protected void isTrue(boolean z) {
    }

    @Override  // org.bouncycastle.util.test.Test
    public TestResult perform() {
    }

    public abstract void performTest() throws Exception;

    protected static void runTest(Test test0) {
    }

    protected static void runTest(Test test0, PrintStream printStream0) {
        TestResult testResult0 = test0.perform();
        printStream0.println(testResult0.toString());
        if(testResult0.getException() != null) {
            testResult0.getException().printStackTrace(printStream0);
        }
    }

    private TestResult success() {
    }
}

