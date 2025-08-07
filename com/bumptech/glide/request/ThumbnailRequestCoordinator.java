package com.bumptech.glide.request;

public class ThumbnailRequestCoordinator implements Request, RequestCoordinator {
    private Request bBb;
    private Request bBc;
    private RequestCoordinator bBd;

    public ThumbnailRequestCoordinator() {
    }

    public ThumbnailRequestCoordinator(RequestCoordinator requestCoordinator0) {
    }

    private boolean DB() {
        return this.bBd == null || (this.bBd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this));
    }

    private boolean DC() {
    }

    private boolean DD() {
        return this.bBd != null && (this.bBd.Dz());
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean Dr() {
    }

    @Override  // com.bumptech.glide.request.RequestCoordinator
    public boolean Dz() {
    }

    @Override  // com.bumptech.glide.request.RequestCoordinator
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Request request0) {
    }

    @Override  // com.bumptech.glide.request.RequestCoordinator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Request request0) {
        return (this.DC()) && (request0.equals(this.bBb)) && !this.Dz();
    }

    @Override  // com.bumptech.glide.request.RequestCoordinator
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Request request0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Request request0, Request request1) {
    }

    @Override  // com.bumptech.glide.request.Request
    public void begin() {
    }

    @Override  // com.bumptech.glide.request.Request
    public void clear() {
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isCancelled() {
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isComplete() {
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isFailed() {
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isPaused() {
        return this.bBb.isPaused();
    }

    @Override  // com.bumptech.glide.request.Request
    public boolean isRunning() {
        return this.bBb.isRunning();
    }

    @Override  // com.bumptech.glide.request.Request
    public void pause() {
    }

    @Override  // com.bumptech.glide.request.Request
    public void recycle() {
    }
}

