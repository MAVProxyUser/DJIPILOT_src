package com.google.protobuf;

public class SingleFieldBuilderV3 implements BuilderParent {
    private Builder builder;
    private boolean isClean;
    private AbstractMessage message;
    private BuilderParent parent;

    public SingleFieldBuilderV3(AbstractMessage abstractMessage0, BuilderParent abstractMessage$BuilderParent0, boolean z) {
    }

    public AbstractMessage build() {
    }

    public SingleFieldBuilderV3 clear() {
        AbstractMessage abstractMessage0 = this.message;
        this.message = (AbstractMessage)(abstractMessage0 == null ? this.builder.getDefaultInstanceForType() : abstractMessage0.getDefaultInstanceForType());
        Builder abstractMessage$Builder0 = this.builder;
        if(abstractMessage$Builder0 != null) {
            abstractMessage$Builder0.dispose();
            this.builder = null;
        }
        this.onChanged();
        return this;
    }

    public void dispose() {
        this.parent = null;
    }

    public Builder getBuilder() {
        if(this.builder == null) {
            this.builder = (Builder)this.message.newBuilderForType(this);
            this.builder.mergeFrom(this.message);
            this.builder.markClean();
        }
        return this.builder;
    }

    public AbstractMessage getMessage() {
        if(this.message == null) {
            this.message = (AbstractMessage)this.builder.buildPartial();
        }
        return this.message;
    }

    public MessageOrBuilder getMessageOrBuilder() {
        MessageOrBuilder messageOrBuilder0 = this.builder;
        return messageOrBuilder0 != null ? messageOrBuilder0 : this.message;
    }

    @Override  // com.google.protobuf.AbstractMessage$BuilderParent
    public void markDirty() {
    }

    public SingleFieldBuilderV3 mergeFrom(AbstractMessage abstractMessage0) {
    }

    private void onChanged() {
    }

    public SingleFieldBuilderV3 setMessage(AbstractMessage abstractMessage0) {
    }
}

