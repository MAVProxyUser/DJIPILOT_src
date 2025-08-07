package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.Base64;
import android.util.JsonReader;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.google.firebase.encoders.DataEncoder;
import java.io.IOException;
import java.io.StringReader;

public class CrashlyticsReportJsonTransform {
    interface ObjectParser {
        Object parse(JsonReader arg1) throws IOException;
    }

    private static final DataEncoder CRASHLYTICS_REPORT_JSON_ENCODER;

    static {
    }

    static Event access$lambda$0(JsonReader jsonReader0) {
        return CrashlyticsReportJsonTransform.parseEvent(jsonReader0);
    }

    static File access$lambda$1(JsonReader jsonReader0) {
    }

    static CustomAttribute access$lambda$2(JsonReader jsonReader0) {
        return CrashlyticsReportJsonTransform.parseCustomAttribute(jsonReader0);
    }

    static Thread access$lambda$3(JsonReader jsonReader0) {
        return CrashlyticsReportJsonTransform.parseEventThread(jsonReader0);
    }

    static BinaryImage access$lambda$4(JsonReader jsonReader0) {
        return CrashlyticsReportJsonTransform.parseEventBinaryImage(jsonReader0);
    }

    static Frame access$lambda$5(JsonReader jsonReader0) {
    }

    static Frame access$lambda$6(JsonReader jsonReader0) {
    }

    public Event eventFromJson(String s) throws IOException {
    }

    public String eventToJson(Event crashlyticsReport$Session$Event0) {
    }

    private static Application parseApp(JsonReader jsonReader0) throws IOException {
    }

    private static ImmutableList parseArray(JsonReader jsonReader0, ObjectParser crashlyticsReportJsonTransform$ObjectParser0) throws IOException {
    }

    private static CustomAttribute parseCustomAttribute(JsonReader jsonReader0) throws IOException {
    }

    private static Device parseDevice(JsonReader jsonReader0) throws IOException {
        Builder crashlyticsReport$Session$Device$Builder0 = Device.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            int v = -1;
            switch(jsonReader0.nextName()) {
                case "arch": {
                    v = 0;
                    break;
                }
                case "cores": {
                    v = 2;
                    break;
                }
                case "diskSpace": {
                    v = 4;
                    break;
                }
                case "manufacturer": {
                    v = 7;
                    break;
                }
                case "model": {
                    v = 1;
                    break;
                }
                case "modelClass": {
                    v = 8;
                    break;
                }
                case "ram": {
                    v = 3;
                    break;
                }
                case "simulator": {
                    v = 5;
                    break;
                }
                case "state": {
                    v = 6;
                }
            }
            switch(v) {
                case 0: {
                    crashlyticsReport$Session$Device$Builder0.setArch(jsonReader0.nextInt());
                    continue;
                }
                case 1: {
                    crashlyticsReport$Session$Device$Builder0.setModel(jsonReader0.nextString());
                    continue;
                }
                case 2: {
                    crashlyticsReport$Session$Device$Builder0.setCores(jsonReader0.nextInt());
                    continue;
                }
                case 3: {
                    crashlyticsReport$Session$Device$Builder0.setRam(jsonReader0.nextLong());
                    continue;
                }
                case 4: {
                    crashlyticsReport$Session$Device$Builder0.setDiskSpace(jsonReader0.nextLong());
                    continue;
                }
                case 5: {
                    crashlyticsReport$Session$Device$Builder0.setSimulator(jsonReader0.nextBoolean());
                    continue;
                }
                case 6: {
                    crashlyticsReport$Session$Device$Builder0.setState(jsonReader0.nextInt());
                    continue;
                }
                case 7: {
                    crashlyticsReport$Session$Device$Builder0.setManufacturer(jsonReader0.nextString());
                    continue;
                }
                case 8: {
                    goto label_43;
                }
            }
            jsonReader0.skipValue();
            continue;
        label_43:
            crashlyticsReport$Session$Device$Builder0.setModelClass(jsonReader0.nextString());
        }
        jsonReader0.endObject();
        return crashlyticsReport$Session$Device$Builder0.build();
    }

    private static Event parseEvent(JsonReader jsonReader0) throws IOException {
    }

    private static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application parseEventApp(JsonReader jsonReader0) throws IOException {
    }

    private static BinaryImage parseEventBinaryImage(JsonReader jsonReader0) throws IOException {
    }

    private static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device parseEventDevice(JsonReader jsonReader0) throws IOException {
    }

    private static Execution parseEventExecution(JsonReader jsonReader0) throws IOException {
    }

    private static Exception parseEventExecutionException(JsonReader jsonReader0) throws IOException {
    }

    private static Frame parseEventFrame(JsonReader jsonReader0) throws IOException {
        com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder crashlyticsReport$Session$Event$Application$Execution$Thread$Frame$Builder0 = Frame.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            int v = -1;
            switch(jsonReader0.nextName()) {
                case "file": {
                    v = 1;
                    break;
                }
                case "importance": {
                    v = 0;
                    break;
                }
                case "offset": {
                    v = 2;
                    break;
                }
                case "pc": {
                    v = 3;
                    break;
                }
                case "symbol": {
                    v = 4;
                }
            }
            switch(v) {
                case 0: {
                    crashlyticsReport$Session$Event$Application$Execution$Thread$Frame$Builder0.setImportance(jsonReader0.nextInt());
                    continue;
                }
                case 1: {
                    crashlyticsReport$Session$Event$Application$Execution$Thread$Frame$Builder0.setFile(jsonReader0.nextString());
                    continue;
                }
                case 2: {
                    crashlyticsReport$Session$Event$Application$Execution$Thread$Frame$Builder0.setOffset(jsonReader0.nextLong());
                    continue;
                }
                case 3: {
                    crashlyticsReport$Session$Event$Application$Execution$Thread$Frame$Builder0.setPc(jsonReader0.nextLong());
                    continue;
                }
                case 4: {
                    goto label_27;
                }
            }
            jsonReader0.skipValue();
            continue;
        label_27:
            crashlyticsReport$Session$Event$Application$Execution$Thread$Frame$Builder0.setSymbol(jsonReader0.nextString());
        }
        jsonReader0.endObject();
        return crashlyticsReport$Session$Event$Application$Execution$Thread$Frame$Builder0.build();
    }

    private static Log parseEventLog(JsonReader jsonReader0) throws IOException {
    }

    private static Signal parseEventSignal(JsonReader jsonReader0) throws IOException {
    }

    private static Thread parseEventThread(JsonReader jsonReader0) throws IOException {
    }

    private static File parseFile(JsonReader jsonReader0) throws IOException {
        com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder crashlyticsReport$FilesPayload$File$Builder0 = File.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            int v = -1;
            switch(jsonReader0.nextName()) {
                case "contents": {
                    v = 1;
                    break;
                }
                case "filename": {
                    v = 0;
                }
            }
            switch(v) {
                case 0: {
                    crashlyticsReport$FilesPayload$File$Builder0.setFilename(jsonReader0.nextString());
                    continue;
                }
                case 1: {
                    goto label_15;
                }
            }
            jsonReader0.skipValue();
            continue;
        label_15:
            crashlyticsReport$FilesPayload$File$Builder0.setContents(Base64.decode(jsonReader0.nextString(), 2));
        }
        jsonReader0.endObject();
        return crashlyticsReport$FilesPayload$File$Builder0.build();
    }

    private static FilesPayload parseNdkPayload(JsonReader jsonReader0) throws IOException {
    }

    private static OperatingSystem parseOs(JsonReader jsonReader0) throws IOException {
        com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder crashlyticsReport$Session$OperatingSystem$Builder0 = OperatingSystem.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            int v = -1;
            switch(jsonReader0.nextName()) {
                case "buildVersion": {
                    v = 2;
                    break;
                }
                case "jailbroken": {
                    v = 3;
                    break;
                }
                case "platform": {
                    v = 0;
                    break;
                }
                case "version": {
                    v = 1;
                }
            }
            switch(v) {
                case 0: {
                    crashlyticsReport$Session$OperatingSystem$Builder0.setPlatform(jsonReader0.nextInt());
                    continue;
                }
                case 1: {
                    crashlyticsReport$Session$OperatingSystem$Builder0.setVersion(jsonReader0.nextString());
                    continue;
                }
                case 2: {
                    crashlyticsReport$Session$OperatingSystem$Builder0.setBuildVersion(jsonReader0.nextString());
                    continue;
                }
                case 3: {
                    goto label_23;
                }
            }
            jsonReader0.skipValue();
            continue;
        label_23:
            crashlyticsReport$Session$OperatingSystem$Builder0.setJailbroken(jsonReader0.nextBoolean());
        }
        jsonReader0.endObject();
        return crashlyticsReport$Session$OperatingSystem$Builder0.build();
    }

    private static CrashlyticsReport parseReport(JsonReader jsonReader0) throws IOException {
    }

    private static Session parseSession(JsonReader jsonReader0) throws IOException {
    }

    private static User parseUser(JsonReader jsonReader0) throws IOException {
    }

    public CrashlyticsReport reportFromJson(String s) throws IOException {
        CrashlyticsReport crashlyticsReport0;
        JsonReader jsonReader0;
        try {
            jsonReader0 = new JsonReader(new StringReader(s));
        }
        catch(IllegalStateException illegalStateException0) {
            throw new IOException(illegalStateException0);
        }
        try {
            crashlyticsReport0 = CrashlyticsReportJsonTransform.parseReport(jsonReader0);
            goto label_6;
        }
        catch(Throwable throwable0) {
        }
        try {
            jsonReader0.close();
        }
        catch(Throwable unused_ex) {
        }
        try {
            throw throwable0;
        label_6:
            jsonReader0.close();
            return crashlyticsReport0;
        }
        catch(IllegalStateException illegalStateException0) {
        }
        throw new IOException(illegalStateException0);
    }

    public String reportToJson(CrashlyticsReport crashlyticsReport0) {
        return CrashlyticsReportJsonTransform.CRASHLYTICS_REPORT_JSON_ENCODER.encode(crashlyticsReport0);
    }
}

