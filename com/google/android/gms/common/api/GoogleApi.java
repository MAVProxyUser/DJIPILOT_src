package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl;
import com.google.android.gms.common.api.internal.GoogleApiManager.zaa;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.ListenerHolder.ListenerKey;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RegisterListenerMethod;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.UnregisterListenerMethod;
import com.google.android.gms.common.api.internal.zace;
import com.google.android.gms.common.api.internal.zai;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public class GoogleApi {
    public static class Settings {
        public static class Builder {
            private Looper zabj;
            private StatusExceptionMapper zabl;

            public Settings build() {
            }

            public Builder setLooper(Looper looper0) {
            }

            public Builder setMapper(StatusExceptionMapper statusExceptionMapper0) {
            }
        }

        public static final Settings DEFAULT_SETTINGS;
        public final StatusExceptionMapper zabn;
        public final Looper zabo;

        static {
        }

        private Settings(StatusExceptionMapper statusExceptionMapper0, Account account0, Looper looper0) {
        }

        Settings(StatusExceptionMapper statusExceptionMapper0, Account account0, Looper looper0, zab zab0) {
        }
    }

    private final Api mApi;
    private final Context mContext;
    private final int mId;
    private final ApiOptions zabh;
    private final zai zabi;
    private final Looper zabj;
    private final GoogleApiClient zabk;
    private final StatusExceptionMapper zabl;
    protected final GoogleApiManager zabm;

    public GoogleApi(Activity activity0, Api api0, ApiOptions api$ApiOptions0, Settings googleApi$Settings0) {
    }

    public GoogleApi(Activity activity0, Api api0, ApiOptions api$ApiOptions0, StatusExceptionMapper statusExceptionMapper0) {
    }

    protected GoogleApi(Context context0, Api api0, Looper looper0) {
    }

    public GoogleApi(Context context0, Api api0, ApiOptions api$ApiOptions0, Looper looper0, StatusExceptionMapper statusExceptionMapper0) {
    }

    public GoogleApi(Context context0, Api api0, ApiOptions api$ApiOptions0, Settings googleApi$Settings0) {
    }

    @Deprecated
    public GoogleApi(Context context0, Api api0, ApiOptions api$ApiOptions0, StatusExceptionMapper statusExceptionMapper0) {
        this(context0, api0, api$ApiOptions0, new Builder().setMapper(statusExceptionMapper0).build());
    }

    public GoogleApiClient asGoogleApiClient() {
        return this.zabk;
    }

    protected com.google.android.gms.common.internal.ClientSettings.Builder createClientSettingsBuilder() {
    }

    protected Task disconnectService() {
    }

    public ApiMethodImpl doBestEffortWrite(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    public Task doBestEffortWrite(TaskApiCall taskApiCall0) {
        return this.zaa(2, taskApiCall0);
    }

    public ApiMethodImpl doRead(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    public Task doRead(TaskApiCall taskApiCall0) {
    }

    public Task doRegisterEventListener(RegisterListenerMethod registerListenerMethod0, UnregisterListenerMethod unregisterListenerMethod0) {
    }

    public Task doRegisterEventListener(RegistrationMethods registrationMethods0) {
    }

    public Task doUnregisterEventListener(ListenerKey listenerHolder$ListenerKey0) {
    }

    public ApiMethodImpl doWrite(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    public Task doWrite(TaskApiCall taskApiCall0) {
    }

    public final Api getApi() {
        return this.mApi;
    }

    public ApiOptions getApiOptions() {
    }

    public Context getApplicationContext() {
    }

    public final int getInstanceId() {
    }

    public Looper getLooper() {
    }

    public ListenerHolder registerListener(Object object0, String s) {
    }

    private final ApiMethodImpl zaa(int v, ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    private final Task zaa(int v, TaskApiCall taskApiCall0) {
        TaskCompletionSource taskCompletionSource0 = new TaskCompletionSource();
        this.zabm.zaa(this, v, taskApiCall0, taskCompletionSource0, this.zabl);
        return taskCompletionSource0.getTask();
    }

    public Client zaa(Looper looper0, zaa googleApiManager$zaa0) {
    }

    public zace zaa(Context context0, Handler handler0) {
    }

    public final zai zak() {
    }
}

