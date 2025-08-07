package kotlin.annotation;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AnnotationTarget extends Enum {
    public static final enum AnnotationTarget ANNOTATION_CLASS;
    public static final enum AnnotationTarget CLASS;
    public static final enum AnnotationTarget CONSTRUCTOR;
    public static final enum AnnotationTarget EXPRESSION;
    public static final enum AnnotationTarget FIELD;
    public static final enum AnnotationTarget FILE;
    public static final enum AnnotationTarget FUNCTION;
    public static final enum AnnotationTarget LOCAL_VARIABLE;
    public static final enum AnnotationTarget PROPERTY;
    public static final enum AnnotationTarget PROPERTY_GETTER;
    public static final enum AnnotationTarget PROPERTY_SETTER;
    public static final enum AnnotationTarget TYPE;
    public static final enum AnnotationTarget TYPEALIAS;
    public static final enum AnnotationTarget TYPE_PARAMETER;
    public static final enum AnnotationTarget VALUE_PARAMETER;
    private static final AnnotationTarget[] nwe;

    static {
    }

    private AnnotationTarget(String s, int v) {
        super(s, v);
    }

    public static AnnotationTarget valueOf(String s) {
        return (AnnotationTarget)Enum.valueOf(AnnotationTarget.class, s);
    }

    public static AnnotationTarget[] values() {
    }
}

