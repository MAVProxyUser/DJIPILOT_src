package com.facebook.stetho.inspector.elements.android;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import com.facebook.stetho.inspector.elements.AttributeAccumulator;
import com.facebook.stetho.inspector.elements.Descriptor.Host;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;

final class TextViewDescriptor extends AbstractChainedDescriptor {
    final class ElementContext implements TextWatcher {
        private TextView mElement;

        private ElementContext() {
        }

        ElementContext(TextViewDescriptor textViewDescriptor0, com.facebook.stetho.inspector.elements.android.TextViewDescriptor.1 textViewDescriptor$10) {
        }

        @Override  // android.text.TextWatcher
        public void afterTextChanged(Editable editable0) {
        }

        @Override  // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        }

        public void hook(TextView textView0) {
        }

        @Override  // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        }

        public void unhook() {
            TextView textView0 = this.mElement;
            if(textView0 != null) {
                textView0.removeTextChangedListener(this);
                this.mElement = null;
            }
        }
    }

    private static final String TEXT_ATTRIBUTE_NAME;
    private final Map mElementToContextMap;

    TextViewDescriptor() {
        this.mElementToContextMap = Collections.synchronizedMap(new IdentityHashMap());
    }

    static Host access$100(TextViewDescriptor textViewDescriptor0) {
    }

    static Host access$200(TextViewDescriptor textViewDescriptor0) {
        return textViewDescriptor0.getHost();
    }

    protected void onGetAttributes(TextView textView0, AttributeAccumulator attributeAccumulator0) {
        CharSequence charSequence0 = textView0.getText();
        if(charSequence0 != null && charSequence0.length() != 0) {
            attributeAccumulator0.store("text", charSequence0.toString());
        }
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetAttributes(Object object0, AttributeAccumulator attributeAccumulator0) {
    }

    protected void onHook(TextView textView0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onHook(Object object0) {
        this.onHook(((TextView)object0));
    }

    protected void onUnhook(TextView textView0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onUnhook(Object object0) {
    }

    class com.facebook.stetho.inspector.elements.android.TextViewDescriptor.1 {
    }

}

