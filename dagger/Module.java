package dagger;

public @interface Module {
    Class[] includes();

    Class[] subcomponents();
}

