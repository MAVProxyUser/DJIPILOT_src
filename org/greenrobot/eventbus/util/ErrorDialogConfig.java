package org.greenrobot.eventbus.util;

import android.content.res.Resources;
import org.greenrobot.eventbus.EventBus;

public class ErrorDialogConfig {
    int defaultDialogIconId;
    final int defaultErrorMsgId;
    Class defaultEventTypeOnDialogClosed;
    final int defaultTitleId;
    EventBus eventBus;
    boolean logExceptions;
    final ExceptionToResourceMapping mapping;
    final Resources resources;
    String tagForLoggingExceptions;

    public ErrorDialogConfig(Resources resources0, int v, int v1) {
    }

    public ErrorDialogConfig addMapping(Class class0, int v) {
    }

    public void disableExceptionLogging() {
        this.logExceptions = false;
    }

    EventBus getEventBus() {
    }

    public int getMessageIdForThrowable(Throwable throwable0) {
    }

    public void setDefaultDialogIconId(int v) {
    }

    public void setDefaultEventTypeOnDialogClosed(Class class0) {
    }

    public void setEventBus(EventBus eventBus0) {
    }

    public void setTagForLoggingExceptions(String s) {
    }
}

