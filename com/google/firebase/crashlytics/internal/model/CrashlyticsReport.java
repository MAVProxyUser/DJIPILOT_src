package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.encoders.annotations.Encodable.Field;
import java.nio.charset.Charset;

public abstract class CrashlyticsReport {
    public @interface Architecture {
        public static final int ARM64;
        public static final int ARMV6;
        public static final int ARMV7;
        public static final int UNKNOWN;
        public static final int X86_32;
        public static final int X86_64;

    }

    public static abstract class Builder {
        public abstract CrashlyticsReport build();

        public abstract Builder setBuildVersion(String arg1);

        public abstract Builder setDisplayVersion(String arg1);

        public abstract Builder setGmpAppId(String arg1);

        public abstract Builder setInstallationUuid(String arg1);

        public abstract Builder setNdkPayload(FilesPayload arg1);

        public abstract Builder setPlatform(int arg1);

        public abstract Builder setSdkVersion(String arg1);

        public abstract Builder setSession(Session arg1);
    }

    public static abstract class CustomAttribute {
        public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder {
            public abstract CustomAttribute build();

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder setKey(String arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder setValue(String arg1);
        }

        public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder builder() {
        }

        public abstract String getKey();

        public abstract String getValue();
    }

    public static abstract class FilesPayload {
        public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder {
            public abstract FilesPayload build();

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder setFiles(ImmutableList arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder setOrgId(String arg1);
        }

        public static abstract class File {
            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder {
                public abstract File build();

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder setContents(byte[] arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder setFilename(String arg1);
            }

            public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder builder() {
            }

            public abstract byte[] getContents();

            public abstract String getFilename();
        }

        public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder builder() {
        }

        public abstract ImmutableList getFiles();

        public abstract String getOrgId();

        abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder toBuilder();
    }

    public static abstract class Session {
        public static abstract class Application {
            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder {
                public abstract Application build();

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setDisplayVersion(String arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setIdentifier(String arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setInstallationUuid(String arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setOrganization(Organization arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder setVersion(String arg1);
            }

            public static abstract class Organization {
                public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder {
                    public abstract Organization build();

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder setClsId(String arg1);
                }

                public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder builder() {
                }

                public abstract String getClsId();

                protected abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization.Builder toBuilder();
            }

            public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder builder() {
            }

            public abstract String getDisplayVersion();

            public abstract String getIdentifier();

            public abstract String getInstallationUuid();

            public abstract Organization getOrganization();

            public abstract String getVersion();

            protected abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder toBuilder();

            Application withOrganizationId(String s) {
            }
        }

        public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder {
            public abstract Session build();

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setApp(Application arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setCrashed(boolean arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setDevice(Device arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setEndedAt(Long arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setEvents(ImmutableList arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setGenerator(String arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setGeneratorType(int arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setIdentifier(String arg1);

            public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setIdentifierFromUtf8Bytes(byte[] arr_b) {
                return this.setIdentifier(new String(arr_b, CrashlyticsReport.access$000()));
            }

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setOs(OperatingSystem arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setStartedAt(long arg1);

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder setUser(User arg1);
        }

        public static abstract class Device {
            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder {
                public abstract Device build();

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setArch(int arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setCores(int arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setDiskSpace(long arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setManufacturer(String arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setModel(String arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setModelClass(String arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setRam(long arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setSimulator(boolean arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder setState(int arg1);
            }

            public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder builder() {
                return new com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Device.Builder();
            }

            public abstract int getArch();

            public abstract int getCores();

            public abstract long getDiskSpace();

            public abstract String getManufacturer();

            public abstract String getModel();

            public abstract String getModelClass();

            public abstract long getRam();

            public abstract int getState();

            public abstract boolean isSimulator();
        }

        public static abstract class Event {
            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application {
                public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder {
                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application build();

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder setBackground(Boolean arg1);

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder setCustomAttributes(ImmutableList arg1);

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder setExecution(Execution arg1);

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder setUiOrientation(int arg1);
                }

                public static abstract class Execution {
                    public static abstract class BinaryImage {
                        public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder {
                            public abstract BinaryImage build();

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder setBaseAddress(long arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder setName(String arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder setSize(long arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder setUuid(String arg1);

                            public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder setUuidFromUtf8Bytes(byte[] arr_b) {
                                return this.setUuid(new String(arr_b, CrashlyticsReport.access$000()));
                            }
                        }

                        public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder builder() {
                        }

                        public abstract long getBaseAddress();

                        public abstract String getName();

                        public abstract long getSize();

                        public abstract String getUuid();

                        public byte[] getUuidUtf8Bytes() {
                        }
                    }

                    public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder {
                        public abstract Execution build();

                        public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder setBinaries(ImmutableList arg1);

                        public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder setException(Exception arg1);

                        public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder setSignal(Signal arg1);

                        public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder setThreads(ImmutableList arg1);
                    }

                    public static abstract class Exception {
                        public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder {
                            public abstract Exception build();

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setCausedBy(Exception arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setFrames(ImmutableList arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setOverflowCount(int arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setReason(String arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setType(String arg1);
                        }

                        public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder builder() {
                        }

                        public abstract Exception getCausedBy();

                        public abstract ImmutableList getFrames();

                        public abstract int getOverflowCount();

                        public abstract String getReason();

                        public abstract String getType();
                    }

                    public static abstract class Signal {
                        public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder {
                            public abstract Signal build();

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder setAddress(long arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder setCode(String arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder setName(String arg1);
                        }

                        public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder builder() {
                        }

                        public abstract long getAddress();

                        public abstract String getCode();

                        public abstract String getName();
                    }

                    public static abstract class Thread {
                        public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder {
                            public abstract Thread build();

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder setFrames(ImmutableList arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder setImportance(int arg1);

                            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder setName(String arg1);
                        }

                        public static abstract class Frame {
                            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder {
                                public abstract Frame build();

                                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setFile(String arg1);

                                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setImportance(int arg1);

                                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setOffset(long arg1);

                                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setPc(long arg1);

                                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setSymbol(String arg1);
                            }

                            public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder builder() {
                                return new com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.Builder();
                            }

                            public abstract String getFile();

                            public abstract int getImportance();

                            public abstract long getOffset();

                            public abstract long getPc();

                            public abstract String getSymbol();
                        }

                        public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder builder() {
                            return new com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.Builder();
                        }

                        public abstract ImmutableList getFrames();

                        public abstract int getImportance();

                        public abstract String getName();
                    }

                    public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder builder() {
                    }

                    public abstract ImmutableList getBinaries();

                    public abstract Exception getException();

                    public abstract Signal getSignal();

                    public abstract ImmutableList getThreads();
                }

                public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder builder() {
                }

                public abstract Boolean getBackground();

                public abstract ImmutableList getCustomAttributes();

                public abstract Execution getExecution();

                public abstract int getUiOrientation();

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder toBuilder();
            }

            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder {
                public abstract Event build();

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setApp(com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setDevice(com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setLog(Log arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setTimestamp(long arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder setType(String arg1);
            }

            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device {
                public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder {
                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device build();

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setBatteryLevel(Double arg1);

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setBatteryVelocity(int arg1);

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setDiskUsed(long arg1);

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setOrientation(int arg1);

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setProximityOn(boolean arg1);

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder setRamUsed(long arg1);
                }

                public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder builder() {
                }

                public abstract Double getBatteryLevel();

                public abstract int getBatteryVelocity();

                public abstract long getDiskUsed();

                public abstract int getOrientation();

                public abstract long getRamUsed();

                public abstract boolean isProximityOn();
            }

            public static abstract class Log {
                public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder {
                    public abstract Log build();

                    public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder setContent(String arg1);
                }

                public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder builder() {
                }

                public abstract String getContent();
            }

            public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder builder() {
            }

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application getApp();

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device getDevice();

            public abstract Log getLog();

            public abstract long getTimestamp();

            public abstract String getType();

            public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder toBuilder();
        }

        public static abstract class OperatingSystem {
            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder {
                public abstract OperatingSystem build();

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder setBuildVersion(String arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder setJailbroken(boolean arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder setPlatform(int arg1);

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder setVersion(String arg1);
            }

            public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder builder() {
            }

            public abstract String getBuildVersion();

            public abstract int getPlatform();

            public abstract String getVersion();

            public abstract boolean isJailbroken();
        }

        public static abstract class User {
            public static abstract class com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder {
                public abstract User build();

                public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder setIdentifier(String arg1);
            }

            public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder builder() {
            }

            public abstract String getIdentifier();
        }

        public static com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder builder() {
            return new com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session.Builder().setCrashed(false);
        }

        public abstract Application getApp();

        public abstract Device getDevice();

        public abstract Long getEndedAt();

        public abstract ImmutableList getEvents();

        public abstract String getGenerator();

        public abstract int getGeneratorType();

        public abstract String getIdentifier();

        @Field(name = "identifier")
        public byte[] getIdentifierUtf8Bytes() {
            return this.getIdentifier().getBytes(CrashlyticsReport.access$000());
        }

        public abstract OperatingSystem getOs();

        public abstract long getStartedAt();

        public abstract User getUser();

        public abstract boolean isCrashed();

        public abstract com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder toBuilder();

        Session withEvents(ImmutableList immutableList0) {
        }

        Session withOrganizationId(String s) {
            Application crashlyticsReport$Session$Application0 = this.getApp().withOrganizationId(s);
            return this.toBuilder().setApp(crashlyticsReport$Session$Application0).build();
        }

        Session withSessionEndFields(long v, boolean z, String s) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type INCOMPLETE;
        public static final enum Type JAVA;
        public static final enum Type NATIVE;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private static final Charset UTF_8;

    static {
    }

    static Charset access$000() {
        return CrashlyticsReport.UTF_8;
    }

    public static Builder builder() {
    }

    public abstract String getBuildVersion();

    public abstract String getDisplayVersion();

    public abstract String getGmpAppId();

    public abstract String getInstallationUuid();

    public abstract FilesPayload getNdkPayload();

    public abstract int getPlatform();

    public abstract String getSdkVersion();

    public abstract Session getSession();

    public Type getType() {
    }

    protected abstract Builder toBuilder();

    public CrashlyticsReport withEvents(ImmutableList immutableList0) {
    }

    public CrashlyticsReport withNdkPayload(FilesPayload crashlyticsReport$FilesPayload0) {
    }

    public CrashlyticsReport withOrganizationId(String s) {
    }

    public CrashlyticsReport withSessionEndFields(long v, boolean z, String s) {
    }
}

