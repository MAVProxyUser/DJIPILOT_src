package com.dji.industry.reporter;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ReporterInjectManager extends Enum {
    public static final enum ReporterInjectManager INSTANCE;
    private static final ReporterInjectManager[] gPT;
    IReporterInject reporterInject;

    static {
    }

    private ReporterInjectManager(String s, int v) {
    }

    public IReporterInject getReporterInject() {
    }

    public void setReporterInject(IReporterInject iReporterInject0) {
    }

    public static ReporterInjectManager valueOf(String s) {
        return (ReporterInjectManager)Enum.valueOf(ReporterInjectManager.class, s);
    }

    public static ReporterInjectManager[] values() {
    }
}

