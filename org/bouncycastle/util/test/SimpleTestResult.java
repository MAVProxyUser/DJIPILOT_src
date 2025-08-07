package org.bouncycastle.util.test;

import org.bouncycastle.util.Strings;

public class SimpleTestResult implements TestResult {
    private static final String SEPARATOR;
    private Throwable exception;
    private String message;
    private boolean success;

    static {
        SimpleTestResult.SEPARATOR = Strings.lineSeparator();
    }

    public SimpleTestResult(boolean z, String s) {
        this.success = z;
        this.message = s;
    }

    public SimpleTestResult(boolean z, String s, Throwable throwable0) {
    }

    public static TestResult failed(Test test0, String s) {
    }

    public static TestResult failed(Test test0, String s, Object object0, Object object1) {
    }

    public static TestResult failed(Test test0, String s, Throwable throwable0) {
    }

    public static String failedMessage(String s, String s1, String s2, String s3) {
    }

    @Override  // org.bouncycastle.util.test.TestResult
    public Throwable getException() {
    }

    @Override  // org.bouncycastle.util.test.TestResult
    public boolean isSuccessful() {
    }

    public static TestResult successful(Test test0, String s) {
    }

    @Override  // org.bouncycastle.util.test.TestResult
    public String toString() {
    }
}

