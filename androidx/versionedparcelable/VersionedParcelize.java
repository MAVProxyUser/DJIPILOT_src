package androidx.versionedparcelable;

public @interface VersionedParcelize {
    boolean allowSerialization();

    int[] deprecatedIds();

    Class factory();

    boolean ignoreParcelables();

    boolean isCustom();

    String jetifyAs();
}

