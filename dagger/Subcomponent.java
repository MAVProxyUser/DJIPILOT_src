package dagger;

public @interface Subcomponent {
    public @interface Builder {
    }

    public @interface Factory {
    }

    Class[] modules();
}

