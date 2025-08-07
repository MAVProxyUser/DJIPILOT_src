package dagger;

public @interface Component {
    public @interface Builder {
    }

    public @interface Factory {
    }

    Class[] dependencies();

    Class[] modules();
}

