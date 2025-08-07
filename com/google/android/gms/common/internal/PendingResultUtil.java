package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public class PendingResultUtil {
    public interface ResultConverter {
        Object convert(Result arg1);
    }

    public interface zaa {
        ApiException zaf(Status arg1);
    }

    private static final zaa zaou;

    static {
        PendingResultUtil.zaou = new zai();
    }

    public static Task toResponseTask(PendingResult pendingResult0, Response response0) {
    }

    public static Task toTask(PendingResult pendingResult0, ResultConverter pendingResultUtil$ResultConverter0) {
        TaskCompletionSource taskCompletionSource0 = new TaskCompletionSource();
        pendingResult0.addStatusListener(new zaj(pendingResult0, taskCompletionSource0, pendingResultUtil$ResultConverter0, PendingResultUtil.zaou));
        return taskCompletionSource0.getTask();
    }

    public static Task toVoidTask(PendingResult pendingResult0) {
    }
}

