package org.parboiled.parserunners;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.parboiled.MatchHandler;
import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.common.Preconditions;
import org.parboiled.common.Predicate;
import org.parboiled.common.StringUtils;
import org.parboiled.common.Utils;
import org.parboiled.matchers.Matcher;
import org.parboiled.matchervisitors.DoWithMatcherVisitor.Action;
import org.parboiled.support.ParsingResult;

public class ProfilingParseRunner extends AbstractParseRunner implements MatchHandler {
    public static class Report {
        public static final Predicate allRules;
        private static final DecimalFormat fmt;
        public final double matchShare;
        public static final Predicate namedRules;
        public final double reinvocationShare;
        public final int reinvocations;
        public final int rematches;
        public final int remismatches;
        public final List ruleReports;
        public final int totalInvocations;
        public final int totalMatches;
        public final int totalMismatches;
        public final long totalNanoTime;
        public final int totalRuns;

        static {
        }

        public Report(int v, int v1, int v2, int v3, int v4, long v5, List list0) {
        }

        static int access$1500(Report profilingParseRunner$Report0, int v, int v1) {
            return profilingParseRunner$Report0.intCompare(v, v1);
        }

        static int access$1700(Report profilingParseRunner$Report0, double f, double f1) {
        }

        private int doubleCompare(double f, double f1) {
            if((f < f1)) {
                return 1;
            }
            return f > f1 ? -1 : 0;
        }

        private int intCompare(int v, int v1) {
        }

        private int longCompare(long v, long v1) {
        }

        public String print() {
        }

        public String printBasics() {
        }

        public String printTopRules(int v, Predicate predicate0) {
            Preconditions.checkArgNotNull(predicate0, "filter");
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("Rule                           | Net-Time  |   Invocations   |     Matches     |   Mismatches    |   Time/Invoc.   | Match % |    Re-Invocs    |   Re-Matches    |   Re-Mismatch   |     Re-Invoc %    \n");
            stringBuilder0.append("-------------------------------|-----------|-----------------|-----------------|-----------------|-----------------|---------|-----------------|-----------------|-----------------|-------------------\n");
            int v1 = v;
            for(int v2 = 0; v2 < Math.min(this.ruleReports.size(), v1); ++v2) {
                RuleReport profilingParseRunner$RuleReport0 = (RuleReport)this.ruleReports.get(v2);
                if(predicate0.apply(profilingParseRunner$RuleReport0)) {
                    stringBuilder0.append(String.format("%-30s | %6.0f ms | %6s / %6s | %6s / %6s | %6s / %6s | %,12.0f ns | %6.2f%% | %6s / %6s | %6s / %6s | %6s / %6s | %6.2f%% / %6.2f%%\n", StringUtils.left((profilingParseRunner$RuleReport0.getMatcher().toString() + ": " + profilingParseRunner$RuleReport0.getMatcher().getClass().getSimpleName().replace("Matcher", "")), 30), ((double)(((double)profilingParseRunner$RuleReport0.getNanoTime()) / 1000000.0)), Utils.humanize(profilingParseRunner$RuleReport0.getInvocations()), Utils.humanize(profilingParseRunner$RuleReport0.getInvocationSubs()), Utils.humanize(profilingParseRunner$RuleReport0.getMatches()), Utils.humanize(profilingParseRunner$RuleReport0.getMatchSubs()), Utils.humanize(profilingParseRunner$RuleReport0.getMismatches()), Utils.humanize(profilingParseRunner$RuleReport0.getMismatchSubs()), ((double)(((double)profilingParseRunner$RuleReport0.getNanoTime()) / ((double)profilingParseRunner$RuleReport0.getInvocations()))), ((double)(profilingParseRunner$RuleReport0.getMatchShare() * 100.0)), Utils.humanize(profilingParseRunner$RuleReport0.getReinvocations()), Utils.humanize(profilingParseRunner$RuleReport0.getReinvocationSubs()), Utils.humanize(profilingParseRunner$RuleReport0.getRematches()), Utils.humanize(profilingParseRunner$RuleReport0.getRematchSubs()), Utils.humanize(profilingParseRunner$RuleReport0.getRemismatches()), Utils.humanize(profilingParseRunner$RuleReport0.getRemismatchSubs()), ((double)(profilingParseRunner$RuleReport0.getReinvocationShare() * 100.0)), ((double)(profilingParseRunner$RuleReport0.getReinvocationShare2() * 100.0))));
                }
                else {
                    ++v1;
                }
            }
            return stringBuilder0.toString();
        }

        public Report sortByInvocations() {

            class org.parboiled.parserunners.ProfilingParseRunner.Report.3 implements Comparator {
                org.parboiled.parserunners.ProfilingParseRunner.Report.3() {
                    Report.this = profilingParseRunner$Report0;
                    super();
                }

                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            }

        }

        public Report sortByMatches() {

            class org.parboiled.parserunners.ProfilingParseRunner.Report.7 implements Comparator {
                org.parboiled.parserunners.ProfilingParseRunner.Report.7(Report profilingParseRunner$Report0) {
                }

                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            }

        }

        public Report sortByMismatches() {

            class org.parboiled.parserunners.ProfilingParseRunner.Report.8 implements Comparator {
                org.parboiled.parserunners.ProfilingParseRunner.Report.8(Report profilingParseRunner$Report0) {
                }

                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            }

        }

        public Report sortByReinvocations() {
            org.parboiled.parserunners.ProfilingParseRunner.Report.9 profilingParseRunner$Report$90 = new Comparator() {
                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            };
            Collections.sort(this.ruleReports, profilingParseRunner$Report$90);
            return this;
        }

        public Report sortByRematches() {

            class org.parboiled.parserunners.ProfilingParseRunner.Report.11 implements Comparator {
                org.parboiled.parserunners.ProfilingParseRunner.Report.11(Report profilingParseRunner$Report0) {
                }

                @Override
                public int compare(Object object0, Object object1) {
                    return this.compare(((RuleReport)object0), ((RuleReport)object1));
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            }

        }

        public Report sortByRemismatches() {
            org.parboiled.parserunners.ProfilingParseRunner.Report.12 profilingParseRunner$Report$120 = new Comparator() {
                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            };
            Collections.sort(this.ruleReports, profilingParseRunner$Report$120);
            return this;
        }

        public Report sortByResubinvocations() {

            class org.parboiled.parserunners.ProfilingParseRunner.Report.10 implements Comparator {
                org.parboiled.parserunners.ProfilingParseRunner.Report.10() {
                    Report.this = profilingParseRunner$Report0;
                    super();
                }

                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            }

        }

        public Report sortByResubmismatches() {
            org.parboiled.parserunners.ProfilingParseRunner.Report.13 profilingParseRunner$Report$130 = new Comparator() {
                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            };
            Collections.sort(this.ruleReports, profilingParseRunner$Report$130);
            return this;
        }

        public Report sortBySubInvocations() {
            org.parboiled.parserunners.ProfilingParseRunner.Report.4 profilingParseRunner$Report$40 = new Comparator() {
                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            };
            Collections.sort(this.ruleReports, profilingParseRunner$Report$40);
            return this;
        }

        public Report sortByTime() {

            class org.parboiled.parserunners.ProfilingParseRunner.Report.5 implements Comparator {
                org.parboiled.parserunners.ProfilingParseRunner.Report.5(Report profilingParseRunner$Report0) {
                }

                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                    long v = profilingParseRunner$RuleReport0.getNanoTime();
                    long v1 = profilingParseRunner$RuleReport1.getNanoTime();
                    return Report.this.longCompare(v, v1);
                }
            }

        }

        public Report sortByTimePerInvocation() {

            class org.parboiled.parserunners.ProfilingParseRunner.Report.6 implements Comparator {
                org.parboiled.parserunners.ProfilingParseRunner.Report.6(Report profilingParseRunner$Report0) {
                }

                @Override
                public int compare(Object object0, Object object1) {
                }

                public int compare(RuleReport profilingParseRunner$RuleReport0, RuleReport profilingParseRunner$RuleReport1) {
                }
            }

        }

        final class org.parboiled.parserunners.ProfilingParseRunner.Report.1 implements Predicate {
            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
                return this.apply(((RuleReport)object0));
            }

            public boolean apply(RuleReport profilingParseRunner$RuleReport0) {
            }
        }


        final class org.parboiled.parserunners.ProfilingParseRunner.Report.2 implements Predicate {
            org.parboiled.parserunners.ProfilingParseRunner.Report.2() {
                super();
            }

            @Override  // org.parboiled.common.Predicate
            public boolean apply(Object object0) {
            }

            public boolean apply(RuleReport profilingParseRunner$RuleReport0) {
            }
        }

    }

    public static class RuleReport {
        private int matchSubs;
        private final Matcher matcher;
        private int matches;
        private int mismatchSubs;
        private int mismatches;
        private long nanoTime;
        private int rematchSubs;
        private int rematches;
        private int remismatchSubs;
        private int remismatches;

        public RuleReport(Matcher matcher0) {
        }

        public int getInvocationSubs() {
        }

        public int getInvocations() {
        }

        public double getMatchShare() {
        }

        public double getMatchShare2() {
        }

        public int getMatchSubs() {
        }

        public Matcher getMatcher() {
            return this.matcher;
        }

        public int getMatches() {
        }

        public int getMismatchSubs() {
        }

        public int getMismatches() {
            return this.mismatches;
        }

        public long getNanoTime() {
        }

        public double getReinvocationShare() {
        }

        public double getReinvocationShare2() {
        }

        public int getReinvocationSubs() {
        }

        public int getReinvocations() {
        }

        public int getRematchSubs() {
        }

        public int getRematches() {
        }

        public int getRemismatchSubs() {
        }

        public int getRemismatches() {
            return this.remismatches;
        }

        public void update(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, long v8) {
            this.matches += v;
            this.matchSubs += v1;
            this.mismatches += v2;
            this.mismatchSubs += v3;
            this.rematches += v4;
            this.rematchSubs += v5;
            this.remismatches += v6;
            this.remismatchSubs += v7;
            this.nanoTime += v8;
        }
    }

    static class RuleStats {
        private int matchSubs;
        private int matches;
        private int mismatchSubs;
        private int mismatches;
        private long nanoTime;
        private final Map positionMatches;
        private int rematchSubs;
        private int remismatchSubs;

        private RuleStats() {
        }

        RuleStats(org.parboiled.parserunners.ProfilingParseRunner.1 profilingParseRunner$10) {
        }

        static Map access$000(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$1000(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$1002(RuleStats profilingParseRunner$RuleStats0, int v) {
        }

        static int access$1100(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$1102(RuleStats profilingParseRunner$RuleStats0, int v) {
        }

        static long access$1200(RuleStats profilingParseRunner$RuleStats0) {
        }

        static long access$1202(RuleStats profilingParseRunner$RuleStats0, long v) {
            profilingParseRunner$RuleStats0.nanoTime = v;
            return v;
        }

        static void access$1400(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$200(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$208(RuleStats profilingParseRunner$RuleStats0) {
            int v = profilingParseRunner$RuleStats0.matches;
            profilingParseRunner$RuleStats0.matches = v + 1;
            return v;
        }

        static int access$400(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$408(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$800(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$802(RuleStats profilingParseRunner$RuleStats0, int v) {
        }

        static int access$900(RuleStats profilingParseRunner$RuleStats0) {
        }

        static int access$902(RuleStats profilingParseRunner$RuleStats0, int v) {
        }

        private void clear() {
        }
    }

    private final Map ruleReports;
    private int runMatches;
    private long timeCorrection;
    private int totalMatches;
    private int totalMismatches;
    private long totalNanoTime;
    private int totalRematches;
    private int totalRemismatches;
    private int totalRuns;
    private final Action updateStatsAction;

    public ProfilingParseRunner(Rule rule0) {
    }

    static int access$100(ProfilingParseRunner profilingParseRunner0) {
        return profilingParseRunner0.totalMatches;
    }

    static int access$102(ProfilingParseRunner profilingParseRunner0, int v) {
    }

    static int access$300(ProfilingParseRunner profilingParseRunner0) {
    }

    static int access$302(ProfilingParseRunner profilingParseRunner0, int v) {
        profilingParseRunner0.totalMismatches = v;
        return v;
    }

    static int access$500(ProfilingParseRunner profilingParseRunner0) {
    }

    static int access$502(ProfilingParseRunner profilingParseRunner0, int v) {
    }

    static int access$600(ProfilingParseRunner profilingParseRunner0) {
    }

    static int access$602(ProfilingParseRunner profilingParseRunner0, int v) {
    }

    static Map access$700(ProfilingParseRunner profilingParseRunner0) {
    }

    public Report getReport() {
        return new Report(this.totalRuns, this.totalMatches, this.totalMismatches, this.totalRematches, this.totalRemismatches, this.totalNanoTime, new ArrayList(this.ruleReports.values()));
    }

    @Override  // org.parboiled.MatchHandler
    public boolean match(MatcherContext matcherContext0) {
    }

    @Override  // org.parboiled.parserunners.ParseRunner
    public ParsingResult run(InputBuffer inputBuffer0) {

        class org.parboiled.parserunners.ProfilingParseRunner.2 implements Action {
            org.parboiled.parserunners.ProfilingParseRunner.2(ProfilingParseRunner profilingParseRunner0) {
            }

            @Override  // org.parboiled.matchervisitors.DoWithMatcherVisitor$Action
            public void process(Matcher matcher0) {
            }
        }

    }

    class org.parboiled.parserunners.ProfilingParseRunner.1 implements Action {
        org.parboiled.parserunners.ProfilingParseRunner.1() {
            ProfilingParseRunner.this = profilingParseRunner0;
            super();
        }

        @Override  // org.parboiled.matchervisitors.DoWithMatcherVisitor$Action
        public void process(Matcher matcher0) {
        }
    }

}

