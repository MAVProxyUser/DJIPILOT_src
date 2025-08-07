package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;

public final class AutoCrashlyticsReportEncoder implements Configurator {
    static final class CrashlyticsReportCustomAttributeEncoder implements ObjectEncoder {
        static final CrashlyticsReportCustomAttributeEncoder INSTANCE;

        static {
            CrashlyticsReportCustomAttributeEncoder.INSTANCE = new CrashlyticsReportCustomAttributeEncoder();
        }

        public void encode(CustomAttribute crashlyticsReport$CustomAttribute0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportEncoder implements ObjectEncoder {
        static final CrashlyticsReportEncoder INSTANCE;

        static {
        }

        public void encode(CrashlyticsReport crashlyticsReport0, ObjectEncoderContext objectEncoderContext0) throws IOException {
            objectEncoderContext0.add("sdkVersion", crashlyticsReport0.getSdkVersion());
            objectEncoderContext0.add("gmpAppId", crashlyticsReport0.getGmpAppId());
            objectEncoderContext0.add("platform", crashlyticsReport0.getPlatform());
            objectEncoderContext0.add("installationUuid", crashlyticsReport0.getInstallationUuid());
            objectEncoderContext0.add("buildVersion", crashlyticsReport0.getBuildVersion());
            objectEncoderContext0.add("displayVersion", crashlyticsReport0.getDisplayVersion());
            objectEncoderContext0.add("session", crashlyticsReport0.getSession());
            objectEncoderContext0.add("ndkPayload", crashlyticsReport0.getNdkPayload());
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
            this.encode(((CrashlyticsReport)object0), ((ObjectEncoderContext)object1));
        }
    }

    static final class CrashlyticsReportFilesPayloadEncoder implements ObjectEncoder {
        static final CrashlyticsReportFilesPayloadEncoder INSTANCE;

        static {
            CrashlyticsReportFilesPayloadEncoder.INSTANCE = new CrashlyticsReportFilesPayloadEncoder();
        }

        public void encode(FilesPayload crashlyticsReport$FilesPayload0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
            this.encode(((FilesPayload)object0), ((ObjectEncoderContext)object1));
        }
    }

    static final class CrashlyticsReportFilesPayloadFileEncoder implements ObjectEncoder {
        static final CrashlyticsReportFilesPayloadFileEncoder INSTANCE;

        static {
        }

        public void encode(File crashlyticsReport$FilesPayload$File0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionApplicationEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionApplicationEncoder INSTANCE;

        static {
        }

        public void encode(Application crashlyticsReport$Session$Application0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
            this.encode(((Application)object0), ((ObjectEncoderContext)object1));
        }
    }

    static final class CrashlyticsReportSessionApplicationOrganizationEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionApplicationOrganizationEncoder INSTANCE;

        static {
        }

        public void encode(Organization crashlyticsReport$Session$Application$Organization0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionDeviceEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionDeviceEncoder INSTANCE;

        static {
        }

        public void encode(Device crashlyticsReport$Session$Device0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEncoder INSTANCE;

        static {
        }

        public void encode(Session crashlyticsReport$Session0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventApplicationEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventApplicationEncoder INSTANCE;

        static {
        }

        public void encode(com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application crashlyticsReport$Session$Event$Application0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder INSTANCE;

        static {
        }

        public void encode(BinaryImage crashlyticsReport$Session$Event$Application$Execution$BinaryImage0, ObjectEncoderContext objectEncoderContext0) throws IOException {
            objectEncoderContext0.add("baseAddress", crashlyticsReport$Session$Event$Application$Execution$BinaryImage0.getBaseAddress());
            objectEncoderContext0.add("size", crashlyticsReport$Session$Event$Application$Execution$BinaryImage0.getSize());
            objectEncoderContext0.add("name", crashlyticsReport$Session$Event$Application$Execution$BinaryImage0.getName());
            objectEncoderContext0.add("uuid", crashlyticsReport$Session$Event$Application$Execution$BinaryImage0.getUuidUtf8Bytes());
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventApplicationExecutionEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventApplicationExecutionEncoder INSTANCE;

        static {
            CrashlyticsReportSessionEventApplicationExecutionEncoder.INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionEncoder();
        }

        public void encode(Execution crashlyticsReport$Session$Event$Application$Execution0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder INSTANCE;

        static {
        }

        public void encode(Exception crashlyticsReport$Session$Event$Application$Execution$Exception0, ObjectEncoderContext objectEncoderContext0) throws IOException {
            objectEncoderContext0.add("type", crashlyticsReport$Session$Event$Application$Execution$Exception0.getType());
            objectEncoderContext0.add("reason", crashlyticsReport$Session$Event$Application$Execution$Exception0.getReason());
            objectEncoderContext0.add("frames", crashlyticsReport$Session$Event$Application$Execution$Exception0.getFrames());
            objectEncoderContext0.add("causedBy", crashlyticsReport$Session$Event$Application$Execution$Exception0.getCausedBy());
            objectEncoderContext0.add("overflowCount", crashlyticsReport$Session$Event$Application$Execution$Exception0.getOverflowCount());
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventApplicationExecutionSignalEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventApplicationExecutionSignalEncoder INSTANCE;

        static {
        }

        public void encode(Signal crashlyticsReport$Session$Event$Application$Execution$Signal0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventApplicationExecutionThreadEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventApplicationExecutionThreadEncoder INSTANCE;

        static {
        }

        public void encode(Thread crashlyticsReport$Session$Event$Application$Execution$Thread0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder INSTANCE;

        static {
            CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder.INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder();
        }

        public void encode(Frame crashlyticsReport$Session$Event$Application$Execution$Thread$Frame0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventDeviceEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventDeviceEncoder INSTANCE;

        static {
            CrashlyticsReportSessionEventDeviceEncoder.INSTANCE = new CrashlyticsReportSessionEventDeviceEncoder();
        }

        public void encode(com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device crashlyticsReport$Session$Event$Device0, ObjectEncoderContext objectEncoderContext0) throws IOException {
            objectEncoderContext0.add("batteryLevel", crashlyticsReport$Session$Event$Device0.getBatteryLevel());
            objectEncoderContext0.add("batteryVelocity", crashlyticsReport$Session$Event$Device0.getBatteryVelocity());
            objectEncoderContext0.add("proximityOn", crashlyticsReport$Session$Event$Device0.isProximityOn());
            objectEncoderContext0.add("orientation", crashlyticsReport$Session$Event$Device0.getOrientation());
            objectEncoderContext0.add("ramUsed", crashlyticsReport$Session$Event$Device0.getRamUsed());
            objectEncoderContext0.add("diskUsed", crashlyticsReport$Session$Event$Device0.getDiskUsed());
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventEncoder INSTANCE;

        static {
        }

        public void encode(Event crashlyticsReport$Session$Event0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionEventLogEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionEventLogEncoder INSTANCE;

        static {
        }

        public void encode(Log crashlyticsReport$Session$Event$Log0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionOperatingSystemEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionOperatingSystemEncoder INSTANCE;

        static {
        }

        public void encode(OperatingSystem crashlyticsReport$Session$OperatingSystem0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class CrashlyticsReportSessionUserEncoder implements ObjectEncoder {
        static final CrashlyticsReportSessionUserEncoder INSTANCE;

        static {
        }

        public void encode(User crashlyticsReport$Session$User0, ObjectEncoderContext objectEncoderContext0) throws IOException {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    public static final int CODEGEN_VERSION;
    public static final Configurator CONFIG;

    static {
        AutoCrashlyticsReportEncoder.CONFIG = new AutoCrashlyticsReportEncoder();
    }

    @Override  // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig0) {
    }
}

