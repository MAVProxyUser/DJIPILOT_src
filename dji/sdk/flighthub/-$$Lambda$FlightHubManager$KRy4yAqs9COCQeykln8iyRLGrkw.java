package dji.sdk.flighthub;

import dji.internal.flighthub.FlightHubService;
import dji.thirdparty.io.reactivex.functions.Function;
import java.util.Map;

public final class -..Lambda.FlightHubManager.KRy4yAqs9COCQeykln8iyRLGrkw implements Function {
    private final Map f$0;

    public -..Lambda.FlightHubManager.KRy4yAqs9COCQeykln8iyRLGrkw(Map map0) {
        this.f$0 = map0;
    }

    @Override  // dji.thirdparty.io.reactivex.functions.Function
    public final Object apply(Object object0) {
        return FlightHubManager.lambda$KRy4yAqs9COCQeykln8iyRLGrkw(this.f$0, ((FlightHubService)object0));
    }
}

