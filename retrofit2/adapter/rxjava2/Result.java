package retrofit2.adapter.rxjava2;

import retrofit2.Response;

public final class Result {
    private final Throwable error;
    private final Response response;

    private Result(Response response0, Throwable throwable0) {
    }

    public static Result error(Throwable throwable0) {
        if(throwable0 != null) {
            return new Result(null, throwable0);
        }
        throw new NullPointerException("error == null");
    }

    public Throwable error() {
    }

    public boolean isError() {
        return this.error != null;
    }

    public static Result response(Response response0) {
    }

    public Response response() {
    }
}

