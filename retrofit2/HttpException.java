package retrofit2;

public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient Response response;

    public HttpException(Response response0) {
    }

    public int code() {
    }

    private static String getMessage(Response response0) {
    }

    public String message() {
        return this.message;
    }

    public Response response() {
    }
}

