package dji.thirdparty.retrofit2;

public class HttpException extends Exception {
    private final int code;
    private final String message;
    private final transient Response response;

    public HttpException(Response response0) {
        super(HttpException.getMessage(response0));
        this.code = response0.code();
        this.message = response0.message();
        this.response = response0;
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

