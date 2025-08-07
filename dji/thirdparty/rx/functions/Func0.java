package dji.thirdparty.rx.functions;

import java.util.concurrent.Callable;

public interface Func0 extends Function, Callable {
    @Override
    Object call();
}

