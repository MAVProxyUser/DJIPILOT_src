package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

public final class AccessibilityClickableSpanCompat extends ClickableSpan {
    private final int Zl;
    private final AccessibilityNodeInfoCompat Zm;
    private final int Zn;
    public static final String Zo;

    public AccessibilityClickableSpanCompat(int v, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, int v1) {
        this.Zl = v;
        this.Zm = accessibilityNodeInfoCompat0;
        this.Zn = v1;
    }

    @Override  // android.text.style.ClickableSpan
    public void onClick(View view0) {
        Bundle bundle0 = new Bundle();
        bundle0.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.Zl);
        this.Zm.performAction(this.Zn, bundle0);
    }
}

