package dji.thirdparty.retrofit2.http;

public @interface HTTP {
    boolean hasBody();

    String method();

    String path();
}

