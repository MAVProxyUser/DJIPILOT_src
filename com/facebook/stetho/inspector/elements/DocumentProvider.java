package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.ThreadBound;
import javax.annotation.Nullable;

public interface DocumentProvider extends ThreadBound {
    void dispose();

    NodeDescriptor getNodeDescriptor(Object arg1);

    @Nullable
    Object getRootElement();

    void hideHighlight();

    void highlightElement(Object arg1, int arg2);

    void setAttributesAsText(Object arg1, String arg2);

    void setInspectModeEnabled(boolean arg1);

    void setListener(DocumentProviderListener arg1);
}

