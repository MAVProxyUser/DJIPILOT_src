package com.dji.industry.pilot.diagnostic.hms.helper;

import com.dji.industry.pilot.diagnostic.hms.model.ExceptionRecord;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ExceptionRecordsObserver {
    public interface Filter {
        boolean filter(ExceptionRecord arg1);
    }

    public static class NoContentException extends Exception {
        public NoContentException(String s) {
        }
    }

    public static final int PAGE_SIZE;
    private final BehaviorSubject dcv;
    private final Filter ddG;

    public ExceptionRecordsObserver(BehaviorSubject behaviorSubject0, Filter exceptionRecordsObserver$Filter0) {
    }

    private List OO00(List list0) throws Exception {
    }

    private static ObservableSource OO000(List list0) throws Exception {
    }

    private static boolean OO0000(List list0) throws Exception {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BehaviorSubject behaviorSubject0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0) {
    }

    public static List lambda$7LCLSHJqYlZF3gr4tJqhmCfA8cg(ExceptionRecordsObserver exceptionRecordsObserver0, List list0) {
    }

    public static List lambda$bDDC_G2icLBD7gxqJHACbkoxNIg(AtomicInteger atomicInteger0, List list0) {
    }

    public static boolean lambda$fqbELvTAQdjuiuAtJRnAOoxeeJg(List list0) {
    }

    public static ObservableSource lambda$jVdwOyH22tDs6le6GSvU01_v2TY(List list0) {
    }
}

