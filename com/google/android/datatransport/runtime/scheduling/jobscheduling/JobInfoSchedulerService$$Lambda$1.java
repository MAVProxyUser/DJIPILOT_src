package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;

final class JobInfoSchedulerService..Lambda.1 implements Runnable {
    private final JobInfoSchedulerService arg$1;
    private final JobParameters arg$2;

    private JobInfoSchedulerService..Lambda.1(JobInfoSchedulerService jobInfoSchedulerService0, JobParameters jobParameters0) {
        this.arg$1 = jobInfoSchedulerService0;
        this.arg$2 = jobParameters0;
    }

    public static Runnable lambdaFactory$(JobInfoSchedulerService jobInfoSchedulerService0, JobParameters jobParameters0) {
        return new JobInfoSchedulerService..Lambda.1(jobInfoSchedulerService0, jobParameters0);
    }

    @Override
    public void run() {
    }
}

