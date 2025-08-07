package dji.thirdparty.io.reactivex.internal.fuseable;

import dji.thirdparty.org.reactivestreams.Publisher;

public interface HasUpstreamPublisher {
    Publisher source();
}

