package org.bouncycastle.util.test;

public class TestFailedException extends RuntimeException {
    private TestResult _result;

    public TestFailedException(TestResult testResult0) {
    }

    public TestResult getResult() {
    }
}

