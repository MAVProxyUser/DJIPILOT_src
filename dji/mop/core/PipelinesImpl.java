package dji.mop.core;

import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.mop.common.Pipeline;
import dji.mop.common.PipelineDeviceType;
import dji.mop.common.PipelineError;
import dji.mop.common.Pipelines;
import dji.mop.common.TransmissionControlType;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.util.Map;

public class PipelinesImpl implements Pipelines {
    private Map cache;
    private PipelineDeviceType ltq;

    public PipelinesImpl(PipelineDeviceType pipelineDeviceType0) {
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PipelinesImpl pipelinesImpl0) {
    }

    @Override  // dji.mop.common.Pipelines
    public void connect(int v, TransmissionControlType transmissionControlType0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.mop.core.PipelinesImpl.1 implements Action1 {
            final PipelinesImpl ltr;
            final CompletionCallback val$callback;
            final int val$id;

            dji.mop.core.PipelinesImpl.1(PipelinesImpl pipelinesImpl0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PipelineBase pipelineBase0) {
                int v = pipelineBase0.dKi();
                if(v == 0) {
                    PipelinesImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ltr).put(Integer.valueOf(this.val$id), pipelineBase0);
                }
                PipelineError.callback(v, this.val$callback);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public void destroy() {
    }

    @Override  // dji.mop.common.Pipelines
    public void disconnect(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        dji.mop.core.PipelinesImpl.4 pipelinesImpl$40 = new Func1(v) {
            final PipelinesImpl ltr;
            final int val$id;

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }

            public Boolean o(Integer integer0) {
            }
        };
        dji.mop.core.PipelinesImpl.3 pipelinesImpl$30 = new Func1(v) {
            final PipelinesImpl ltr;
            final int val$id;

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }

            public PipelineBase n(Integer integer0) {
                return (PipelineBase)PipelinesImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ltr).get(Integer.valueOf(this.val$id));
            }
        };
        dji.mop.core.PipelinesImpl.2 pipelinesImpl$20 = new Action1(v, commonCallbacks$CompletionCallback0) {
            final PipelinesImpl ltr;
            final CompletionCallback val$callback;
            final int val$id;

            {
                PipelinesImpl.this = pipelinesImpl0;
                this.val$id = v;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PipelineBase pipelineBase0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        };
        Observable.just(Integer.valueOf(v)).onBackpressureBuffer().filter(pipelinesImpl$40).map(pipelinesImpl$30).observeOn(Schedulers.computation()).subscribe(pipelinesImpl$20);
    }

    @Override  // dji.mop.common.Pipelines
    public Pipeline getPipeline(int v) {
    }

    @Override  // dji.mop.common.Pipelines
    public Map getPipelines() {
    }
}

