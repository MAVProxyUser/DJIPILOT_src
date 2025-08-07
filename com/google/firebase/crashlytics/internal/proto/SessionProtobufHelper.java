package com.google.firebase.crashlytics.internal.proto;

import android.app.ActivityManager.RunningAppProcessInfo;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public class SessionProtobufHelper {
    private static final String SIGNAL_DEFAULT;
    private static final ByteString SIGNAL_DEFAULT_BYTE_STRING;
    private static final ByteString UNITY_PLATFORM_BYTE_STRING;

    static {
    }

    private static int getBinaryImageSize(ByteString byteString0, ByteString byteString1) {
    }

    private static int getEventAppCustomAttributeSize(String s, String s1) {
    }

    private static int getEventAppExecutionExceptionSize(TrimmedThrowableData trimmedThrowableData0, int v, int v1) {
    }

    private static int getEventAppExecutionSignalSize() {
    }

    private static int getEventAppExecutionSize(TrimmedThrowableData trimmedThrowableData0, Thread thread0, StackTraceElement[] arr_stackTraceElement, Thread[] arr_thread, List list0, int v, ByteString byteString0, ByteString byteString1) {
    }

    private static int getEventAppSize(TrimmedThrowableData trimmedThrowableData0, Thread thread0, StackTraceElement[] arr_stackTraceElement, Thread[] arr_thread, List list0, int v, ByteString byteString0, ByteString byteString1, Map map0, ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0, int v1) {
    }

    private static int getEventDeviceSize(Float float0, int v, boolean z, int v1, long v2, long v3) {
    }

    private static int getEventLogSize(ByteString byteString0) {
    }

    private static int getFrameSize(StackTraceElement stackTraceElement0, boolean z) {
    }

    private static int getSessionAppSize(ByteString byteString0, ByteString byteString1, ByteString byteString2, ByteString byteString3, int v, ByteString byteString4) {
    }

    private static int getSessionDeviceSize(int v, ByteString byteString0, int v1, long v2, long v3, boolean z, int v4, ByteString byteString1, ByteString byteString2) {
        int v5 = 0;
        int v6 = CodedOutputStream.computeEnumSize(3, v) + (byteString0 == null ? 0 : CodedOutputStream.computeBytesSize(4, byteString0)) + CodedOutputStream.computeUInt32Size(5, v1) + CodedOutputStream.computeUInt64Size(6, v2) + CodedOutputStream.computeUInt64Size(7, v3) + CodedOutputStream.computeBoolSize(10, z) + CodedOutputStream.computeUInt32Size(12, v4);
        int v7 = byteString1 == null ? 0 : CodedOutputStream.computeBytesSize(13, byteString1);
        if(byteString2 != null) {
            v5 = CodedOutputStream.computeBytesSize(14, byteString2);
        }
        return v6 + v7 + v5;
    }

    private static int getSessionEventSize(long v, String s, TrimmedThrowableData trimmedThrowableData0, Thread thread0, StackTraceElement[] arr_stackTraceElement, Thread[] arr_thread, List list0, int v1, Map map0, ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0, int v2, ByteString byteString0, ByteString byteString1, Float float0, int v3, boolean z, long v4, long v5, ByteString byteString2) {
    }

    private static int getSessionOSSize(ByteString byteString0, ByteString byteString1, boolean z) {
        return 2 + CodedOutputStream.computeBytesSize(2, byteString0) + CodedOutputStream.computeBytesSize(3, byteString1) + CodedOutputStream.computeBoolSize(4, z);
    }

    private static int getThreadSize(Thread thread0, StackTraceElement[] arr_stackTraceElement, int v, boolean z) {
    }

    private static ByteString stringToByteString(String s) {
    }

    public static void writeBeginSession(CodedOutputStream codedOutputStream0, String s, String s1, long v) throws Exception {
    }

    private static void writeFrame(CodedOutputStream codedOutputStream0, int v, StackTraceElement stackTraceElement0, boolean z) throws Exception {
        codedOutputStream0.writeTag(v, 2);
        codedOutputStream0.writeRawVarint32(SessionProtobufHelper.getFrameSize(stackTraceElement0, z));
        if(stackTraceElement0.isNativeMethod()) {
            codedOutputStream0.writeUInt64(1, ((long)Math.max(stackTraceElement0.getLineNumber(), 0)));
        }
        else {
            codedOutputStream0.writeUInt64(1, 0L);
        }
        codedOutputStream0.writeBytes(2, ByteString.copyFromUtf8((stackTraceElement0.getClassName() + "." + stackTraceElement0.getMethodName())));
        if(stackTraceElement0.getFileName() != null) {
            codedOutputStream0.writeBytes(3, ByteString.copyFromUtf8(stackTraceElement0.getFileName()));
        }
        int v1 = 4;
        if(!stackTraceElement0.isNativeMethod() && stackTraceElement0.getLineNumber() > 0) {
            codedOutputStream0.writeUInt64(4, ((long)stackTraceElement0.getLineNumber()));
        }
        if(!z) {
            v1 = 0;
        }
        codedOutputStream0.writeUInt32(5, v1);
    }

    public static void writeSessionApp(CodedOutputStream codedOutputStream0, String s, String s1, String s2, String s3, int v, String s4) throws Exception {
        ByteString byteString0 = ByteString.copyFromUtf8(s);
        ByteString byteString1 = ByteString.copyFromUtf8(s1);
        ByteString byteString2 = ByteString.copyFromUtf8(s2);
        ByteString byteString3 = ByteString.copyFromUtf8(s3);
        ByteString byteString4 = s4 == null ? null : ByteString.copyFromUtf8(s4);
        codedOutputStream0.writeTag(7, 2);
        codedOutputStream0.writeRawVarint32(SessionProtobufHelper.getSessionAppSize(byteString0, byteString1, byteString2, byteString3, v, byteString4));
        codedOutputStream0.writeBytes(1, byteString0);
        codedOutputStream0.writeBytes(2, byteString1);
        codedOutputStream0.writeBytes(3, byteString2);
        codedOutputStream0.writeBytes(6, byteString3);
        if(byteString4 != null) {
            codedOutputStream0.writeBytes(8, SessionProtobufHelper.UNITY_PLATFORM_BYTE_STRING);
            codedOutputStream0.writeBytes(9, byteString4);
        }
        codedOutputStream0.writeEnum(10, v);
    }

    public static void writeSessionAppClsId(CodedOutputStream codedOutputStream0, String s) throws Exception {
    }

    public static void writeSessionDevice(CodedOutputStream codedOutputStream0, int v, String s, int v1, long v2, long v3, boolean z, int v4, String s1, String s2) throws Exception {
    }

    public static void writeSessionEvent(CodedOutputStream codedOutputStream0, long v, String s, TrimmedThrowableData trimmedThrowableData0, Thread thread0, StackTraceElement[] arr_stackTraceElement, Thread[] arr_thread, List list0, int v1, Map map0, byte[] arr_b, ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0, int v2, String s1, String s2, Float float0, int v3, boolean z, long v4, long v5) throws Exception {
    }

    private static void writeSessionEventApp(CodedOutputStream codedOutputStream0, TrimmedThrowableData trimmedThrowableData0, Thread thread0, StackTraceElement[] arr_stackTraceElement, Thread[] arr_thread, List list0, int v, ByteString byteString0, ByteString byteString1, Map map0, ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0, int v1) throws Exception {
        codedOutputStream0.writeTag(3, 2);
        codedOutputStream0.writeRawVarint32(SessionProtobufHelper.getEventAppSize(trimmedThrowableData0, thread0, arr_stackTraceElement, arr_thread, list0, v, byteString0, byteString1, map0, activityManager$RunningAppProcessInfo0, v1));
        SessionProtobufHelper.writeSessionEventAppExecution(codedOutputStream0, trimmedThrowableData0, thread0, arr_stackTraceElement, arr_thread, list0, v, byteString0, byteString1);
        if(map0 != null && !map0.isEmpty()) {
            SessionProtobufHelper.writeSessionEventAppCustomAttributes(codedOutputStream0, map0);
        }
        if(activityManager$RunningAppProcessInfo0 != null) {
            codedOutputStream0.writeBool(3, activityManager$RunningAppProcessInfo0.importance != 100);
        }
        codedOutputStream0.writeUInt32(4, v1);
    }

    private static void writeSessionEventAppCustomAttributes(CodedOutputStream codedOutputStream0, Map map0) throws Exception {
        for(Object object0: map0.entrySet()) {
            codedOutputStream0.writeTag(2, 2);
            codedOutputStream0.writeRawVarint32(SessionProtobufHelper.getEventAppCustomAttributeSize(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue())));
            codedOutputStream0.writeBytes(1, ByteString.copyFromUtf8(((String)((Map.Entry)object0).getKey())));
            String s = (String)((Map.Entry)object0).getValue();
            if(s == null) {
                s = "";
            }
            codedOutputStream0.writeBytes(2, ByteString.copyFromUtf8(s));
        }
    }

    private static void writeSessionEventAppExecution(CodedOutputStream codedOutputStream0, TrimmedThrowableData trimmedThrowableData0, Thread thread0, StackTraceElement[] arr_stackTraceElement, Thread[] arr_thread, List list0, int v, ByteString byteString0, ByteString byteString1) throws Exception {
    }

    private static void writeSessionEventAppExecutionException(CodedOutputStream codedOutputStream0, TrimmedThrowableData trimmedThrowableData0, int v, int v1, int v2) throws Exception {
    }

    private static void writeSessionEventDevice(CodedOutputStream codedOutputStream0, Float float0, int v, boolean z, int v1, long v2, long v3) throws Exception {
    }

    private static void writeSessionEventLog(CodedOutputStream codedOutputStream0, ByteString byteString0) throws Exception {
        if(byteString0 != null) {
            codedOutputStream0.writeTag(6, 2);
            codedOutputStream0.writeRawVarint32(SessionProtobufHelper.getEventLogSize(byteString0));
            codedOutputStream0.writeBytes(1, byteString0);
        }
    }

    public static void writeSessionOS(CodedOutputStream codedOutputStream0, String s, String s1, boolean z) throws Exception {
    }

    public static void writeSessionUser(CodedOutputStream codedOutputStream0, String s, String s1, String s2) throws Exception {
    }

    private static void writeThread(CodedOutputStream codedOutputStream0, Thread thread0, StackTraceElement[] arr_stackTraceElement, int v, boolean z) throws Exception {
        codedOutputStream0.writeTag(1, 2);
        codedOutputStream0.writeRawVarint32(SessionProtobufHelper.getThreadSize(thread0, arr_stackTraceElement, v, z));
        codedOutputStream0.writeBytes(1, ByteString.copyFromUtf8(thread0.getName()));
        codedOutputStream0.writeUInt32(2, v);
        for(int v1 = 0; v1 < arr_stackTraceElement.length; ++v1) {
            SessionProtobufHelper.writeFrame(codedOutputStream0, 3, arr_stackTraceElement[v1], z);
        }
    }
}

