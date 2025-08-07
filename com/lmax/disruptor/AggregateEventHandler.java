package com.lmax.disruptor;

public final class AggregateEventHandler implements EventHandler, LifecycleAware {
    private final EventHandler[] eventHandlers;

    public AggregateEventHandler(EventHandler[] arr_eventHandler) {
    }

    @Override  // com.lmax.disruptor.EventHandler
    public void onEvent(Object object0, long v, boolean z) throws Exception {
        EventHandler[] arr_eventHandler = this.eventHandlers;
        for(int v1 = 0; v1 < arr_eventHandler.length; ++v1) {
            arr_eventHandler[v1].onEvent(object0, v, z);
        }
    }

    @Override  // com.lmax.disruptor.LifecycleAware
    public void onShutdown() {
    }

    @Override  // com.lmax.disruptor.LifecycleAware
    public void onStart() {
    }
}

