package kotlin.reflect;

public interface KMutableProperty extends KProperty {
    public interface Setter extends KFunction, Accessor {
    }

    Setter getSetter();
}

