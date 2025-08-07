package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.os.Environment;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.log.LogFileManager.DirectoryProvider;
import com.google.firebase.crashlytics.internal.log.LogFileManager;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.proto.ClsFileOutputStream;
import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import com.google.firebase.crashlytics.internal.proto.SessionProtobufHelper;
import com.google.firebase.crashlytics.internal.report.ReportManager;
import com.google.firebase.crashlytics.internal.report.ReportUploader.HandlingExceptionCheck;
import com.google.firebase.crashlytics.internal.report.ReportUploader.Provider;
import com.google.firebase.crashlytics.internal.report.ReportUploader.ReportFilesProvider;
import com.google.firebase.crashlytics.internal.report.ReportUploader;
import com.google.firebase.crashlytics.internal.report.model.Report;
import com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import com.google.firebase.crashlytics.internal.unity.UnityVersionProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class CrashlyticsController {
    static class AnySessionPartFileFilter implements FilenameFilter {
        private AnySessionPartFileFilter() {
        }

        AnySessionPartFileFilter(com.google.firebase.crashlytics.internal.common.CrashlyticsController.1 crashlyticsController$10) {
        }

        @Override
        public boolean accept(File file0, String s) {
        }
    }

    interface CodedOutputStreamWriteAction {
        void writeTo(CodedOutputStream arg1) throws Exception;
    }

    static class FileNameContainsFilter implements FilenameFilter {
        private final String string;

        public FileNameContainsFilter(String s) {
        }

        @Override
        public boolean accept(File file0, String s) {
        }
    }

    static class InvalidPartFileFilter implements FilenameFilter {
        @Override
        public boolean accept(File file0, String s) {
        }
    }

    static final class LogFileDirectoryProvider implements DirectoryProvider {
        private static final String LOG_FILES_DIR;
        private final FileStore rootFileStore;

        public LogFileDirectoryProvider(FileStore fileStore0) {
            this.rootFileStore = fileStore0;
        }

        @Override  // com.google.firebase.crashlytics.internal.log.LogFileManager$DirectoryProvider
        public File getLogFileDir() {
        }
    }

    final class ReportUploaderFilesProvider implements ReportFilesProvider {
        private ReportUploaderFilesProvider(CrashlyticsController crashlyticsController0) {
        }

        ReportUploaderFilesProvider(com.google.firebase.crashlytics.internal.common.CrashlyticsController.1 crashlyticsController$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.report.ReportUploader$ReportFilesProvider
        public File[] getCompleteSessionFiles() {
        }

        @Override  // com.google.firebase.crashlytics.internal.report.ReportUploader$ReportFilesProvider
        public File[] getNativeReportFiles() {
        }
    }

    final class ReportUploaderHandlingExceptionCheck implements HandlingExceptionCheck {
        private ReportUploaderHandlingExceptionCheck(CrashlyticsController crashlyticsController0) {
        }

        ReportUploaderHandlingExceptionCheck(CrashlyticsController crashlyticsController0, com.google.firebase.crashlytics.internal.common.CrashlyticsController.1 crashlyticsController$10) {
        }

        @Override  // com.google.firebase.crashlytics.internal.report.ReportUploader$HandlingExceptionCheck
        public boolean isHandlingException() {
        }
    }

    static final class SendReportRunnable implements Runnable {
        private final Context context;
        private final boolean dataCollectionToken;
        private final Report report;
        private final ReportUploader reportUploader;

        public SendReportRunnable(Context context0, Report report0, ReportUploader reportUploader0, boolean z) {
        }

        @Override
        public void run() {
        }
    }

    static class SessionPartFileFilter implements FilenameFilter {
        private final String sessionId;

        public SessionPartFileFilter(String s) {
        }

        @Override
        public boolean accept(File file0, String s) {
            return s.equals(this.sessionId + ".cls") ? false : (s.contains(this.sessionId)) && !s.endsWith(".cls_temp");
        }
    }

    private static final int ANALYZER_VERSION;
    static final FilenameFilter APP_EXCEPTION_MARKER_FILTER;
    static final String APP_EXCEPTION_MARKER_PREFIX;
    private static final String COLLECT_CUSTOM_KEYS;
    private static final String CRASHLYTICS_API_ENDPOINT;
    private static final String EVENT_TYPE_CRASH;
    private static final String EVENT_TYPE_LOGGED;
    static final String FATAL_SESSION_DIR;
    static final String FIREBASE_APPLICATION_EXCEPTION;
    static final String FIREBASE_CRASH_TYPE;
    static final int FIREBASE_CRASH_TYPE_FATAL;
    static final String FIREBASE_TIMESTAMP;
    private static final String GENERATOR_FORMAT;
    private static final String[] INITIAL_SESSION_PART_TAGS;
    static final Comparator LARGEST_FILE_NAME_FIRST;
    private static final int MAX_CHAINED_EXCEPTION_DEPTH;
    private static final int MAX_LOCAL_LOGGED_EXCEPTIONS;
    static final int MAX_OPEN_SESSIONS;
    static final int MAX_STACK_SIZE;
    static final String NATIVE_SESSION_DIR;
    static final String NONFATAL_SESSION_DIR;
    static final int NUM_STACK_REPETITIONS_ALLOWED;
    private static final Map SEND_AT_CRASHTIME_HEADER;
    static final String SESSION_APP_TAG;
    static final FilenameFilter SESSION_BEGIN_FILE_FILTER;
    static final String SESSION_BEGIN_TAG;
    static final String SESSION_DEVICE_TAG;
    static final String SESSION_EVENT_MISSING_BINARY_IMGS_TAG;
    static final String SESSION_FATAL_TAG;
    static final FilenameFilter SESSION_FILE_FILTER;
    private static final Pattern SESSION_FILE_PATTERN;
    private static final int SESSION_ID_LENGTH;
    static final String SESSION_NON_FATAL_TAG;
    static final String SESSION_OS_TAG;
    static final String SESSION_USER_TAG;
    static final Comparator SMALLEST_FILE_NAME_FIRST;
    private final AnalyticsEventLogger analyticsEventLogger;
    private final AppData appData;
    private final CrashlyticsBackgroundWorker backgroundWorker;
    AtomicBoolean checkForUnsentReportsCalled;
    private final Context context;
    private CrashlyticsUncaughtExceptionHandler crashHandler;
    private final CrashlyticsFileMarker crashMarker;
    private final DataCollectionArbiter dataCollectionArbiter;
    private final AtomicInteger eventCounter;
    private final FileStore fileStore;
    private final HandlingExceptionCheck handlingExceptionCheck;
    private final HttpRequestFactory httpRequestFactory;
    private final IdManager idManager;
    private final LogFileDirectoryProvider logFileDirectoryProvider;
    private final LogFileManager logFileManager;
    private final CrashlyticsNativeComponent nativeComponent;
    TaskCompletionSource reportActionProvided;
    private final ReportManager reportManager;
    private final Provider reportUploaderProvider;
    private final SessionReportingCoordinator reportingCoordinator;
    private final StackTraceTrimmingStrategy stackTraceTrimmingStrategy;
    private final String unityVersion;
    TaskCompletionSource unsentReportsAvailable;
    TaskCompletionSource unsentReportsHandled;
    private final UserMetadata userMetadata;

    static {
    }

    CrashlyticsController(Context context0, CrashlyticsBackgroundWorker crashlyticsBackgroundWorker0, HttpRequestFactory httpRequestFactory0, IdManager idManager0, DataCollectionArbiter dataCollectionArbiter0, FileStore fileStore0, CrashlyticsFileMarker crashlyticsFileMarker0, AppData appData0, ReportManager reportManager0, Provider reportUploader$Provider0, CrashlyticsNativeComponent crashlyticsNativeComponent0, UnityVersionProvider unityVersionProvider0, AnalyticsEventLogger analyticsEventLogger0, SettingsDataProvider settingsDataProvider0) {
    }

    static Pattern access$000() {
    }

    static void access$1100(CrashlyticsController crashlyticsController0, AppSettingsData appSettingsData0, boolean z) throws Exception {
    }

    static Task access$1200(CrashlyticsController crashlyticsController0) {
    }

    static void access$1400(File[] arr_file) {
    }

    static void access$1500(String s, File file0) throws Exception {
    }

    static Provider access$1600(CrashlyticsController crashlyticsController0) {
        return crashlyticsController0.reportUploaderProvider;
    }

    static CreateReportSpiCall access$1700(CrashlyticsController crashlyticsController0, String s, String s1) {
    }

    static AppData access$1800(CrashlyticsController crashlyticsController0) {
    }

    static LogFileManager access$2000(CrashlyticsController crashlyticsController0) {
        return crashlyticsController0.logFileManager;
    }

    static void access$2100(CrashlyticsController crashlyticsController0, Thread thread0, Throwable throwable0, long v) {
    }

    static String access$2200(CrashlyticsController crashlyticsController0) {
        return crashlyticsController0.getCurrentSessionId();
    }

    static File[] access$2400(CrashlyticsController crashlyticsController0, FilenameFilter filenameFilter0) {
        return crashlyticsController0.listFilesMatching(filenameFilter0);
    }

    static String access$2500(CrashlyticsController crashlyticsController0) {
    }

    static AnalyticsEventLogger access$2600(CrashlyticsController crashlyticsController0) {
    }

    private static void appendOrganizationIdToSessionFile(String s, File file0) throws Exception {
        if(s == null) {
            return;
        }
        CrashlyticsController.appendToProtoFile(file0, new CodedOutputStreamWriteAction(s) {
            final String val$organizationId;

            @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsController$CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream0) throws Exception {
            }
        });
    }

    private static void appendToProtoFile(File file0, CodedOutputStreamWriteAction crashlyticsController$CodedOutputStreamWriteAction0) throws Exception {
        FileOutputStream fileOutputStream0;
        CodedOutputStream codedOutputStream0 = null;
        try {
            fileOutputStream0 = new FileOutputStream(file0, true);
        }
        catch(Throwable throwable0) {
            fileOutputStream0 = null;
            CommonUtils.flushOrLog(codedOutputStream0, "Failed to flush to append to " + file0.getPath());
            CommonUtils.closeOrLog(fileOutputStream0, "Failed to close " + file0.getPath());
            throw throwable0;
        }
        try {
            codedOutputStream0 = CodedOutputStream.newInstance(fileOutputStream0);
            crashlyticsController$CodedOutputStreamWriteAction0.writeTo(codedOutputStream0);
        }
        catch(Throwable throwable0) {
            CommonUtils.flushOrLog(codedOutputStream0, "Failed to flush to append to " + file0.getPath());
            CommonUtils.closeOrLog(fileOutputStream0, "Failed to close " + file0.getPath());
            throw throwable0;
        }
        CommonUtils.flushOrLog(codedOutputStream0, "Failed to flush to append to " + file0.getPath());
        CommonUtils.closeOrLog(fileOutputStream0, "Failed to close " + file0.getPath());
    }

    private void cacheKeyData(Map map0) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.13 implements Callable {
            final Map val$keyData;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.13(Map map0) {
                CrashlyticsController.this = crashlyticsController0;
                this.val$keyData = map0;
                super();
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    private void cacheUserData(UserMetadata userMetadata0) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.12 implements Callable {
            final UserMetadata val$userMetaData;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.12(CrashlyticsController crashlyticsController0, UserMetadata userMetadata0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    Task checkForUnsentReports() {
        if(!this.checkForUnsentReportsCalled.compareAndSet(false, true)) {
            Logger.getLogger().d("checkForUnsentReports should only be called once per execution.");
            return Tasks.forResult(Boolean.valueOf(false));
        }
        return this.unsentReportsAvailable.getTask();
    }

    void cleanInvalidTempFiles() {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.15 implements Runnable {
            com.google.firebase.crashlytics.internal.common.CrashlyticsController.15(CrashlyticsController crashlyticsController0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void closeOpenSessions(File[] arr_file, int v, int v1) {
        Logger.getLogger().d("Closing open sessions.");
        while(v < arr_file.length) {
            File file0 = arr_file[v];
            String s = CrashlyticsController.getSessionIdFromSessionFile(file0);
            Logger.getLogger().d("Closing session: " + s);
            this.writeSessionPartsToSessionFile(file0, s, v1);
            ++v;
        }
    }

    private void closeWithoutRenamingOrLog(ClsFileOutputStream clsFileOutputStream0) {
        if(clsFileOutputStream0 == null) {
            return;
        }
        try {
            clsFileOutputStream0.closeInProgressStream();
        }
        catch(IOException iOException0) {
            Logger.getLogger().e("Error closing session file stream in the presence of an exception", iOException0);
        }
    }

    private static void copyToCodedOutputStream(InputStream inputStream0, CodedOutputStream codedOutputStream0, int v) throws IOException {
        byte[] arr_b = new byte[v];
        for(int v1 = 0; v1 < arr_b.length; v1 += v2) {
            int v2 = inputStream0.read(arr_b, v1, arr_b.length - v1);
            if(v2 < 0) {
                break;
            }
        }
        codedOutputStream0.writeRawBytes(arr_b);
    }

    private Provider defaultReportUploader() {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.9 implements Provider {
            com.google.firebase.crashlytics.internal.common.CrashlyticsController.9(CrashlyticsController crashlyticsController0) {
            }

            @Override  // com.google.firebase.crashlytics.internal.report.ReportUploader$Provider
            public ReportUploader createReportUploader(AppSettingsData appSettingsData0) {
                CreateReportSpiCall createReportSpiCall0 = CrashlyticsController.access$1700(CrashlyticsController.this, appSettingsData0.reportsUrl, appSettingsData0.ndkReportsUrl);
                String s = CrashlyticsController.access$1800(CrashlyticsController.this).googleAppId;
                DataTransportState dataTransportState0 = DataTransportState.getState(appSettingsData0);
                ReportManager reportManager0 = CrashlyticsController.this.reportManager;
                HandlingExceptionCheck reportUploader$HandlingExceptionCheck0 = CrashlyticsController.this.handlingExceptionCheck;
                return new ReportUploader(appSettingsData0.organizationId, s, dataTransportState0, reportManager0, createReportSpiCall0, reportUploader$HandlingExceptionCheck0);
            }
        }

    }

    private static void deleteFiles(File[] arr_file) {
    }

    Task deleteUnsentReports() {
    }

    boolean didCrashOnPreviousExecution() {
    }

    void doCleanInvalidTempFiles(File[] arr_file) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.16 implements FilenameFilter {
            final Set val$invalidSessionIds;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.16(CrashlyticsController crashlyticsController0, Set set0) {
            }

            @Override
            public boolean accept(File file0, String s) {
            }
        }

    }

    private void doCloseSessions(int v, boolean z) throws Exception {
    }

    void doCloseSessions(int v) throws Exception {
        this.doCloseSessions(v, true);
    }

    private void doOpenSession() throws Exception {
        long v = CrashlyticsController.getCurrentTimestampSeconds();
        String s = new CLSUUID(this.idManager).toString();
        Logger.getLogger().d("Opening a new session with ID " + s);
        this.nativeComponent.openSession(s);
        this.writeBeginSession(s, v);
        this.writeSessionApp(s);
        this.writeSessionOS(s);
        this.writeSessionDevice(s);
        this.logFileManager.setCurrentSession(s);
        this.reportingCoordinator.onBeginSession(CrashlyticsController.makeFirebaseSessionIdentifier(s), v);
    }

    private void doWriteNonFatal(Thread thread0, Throwable throwable0, long v) {
        CodedOutputStream codedOutputStream0;
        ClsFileOutputStream clsFileOutputStream0;
        String s = this.getCurrentSessionId();
        if(s == null) {
            Logger.getLogger().d("Tried to write a non-fatal exception while no session was open.");
            return;
        }
        Flushable flushable0 = null;
        try {
            Logger.getLogger().d("Crashlytics is logging non-fatal exception \"" + throwable0 + "\" from thread " + thread0.getName());
            String s1 = CommonUtils.padWithZerosToMaxIntWidth(this.eventCounter.getAndIncrement());
            clsFileOutputStream0 = new ClsFileOutputStream(this.getFilesDir(), s + "SessionEvent" + s1);
        }
        catch(Exception exception0) {
            clsFileOutputStream0 = null;
            goto label_24;
        }
        catch(Throwable throwable1) {
            clsFileOutputStream0 = null;
            CommonUtils.flushOrLog(flushable0, "Failed to flush to non-fatal file.");
            CommonUtils.closeOrLog(clsFileOutputStream0, "Failed to close non-fatal file output stream.");
            throw throwable1;
        }
        try {
            codedOutputStream0 = CodedOutputStream.newInstance(clsFileOutputStream0);
            goto label_19;
        }
        catch(Exception exception0) {
            goto label_24;
            try {
            label_19:
                this.writeSessionEvent(codedOutputStream0, thread0, throwable0, v, "error", false);
                goto label_36;
            }
            catch(Exception exception0) {
                flushable0 = codedOutputStream0;
                try {
                label_24:
                    Logger.getLogger().e("An error occurred in the non-fatal exception logger", exception0);
                }
                catch(Throwable throwable1) {
                    CommonUtils.flushOrLog(flushable0, "Failed to flush to non-fatal file.");
                    CommonUtils.closeOrLog(clsFileOutputStream0, "Failed to close non-fatal file output stream.");
                    throw throwable1;
                }
                CommonUtils.flushOrLog(flushable0, "Failed to flush to non-fatal file.");
                goto label_38;
            }
            catch(Throwable throwable1) {
                flushable0 = codedOutputStream0;
            }
        }
        catch(Throwable throwable1) {
        }
        CommonUtils.flushOrLog(flushable0, "Failed to flush to non-fatal file.");
        CommonUtils.closeOrLog(clsFileOutputStream0, "Failed to close non-fatal file output stream.");
        throw throwable1;
    label_36:
        CommonUtils.flushOrLog(codedOutputStream0, "Failed to flush to non-fatal file.");
    label_38:
        CommonUtils.closeOrLog(clsFileOutputStream0, "Failed to close non-fatal file output stream.");
        try {
            this.trimSessionEventFiles(s, 0x40);
        }
        catch(Exception exception1) {
            Logger.getLogger().e("An error occurred when trimming non-fatal files.", exception1);
        }
    }

    void enableExceptionHandling(Thread.UncaughtExceptionHandler thread$UncaughtExceptionHandler0, SettingsDataProvider settingsDataProvider0) {
        this.openSession();
        this.crashHandler = new CrashlyticsUncaughtExceptionHandler(new CrashListener() {
            @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsUncaughtExceptionHandler$CrashListener
            public void onUncaughtException(SettingsDataProvider settingsDataProvider0, Thread thread0, Throwable throwable0) {
            }
        }, settingsDataProvider0, thread$UncaughtExceptionHandler0);
        Thread.setDefaultUncaughtExceptionHandler(this.crashHandler);
    }

    private File[] ensureFileArrayNotNull(File[] arr_file) {
    }

    private void finalizePreviousNativeSession(String s) {
    }

    boolean finalizeSessions(int v) {
    }

    private static boolean firebaseCrashExists() {
    }

    private Context getContext() {
    }

    private CreateReportSpiCall getCreateReportSpiCall(String s, String s1) {
    }

    private String getCurrentSessionId() {
    }

    private static long getCurrentTimestampSeconds() {
    }

    File getFatalSessionFilesDir() {
    }

    File getFilesDir() {
    }

    static List getNativeSessionFiles(NativeSessionFileProvider nativeSessionFileProvider0, String s, Context context0, File file0, byte[] arr_b) {
    }

    File getNativeSessionFilesDir() {
    }

    File getNonFatalSessionFilesDir() {
        return new File(this.getFilesDir(), "nonfatal-sessions");
    }

    private String getPreviousSessionId() {
        File[] arr_file = this.listSortedSessionBeginFiles();
        return arr_file.length <= 1 ? null : CrashlyticsController.getSessionIdFromSessionFile(arr_file[1]);
    }

    static String getSessionIdFromSessionFile(File file0) {
    }

    private static long getTimestampSeconds(Date date0) {
    }

    private File[] getTrimmedNonFatalFiles(String s, File[] arr_file, int v) {
    }

    private UserMetadata getUserMetadata(String s) {
    }

    UserMetadata getUserMetadata() {
    }

    void handleUncaughtException(SettingsDataProvider settingsDataProvider0, Thread thread0, Throwable throwable0) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.6 implements Callable {
            final Throwable val$ex;
            final SettingsDataProvider val$settingsDataProvider;
            final Thread val$thread;
            final Date val$time;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.6(CrashlyticsController crashlyticsController0, Date date0, Throwable throwable0, Thread thread0, SettingsDataProvider settingsDataProvider0) {
            }

            public Task call() throws Exception {
                CrashlyticsController.this.crashMarker.create();
                long v = CrashlyticsController.getTimestampSeconds(this.val$time);
                CrashlyticsController.this.reportingCoordinator.persistFatalEvent(this.val$ex, this.val$thread, v);
                CrashlyticsController.this.writeFatal(this.val$thread, this.val$ex, v);
                long v1 = this.val$time.getTime();
                CrashlyticsController.this.writeAppExceptionMarker(v1);
                Settings settings0 = this.val$settingsDataProvider.getSettings();
                int v2 = settings0.getSessionData().maxCustomExceptionEvents;
                int v3 = settings0.getSessionData().maxCompleteSessionsCount;
                CrashlyticsController.this.doCloseSessions(v2);
                CrashlyticsController.this.doOpenSession();
                CrashlyticsController.this.trimSessionFiles(v3);
                if(!CrashlyticsController.this.dataCollectionArbiter.isAutomaticDataCollectionEnabled()) {
                    return Tasks.forResult(null);
                }
                Executor executor0 = CrashlyticsController.this.backgroundWorker.getExecutor();
                return this.val$settingsDataProvider.getAppSettings().onSuccessTask(executor0, new SuccessContinuation(executor0) {
                    final Executor val$executor;

                    public Task then(AppSettingsData appSettingsData0) throws Exception {
                    }

                    @Override  // com.google.android.gms.tasks.SuccessContinuation
                    public Task then(Object object0) throws Exception {
                    }
                });
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    boolean hasOpenSession() {
        return this.listSessionBeginFiles().length > 0;
    }

    boolean isHandlingException() {
        return this.crashHandler != null && (this.crashHandler.isHandlingException());
    }

    static boolean lambda$static$0(File file0, String s) {
    }

    File[] listAppExceptionMarkerFiles() {
    }

    File[] listCompleteSessionFiles() {
    }

    private File[] listFilesMatching(File file0, FilenameFilter filenameFilter0) {
    }

    private File[] listFilesMatching(FilenameFilter filenameFilter0) {
    }

    File[] listNativeSessionFileDirectories() {
        return this.ensureFileArrayNotNull(this.getNativeSessionFilesDir().listFiles());
    }

    File[] listSessionBeginFiles() {
    }

    private File[] listSessionPartFilesFor(String s) {
    }

    private File[] listSortedSessionBeginFiles() {
        File[] arr_file = this.listSessionBeginFiles();
        Arrays.sort(arr_file, CrashlyticsController.LARGEST_FILE_NAME_FIRST);
        return arr_file;
    }

    private Task logAnalyticsAppExceptionEvent(long v) {
        if(CrashlyticsController.firebaseCrashExists()) {
            Logger.getLogger().d("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new Callable(v) {
            final long val$timestamp;

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        });
    }

    private Task logAnalyticsAppExceptionEvents() {
        ArrayList arrayList0 = new ArrayList();
        File[] arr_file = this.listAppExceptionMarkerFiles();
        for(int v = 0; v < arr_file.length; ++v) {
            File file0 = arr_file[v];
            try {
                arrayList0.add(this.logAnalyticsAppExceptionEvent(Long.parseLong(file0.getName().substring(3))));
            }
            catch(NumberFormatException unused_ex) {
                Logger.getLogger().d("Could not parse timestamp from file " + file0.getName());
            }
            file0.delete();
        }
        return Tasks.whenAll(arrayList0);
    }

    private static String makeFirebaseSessionIdentifier(String s) {
    }

    void openSession() {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.14 implements Callable {
            com.google.firebase.crashlytics.internal.common.CrashlyticsController.14() {
                CrashlyticsController.this = crashlyticsController0;
                super();
            }

            @Override
            public Object call() throws Exception {
            }

            public Void call() throws Exception {
            }
        }

    }

    private void retainSessions(File[] arr_file, Set set0) {
        for(int v = 0; v < arr_file.length; ++v) {
            File file0 = arr_file[v];
            String s = file0.getName();
            Matcher matcher0 = CrashlyticsController.SESSION_FILE_PATTERN.matcher(s);
            if(!matcher0.matches()) {
                Logger.getLogger().d("Deleting unknown file: " + s);
                file0.delete();
            }
            else if(!set0.contains(matcher0.group(1))) {
                Logger.getLogger().d("Trimming session file: " + s);
                file0.delete();
            }
        }
    }

    private void sendSessionReports(AppSettingsData appSettingsData0, boolean z) throws Exception {
    }

    Task sendUnsentReports() {
    }

    void setCustomKey(String s, String s1) {
    }

    void setUserId(String s) {
    }

    Task submitAllReports(float f, Task task0) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.8 implements SuccessContinuation {
            final Task val$appSettingsDataTask;
            final float val$delay;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.8(CrashlyticsController crashlyticsController0, Task task0, float f) {
            }

            public Task then(Boolean boolean0) throws Exception {

                class com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1 implements Callable {
                    final Boolean val$send;

                    com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1(com.google.firebase.crashlytics.internal.common.CrashlyticsController.8 crashlyticsController$80, Boolean boolean0) {
                    }

                    public Task call() throws Exception {

                        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1.1 implements SuccessContinuation {
                            final boolean val$dataCollectionToken;
                            final Executor val$executor;
                            final List val$reports;

                            com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1.1(com.google.firebase.crashlytics.internal.common.CrashlyticsController.8.1 crashlyticsController$8$10, List list0, boolean z, Executor executor0) {
                            }

                            public Task then(AppSettingsData appSettingsData0) throws Exception {
                            }

                            @Override  // com.google.android.gms.tasks.SuccessContinuation
                            public Task then(Object object0) throws Exception {
                                return this.then(((AppSettingsData)object0));
                            }
                        }

                    }

                    @Override
                    public Object call() throws Exception {
                    }
                }

            }

            @Override  // com.google.android.gms.tasks.SuccessContinuation
            public Task then(Object object0) throws Exception {
            }
        }

    }

    private void synthesizeSessionFile(File file0, String s, File[] arr_file, File file1) {
        ClsFileOutputStream clsFileOutputStream0;
        boolean z = file1 != null;
        File file2 = z ? this.getFatalSessionFilesDir() : this.getNonFatalSessionFilesDir();
        if(!file2.exists()) {
            file2.mkdirs();
        }
        CodedOutputStream codedOutputStream0 = null;
        try {
            clsFileOutputStream0 = new ClsFileOutputStream(file2, s);
        }
        catch(Exception exception0) {
            clsFileOutputStream0 = null;
            goto label_27;
        }
        catch(Throwable throwable0) {
            clsFileOutputStream0 = null;
            CommonUtils.flushOrLog(codedOutputStream0, "Error flushing session file stream");
            CommonUtils.closeOrLog(clsFileOutputStream0, "Failed to close CLS file");
            throw throwable0;
        }
        try {
            codedOutputStream0 = CodedOutputStream.newInstance(clsFileOutputStream0);
            Logger.getLogger().d("Collecting SessionStart data for session ID " + s);
            CrashlyticsController.writeToCosFromFile(codedOutputStream0, file0);
            codedOutputStream0.writeUInt64(4, CrashlyticsController.getCurrentTimestampSeconds());
            codedOutputStream0.writeBool(5, z);
            codedOutputStream0.writeUInt32(11, 1);
            codedOutputStream0.writeEnum(12, 3);
            this.writeInitialPartsTo(codedOutputStream0, s);
            CrashlyticsController.writeNonFatalEventsTo(codedOutputStream0, arr_file, s);
            if(z) {
                CrashlyticsController.writeToCosFromFile(codedOutputStream0, file1);
            }
            goto label_35;
        }
        catch(Exception exception0) {
            try {
            label_27:
                Logger.getLogger().e("Failed to write session file for session ID: " + s, exception0);
            }
            catch(Throwable throwable0) {
                CommonUtils.flushOrLog(codedOutputStream0, "Error flushing session file stream");
                CommonUtils.closeOrLog(clsFileOutputStream0, "Failed to close CLS file");
                throw throwable0;
            }
            CommonUtils.flushOrLog(codedOutputStream0, "Error flushing session file stream");
            this.closeWithoutRenamingOrLog(clsFileOutputStream0);
            return;
        }
        catch(Throwable throwable0) {
        }
        CommonUtils.flushOrLog(codedOutputStream0, "Error flushing session file stream");
        CommonUtils.closeOrLog(clsFileOutputStream0, "Failed to close CLS file");
        throw throwable0;
    label_35:
        CommonUtils.flushOrLog(codedOutputStream0, "Error flushing session file stream");
        CommonUtils.closeOrLog(clsFileOutputStream0, "Failed to close CLS file");
    }

    private void trimOpenSessions(int v) {
    }

    private void trimSessionEventFiles(String s, int v) {
    }

    void trimSessionFiles(int v) {
    }

    private Task waitForReportAction() {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.7 implements SuccessContinuation {
            com.google.firebase.crashlytics.internal.common.CrashlyticsController.7(CrashlyticsController crashlyticsController0) {
            }

            @Override  // com.google.android.gms.tasks.SuccessContinuation
            public Task then(Object object0) throws Exception {
            }

            public Task then(Void void0) throws Exception {
            }
        }

    }

    private void writeAppExceptionMarker(long v) {
    }

    private void writeBeginSession(String s, long v) throws Exception {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.17 implements CodedOutputStreamWriteAction {
            final String val$generator;
            final String val$sessionId;
            final long val$startedAtSeconds;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.17(CrashlyticsController crashlyticsController0, String s, String s1, long v) {
            }

            @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsController$CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream0) throws Exception {
                SessionProtobufHelper.writeBeginSession(codedOutputStream0, this.val$sessionId, this.val$generator, this.val$startedAtSeconds);
            }
        }

    }

    private void writeFatal(Thread thread0, Throwable throwable0, long v) {
    }

    private void writeInitialPartsTo(CodedOutputStream codedOutputStream0, String s) throws IOException {
        String[] arr_s = CrashlyticsController.INITIAL_SESSION_PART_TAGS;
        for(int v = 0; v < arr_s.length; ++v) {
            String s1 = arr_s[v];
            File[] arr_file = this.listFilesMatching(new FileNameContainsFilter(s + s1 + ".cls"));
            if(arr_file.length == 0) {
                Logger.getLogger().d("Can\'t find " + s1 + " data for session ID " + s);
            }
            else {
                Logger.getLogger().d("Collecting " + s1 + " data for session ID " + s);
                CrashlyticsController.writeToCosFromFile(codedOutputStream0, arr_file[0]);
            }
        }
    }

    private static void writeNonFatalEventsTo(CodedOutputStream codedOutputStream0, File[] arr_file, String s) {
    }

    void writeNonFatalException(Thread thread0, Throwable throwable0) {
        com.google.firebase.crashlytics.internal.common.CrashlyticsController.11 crashlyticsController$110 = new Runnable(new Date(), throwable0, thread0) {
            final Throwable val$ex;
            final Thread val$thread;
            final Date val$time;

            @Override
            public void run() {
                if(!CrashlyticsController.this.isHandlingException()) {
                    long v = CrashlyticsController.getTimestampSeconds(this.val$time);
                    CrashlyticsController.this.reportingCoordinator.persistNonFatalEvent(this.val$ex, this.val$thread, v);
                    CrashlyticsController.access$2100(CrashlyticsController.this, this.val$thread, this.val$ex, v);
                }
            }
        };
        this.backgroundWorker.submit(crashlyticsController$110);
    }

    private void writeSessionApp(String s) throws Exception {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.18 implements CodedOutputStreamWriteAction {
            final String val$appIdentifier;
            final int val$deliveryMechanism;
            final String val$installUuid;
            final String val$versionCode;
            final String val$versionName;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.18(CrashlyticsController crashlyticsController0, String s, String s1, String s2, String s3, int v) {
            }

            @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsController$CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream0) throws Exception {
            }
        }

    }

    private void writeSessionDevice(String s) throws Exception {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.20 implements CodedOutputStreamWriteAction {
            final int val$arch;
            final int val$availableProcessors;
            final long val$diskSpace;
            final boolean val$isEmulator;
            final String val$manufacturer;
            final String val$model;
            final String val$modelClass;
            final int val$state;
            final long val$totalRam;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.20(CrashlyticsController crashlyticsController0, int v, String s, int v1, long v2, long v3, boolean z, int v4, String s1, String s2) {
            }

            @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsController$CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream0) throws Exception {
            }
        }

    }

    private void writeSessionEvent(CodedOutputStream codedOutputStream0, Thread thread0, Throwable throwable0, long v, String s, boolean z) throws Exception {
        Map map1;
        Thread[] arr_thread1;
        TrimmedThrowableData trimmedThrowableData0 = new TrimmedThrowableData(throwable0, this.stackTraceTrimmingStrategy);
        Context context0 = this.getContext();
        BatteryState batteryState0 = BatteryState.get(context0);
        Float float0 = batteryState0.getBatteryLevel();
        int v1 = batteryState0.getBatteryVelocity();
        boolean z1 = CommonUtils.getProximitySensorEnabled(context0);
        int v2 = context0.getResources().getConfiguration().orientation;
        long v3 = CommonUtils.getTotalRamInBytes() - CommonUtils.calculateFreeRamInBytes(context0);
        long v4 = CommonUtils.calculateUsedDiskSpaceInBytes(Environment.getDataDirectory().getPath());
        ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0 = CommonUtils.getAppProcessInfo("com.dji.industry.pilot", context0);
        LinkedList linkedList0 = new LinkedList();
        StackTraceElement[] arr_stackTraceElement = trimmedThrowableData0.stacktrace;
        String s1 = this.appData.buildId;
        String s2 = this.idManager.getAppIdentifier();
        int v5 = 0;
        if(z) {
            Map map0 = Thread.getAllStackTraces();
            Thread[] arr_thread = new Thread[map0.size()];
            for(Object object0: map0.entrySet()) {
                arr_thread[v5] = (Thread)((Map.Entry)object0).getKey();
                StackTraceElement[] arr_stackTraceElement1 = (StackTraceElement[])((Map.Entry)object0).getValue();
                linkedList0.add(this.stackTraceTrimmingStrategy.getTrimmedStackTrace(arr_stackTraceElement1));
                ++v5;
            }
            arr_thread1 = arr_thread;
        }
        else {
            arr_thread1 = new Thread[0];
        }
        if(CommonUtils.getBooleanResourceValue(context0, "com.crashlytics.CollectCustomKeys", true)) {
            Map map2 = this.userMetadata.getCustomKeys();
            map1 = map2 != null && map2.size() > 1 ? new TreeMap(map2) : map2;
        }
        else {
            map1 = new TreeMap();
        }
        SessionProtobufHelper.writeSessionEvent(codedOutputStream0, v, s, trimmedThrowableData0, thread0, arr_stackTraceElement, arr_thread1, linkedList0, 8, map1, this.logFileManager.getBytesForLog(), activityManager$RunningAppProcessInfo0, v2, s2, s1, float0, v1, z1, v3, v4);
        this.logFileManager.clearLog();
    }

    private void writeSessionOS(String s) throws Exception {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.19 implements CodedOutputStreamWriteAction {
            final boolean val$isRooted;
            final String val$osCodeName;
            final String val$osRelease;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.19(CrashlyticsController crashlyticsController0, String s, String s1, boolean z) {
            }

            @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsController$CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream0) throws Exception {
            }
        }

    }

    private void writeSessionPartFile(String s, String s1, CodedOutputStreamWriteAction crashlyticsController$CodedOutputStreamWriteAction0) throws Exception {
    }

    private void writeSessionPartsToSessionFile(File file0, String s, int v) {
    }

    private void writeSessionUser(String s) throws Exception {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.21 implements CodedOutputStreamWriteAction {
            final UserMetadata val$metadata;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.21(UserMetadata userMetadata0) {
                CrashlyticsController.this = crashlyticsController0;
                this.val$metadata = userMetadata0;
                super();
            }

            @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsController$CodedOutputStreamWriteAction
            public void writeTo(CodedOutputStream codedOutputStream0) throws Exception {
            }
        }

    }

    private static void writeToCosFromFile(CodedOutputStream codedOutputStream0, File file0) throws IOException {
    }

    void writeToLog(long v, String s) {

        class com.google.firebase.crashlytics.internal.common.CrashlyticsController.10 implements Callable {
            final String val$msg;
            final long val$timestamp;

            com.google.firebase.crashlytics.internal.common.CrashlyticsController.10(CrashlyticsController crashlyticsController0, long v, String s) {
            }

            @Override
            public Object call() throws Exception {
                return this.call();
            }

            public Void call() throws Exception {
            }
        }

    }

    class com.google.firebase.crashlytics.internal.common.CrashlyticsController.2 implements FilenameFilter {
        @Override
        public boolean accept(File file0, String s) {
        }
    }


    class com.google.firebase.crashlytics.internal.common.CrashlyticsController.3 implements Comparator {
        public int compare(File file0, File file1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }


    class com.google.firebase.crashlytics.internal.common.CrashlyticsController.4 implements Comparator {
        public int compare(File file0, File file1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.compare(((File)object0), ((File)object1));
        }
    }


    class com.google.firebase.crashlytics.internal.common.CrashlyticsController.1 extends FileNameContainsFilter {
        com.google.firebase.crashlytics.internal.common.CrashlyticsController.1(String s) {
        }

        @Override  // com.google.firebase.crashlytics.internal.common.CrashlyticsController$FileNameContainsFilter
        public boolean accept(File file0, String s) {
        }
    }

}

