package dji.thirdparty.rx;

public final class Notification {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Kind extends Enum {
        private static final Kind[] $VALUES;
        public static final enum Kind OnCompleted;
        public static final enum Kind OnError;
        public static final enum Kind OnNext;

        static {
        }

        private Kind(String s, int v) {
        }

        public static Kind valueOf(String s) {
        }

        public static Kind[] values() {
        }
    }

    private static final Notification ON_COMPLETED;
    private final Kind kind;
    private final Throwable throwable;
    private final Object value;

    static {
    }

    private Notification(Kind notification$Kind0, Object object0, Throwable throwable0) {
    }

    public void accept(Observer observer0) {
    }

    public static Notification createOnCompleted() {
    }

    public static Notification createOnCompleted(Class class0) {
    }

    public static Notification createOnError(Throwable throwable0) {
    }

    public static Notification createOnNext(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == null) {
            return false;
        }
        if(this == object0) {
            return true;
        }
        if(object0.getClass() != this.getClass()) {
            return false;
        }
        if(((Notification)object0).getKind() != this.getKind()) {
            return false;
        }
        if((this.hasValue()) && !this.getValue().equals(((Notification)object0).getValue())) {
            return false;
        }
        if((this.hasThrowable()) && !this.getThrowable().equals(((Notification)object0).getThrowable())) {
            return false;
        }
        return !this.hasValue() && !this.hasThrowable() && (((Notification)object0).hasValue()) ? false : (this.hasValue()) || (this.hasThrowable()) || !((Notification)object0).hasThrowable();
    }

    public Kind getKind() {
    }

    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public boolean hasThrowable() {
    }

    public boolean hasValue() {
    }

    @Override
    public int hashCode() {
        int v = this.hasValue() ? this.getKind().hashCode() * 0x1F + this.getValue().hashCode() : this.getKind().hashCode();
        return this.hasThrowable() ? v * 0x1F + this.getThrowable().hashCode() : v;
    }

    public boolean isOnCompleted() {
    }

    public boolean isOnError() {
    }

    public boolean isOnNext() {
    }

    @Override
    public String toString() {
    }
}

