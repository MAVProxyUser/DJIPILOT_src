package com.google.firebase.crashlytics.internal.model;

final class AutoValue_CrashlyticsReport_CustomAttribute extends CustomAttribute {
    static final class Builder extends com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder {
        private String key;
        private String value;

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$CustomAttribute$Builder
        public CustomAttribute build() {
            String s = this.key == null ? " key" : "";
            if(this.value == null) {
                s = s + " value";
            }
            if(s.isEmpty()) {
                return new AutoValue_CrashlyticsReport_CustomAttribute(this.key, this.value, null);
            }
            throw new IllegalStateException("Missing required properties:" + s);
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$CustomAttribute$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder setKey(String s) {
            if(s != null) {
                this.key = s;
                return this;
            }
            throw new NullPointerException("Null key");
        }

        @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$CustomAttribute$Builder
        public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder setValue(String s) {
            if(s != null) {
                this.value = s;
                return this;
            }
            throw new NullPointerException("Null value");
        }
    }

    private final String key;
    private final String value;

    private AutoValue_CrashlyticsReport_CustomAttribute(String s, String s1) {
    }

    AutoValue_CrashlyticsReport_CustomAttribute(String s, String s1, com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_CustomAttribute.1 autoValue_CrashlyticsReport_CustomAttribute$10) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if((object0 instanceof CustomAttribute)) {
            String s = ((CustomAttribute)object0).getKey();
            if(this.key.equals(s)) {
                String s1 = ((CustomAttribute)object0).getValue();
                return this.value.equals(s1);
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$CustomAttribute
    public String getKey() {
    }

    @Override  // com.google.firebase.crashlytics.internal.model.CrashlyticsReport$CustomAttribute
    public String getValue() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_CustomAttribute.1 {
    }

}

