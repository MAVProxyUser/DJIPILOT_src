package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.installations.local.IidStore;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.remote.FirebaseInstallationServiceClient;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class FirebaseInstallations implements FirebaseInstallationsApi {
    private static final String CHIME_FIREBASE_APP_NAME;
    private static final int CORE_POOL_SIZE;
    private static final long KEEP_ALIVE_TIME_IN_SECONDS;
    private static final String LOCKFILE_NAME_GENERATE_FID;
    private static final int MAXIMUM_POOL_SIZE;
    private static final ThreadFactory THREAD_FACTORY;
    private final ExecutorService backgroundExecutor;
    private final RandomFidGenerator fidGenerator;
    private final FirebaseApp firebaseApp;
    private final IidStore iidStore;
    private final List listeners;
    private final Object lock;
    private static final Object lockGenerateFid;
    private final ExecutorService networkExecutor;
    private final PersistedInstallation persistedInstallation;
    private final FirebaseInstallationServiceClient serviceClient;
    private final Utils utils;

    static {
    }

    FirebaseInstallations(FirebaseApp firebaseApp0, UserAgentPublisher userAgentPublisher0, HeartBeatInfo heartBeatInfo0) {
    }

    FirebaseInstallations(ExecutorService executorService0, FirebaseApp firebaseApp0, FirebaseInstallationServiceClient firebaseInstallationServiceClient0, PersistedInstallation persistedInstallation0, Utils utils0, IidStore iidStore0, RandomFidGenerator randomFidGenerator0) {
    }

    static void access$lambda$0(FirebaseInstallations firebaseInstallations0) {
    }

    static void access$lambda$1(FirebaseInstallations firebaseInstallations0) {
    }

    static void access$lambda$2(FirebaseInstallations firebaseInstallations0) {
    }

    static Void access$lambda$3(FirebaseInstallations firebaseInstallations0) {
    }

    private Task addGetAuthTokenListener() {
    }

    private Task addGetIdListener() {
        TaskCompletionSource taskCompletionSource0 = new TaskCompletionSource();
        GetIdListener getIdListener0 = new GetIdListener(taskCompletionSource0);
        Object object0 = this.lock;
        synchronized(object0) {
            this.listeners.add(getIdListener0);
            return taskCompletionSource0.getTask();
        }
    }

    @Override  // com.google.firebase.installations.FirebaseInstallationsApi
    public Task delete() {
    }

    private Void deleteFirebaseInstallationId() throws FirebaseInstallationsException, IOException {
    }

    private final void doGetAuthTokenForceRefresh() {
        this.doRegistrationInternal(true);
    }

    private final void doGetAuthTokenWithoutForceRefresh() {
    }

    private final void doGetId() {
        this.doRegistrationInternal(false);
    }

    private void doNetworkCall(boolean z) {
    }

    private final void doRegistrationInternal(boolean z) {
    }

    private PersistedInstallationEntry fetchAuthTokenFromServer(PersistedInstallationEntry persistedInstallationEntry0) throws IOException {
        String s = this.getApiKey();
        String s1 = persistedInstallationEntry0.getFirebaseInstallationId();
        String s2 = this.getProjectIdentifier();
        String s3 = persistedInstallationEntry0.getRefreshToken();
        TokenResult tokenResult0 = this.serviceClient.generateAuthToken(s, s1, s2, s3);
        switch(com.google.firebase.installations.FirebaseInstallations.2.$SwitchMap$com$google$firebase$installations$remote$TokenResult$ResponseCode[tokenResult0.getResponseCode().ordinal()]) {
            case 1: {
                return persistedInstallationEntry0.withAuthToken(tokenResult0.getToken(), tokenResult0.getTokenExpirationTimestamp(), this.utils.currentTimeInSecs());
            }
            case 2: {
                return persistedInstallationEntry0.withFisError("BAD CONFIG");
            }
            case 3: {
                return persistedInstallationEntry0.withNoGeneratedFid();
            }
            default: {
                throw new IOException();
            }
        }
    }

    String getApiKey() {
    }

    String getApplicationId() {
    }

    @Override  // com.google.firebase.installations.FirebaseInstallationsApi
    public Task getId() {
        this.preConditionChecks();
        Task task0 = this.addGetIdListener();
        Runnable runnable0 = FirebaseInstallations..Lambda.1.lambdaFactory$(this);
        this.backgroundExecutor.execute(runnable0);
        return task0;
    }

    public static FirebaseInstallations getInstance() {
    }

    public static FirebaseInstallations getInstance(FirebaseApp firebaseApp0) {
    }

    String getName() {
    }

    private PersistedInstallationEntry getPrefsWithGeneratedIdMultiProcessSafe() {
    }

    String getProjectIdentifier() {
        return TextUtils.isEmpty(this.firebaseApp.getOptions().getProjectId()) ? this.firebaseApp.getOptions().getGcmSenderId() : this.firebaseApp.getOptions().getProjectId();
    }

    @Override  // com.google.firebase.installations.FirebaseInstallationsApi
    public Task getToken(boolean z) {
    }

    static void lambda$doRegistrationInternal$0(FirebaseInstallations firebaseInstallations0, boolean z) {
    }

    private void preConditionChecks() {
        Preconditions.checkNotEmpty(this.getApplicationId());
        Preconditions.checkNotEmpty(this.getProjectIdentifier());
        Preconditions.checkNotEmpty(this.getApiKey());
    }

    private String readExistingIidOrCreateFid(PersistedInstallationEntry persistedInstallationEntry0) {
    }

    private PersistedInstallationEntry registerFidWithServer(PersistedInstallationEntry persistedInstallationEntry0) throws IOException {
        String s = persistedInstallationEntry0.getFirebaseInstallationId().length() == 11 ? this.iidStore.readToken() : null;
        String s1 = this.getApiKey();
        String s2 = persistedInstallationEntry0.getFirebaseInstallationId();
        String s3 = this.getProjectIdentifier();
        String s4 = this.getApplicationId();
        InstallationResponse installationResponse0 = this.serviceClient.createFirebaseInstallation(s1, s2, s3, s4, s);
        switch(com.google.firebase.installations.FirebaseInstallations.2.$SwitchMap$com$google$firebase$installations$remote$InstallationResponse$ResponseCode[installationResponse0.getResponseCode().ordinal()]) {
            case 1: {
                return persistedInstallationEntry0.withRegisteredFid(installationResponse0.getFid(), installationResponse0.getRefreshToken(), this.utils.currentTimeInSecs(), installationResponse0.getAuthToken().getToken(), installationResponse0.getAuthToken().getTokenExpirationTimestamp());
            }
            case 2: {
                return persistedInstallationEntry0.withFisError("BAD CONFIG");
            }
            default: {
                throw new IOException();
            }
        }
    }

    private void triggerOnException(PersistedInstallationEntry persistedInstallationEntry0, Exception exception0) {
    }

    private void triggerOnStateReached(PersistedInstallationEntry persistedInstallationEntry0) {
    }

    class com.google.firebase.installations.FirebaseInstallations.1 implements ThreadFactory {
        private final AtomicInteger mCount;

        @Override
        public Thread newThread(Runnable runnable0) {
            return new Thread(runnable0, String.format("firebase-installations-executor-%d", this.mCount.getAndIncrement()));
        }
    }


    class com.google.firebase.installations.FirebaseInstallations.2 {
        static final int[] $SwitchMap$com$google$firebase$installations$remote$InstallationResponse$ResponseCode;
        static final int[] $SwitchMap$com$google$firebase$installations$remote$TokenResult$ResponseCode;

        static {
        }
    }

}

