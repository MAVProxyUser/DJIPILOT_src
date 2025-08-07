package dji.thirdparty.retrofit2.adapter.rxjava2;

import dji.thirdparty.retrofit2.Response;

public final class Result {
    private final Throwable error;
    private final Response response;

    private Result(Response response0, Throwable throwable0) {
    }

    public static Result error(Throwable throwable0) {
    }

    public Throwable error() {
        return this.error;
    }

    public boolean isError() {
    }

    public static Result response(Response response0) {
    }

    public Response response() {
    }
}

