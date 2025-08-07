package com.google.firebase.crashlytics.internal.persistence;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

public class CrashlyticsReportPersistence {
    private static final String EVENT_COUNTER_FORMAT;
    private static final int EVENT_COUNTER_WIDTH;
    private static final FilenameFilter EVENT_FILE_FILTER;
    private static final String EVENT_FILE_NAME_PREFIX;
    private static final int EVENT_NAME_LENGTH;
    private static final Comparator LATEST_SESSION_ID_FIRST_COMPARATOR;
    private static final int MAX_OPEN_SESSIONS;
    private static final String NATIVE_REPORTS_DIRECTORY;
    private static final String NORMAL_EVENT_SUFFIX;
    private static final String OPEN_SESSIONS_DIRECTORY_NAME;
    private static final String PRIORITY_EVENT_SUFFIX;
    private static final String PRIORITY_REPORTS_DIRECTORY;
    private static final String REPORTS_DIRECTORY;
    private static final String REPORT_FILE_NAME;
    private static final CrashlyticsReportJsonTransform TRANSFORM;
    private static final String USER_FILE_NAME;
    private static final Charset UTF_8;
    private static final String WORKING_DIRECTORY_NAME;
    private final AtomicInteger eventCounter;
    private final File nativeReportsDirectory;
    private final File openSessionsDirectory;
    private final File priorityReportsDirectory;
    private final File reportsDirectory;
    private final SettingsDataProvider settingsDataProvider;

    static {
    }

    public CrashlyticsReportPersistence(File file0, SettingsDataProvider settingsDataProvider0) {
    }

    static boolean access$lambda$0(File file0, String s) {
        return CrashlyticsReportPersistence.isNormalPriorityEventFile(file0, s);
    }

    static int access$lambda$1(File file0, File file1) {
    }

    private List capAndGetOpenSessions(String s) {
    }

    private static int capFilesCount(List list0, int v) {
    }

    private void capFinalizedReports() {
    }

    private static List combineReportFiles(List[] arr_list) {
    }

    public void deleteAllReports() {
        for(Object object0: this.getAllFinalizedReportFiles()) {
            ((File)object0).delete();
        }
    }

    public void deleteFinalizedReport(String s) {
    }

    public void finalizeReports(String s, long v) {
        for(Object object0: this.capAndGetOpenSessions(s)) {
            this.synthesizeReport(((File)object0), v);
            CrashlyticsReportPersistence.recursiveDelete(((File)object0));
        }
        this.capFinalizedReports();
    }

    public void finalizeSessionWithNativeEvent(String s, FilesPayload crashlyticsReport$FilesPayload0) {
    }

    private static String generateEventFilename(int v, boolean z) {
        String s = String.format(Locale.US, "%010d", v);
        return z ? "event" + s + "_" : "event" + s + "";
    }

    private static List getAllFilesInDirectory(File file0) {
    }

    private List getAllFinalizedReportFiles() {
    }

    private static String getEventNameWithoutPriority(String s) {
        return s.substring(0, CrashlyticsReportPersistence.EVENT_NAME_LENGTH);
    }

    private static List getFilesInDirectory(File file0, FileFilter fileFilter0) {
    }

    private static List getFilesInDirectory(File file0, FilenameFilter filenameFilter0) {
    }

    private File getSessionDirectoryById(String s) {
    }

    private static boolean isHighPriorityEventFile(String s) {
    }

    private static boolean isNormalPriorityEventFile(File file0, String s) {
    }

    static boolean lambda$capAndGetOpenSessions$3(String s, File file0) {
    }

    static boolean lambda$deleteFinalizedReport$2(String s, File file0, String s1) {
        return s1.startsWith(s);
    }

    static int lambda$static$0(File file0, File file1) {
        return file1.getName().compareTo(file0.getName());
    }

    static boolean lambda$static$1(File file0, String s) {
    }

    public List loadFinalizedReports() {
    }

    private static boolean makeDirectory(File file0) {
    }

    private static int oldestEventFileFirst(File file0, File file1) {
    }

    public void persistEvent(Event crashlyticsReport$Session$Event0, String s) {
        this.persistEvent(crashlyticsReport$Session$Event0, s, false);
    }

    public void persistEvent(Event crashlyticsReport$Session$Event0, String s, boolean z) {
    }

    public void persistReport(CrashlyticsReport crashlyticsReport0) {
    }

    public void persistUserIdForSession(String s, String s1) {
    }

    private static File prepareDirectory(File file0) throws IOException {
    }

    private static String readTextFile(File file0) throws IOException {
        byte[] arr_b1;
        byte[] arr_b = new byte[0x2000];
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        FileInputStream fileInputStream0 = new FileInputStream(file0);
        try {
            while(true) {
                int v = fileInputStream0.read(arr_b);
                if(v <= 0) {
                    break;
                }
                byteArrayOutputStream0.write(arr_b, 0, v);
            }
            arr_b1 = byteArrayOutputStream0.toByteArray();
        }
        catch(Throwable throwable0) {
            try {
                fileInputStream0.close();
            }
            catch(Throwable unused_ex) {
            }
            throw throwable0;
        }
        fileInputStream0.close();
        return new String(arr_b1, CrashlyticsReportPersistence.UTF_8);
    }

    private static void recursiveDelete(File file0) {
    }

    private static List sortAndCombineReportFiles(List[] arr_list) {
    }

    private static void synthesizeNativeReportFile(File file0, File file1, FilesPayload crashlyticsReport$FilesPayload0, String s) {
    }

    private void synthesizeReport(File file0, long v) {
    }

    private static void synthesizeReportFile(File file0, File file1, List list0, long v, boolean z, String s) {
    }

    private static int trimEvents(File file0, int v) {
        List list0 = CrashlyticsReportPersistence.getFilesInDirectory(file0, CrashlyticsReportPersistence..Lambda.3.lambdaFactory$());
        Collections.sort(list0, CrashlyticsReportPersistence..Lambda.4.lambdaFactory$());
        return CrashlyticsReportPersistence.capFilesCount(list0, v);
    }

    private static void writeTextFile(File file0, String s) throws IOException {
    }
}

