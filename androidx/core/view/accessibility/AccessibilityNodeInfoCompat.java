package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo;
import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;
import android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.R.id;
import java.util.List;
import java.util.Map;

public class AccessibilityNodeInfoCompat {
    public static class AccessibilityActionCompat {
        private static final String TAG;
        public static final AccessibilityActionCompat ZL;
        public static final AccessibilityActionCompat ZM;
        public static final AccessibilityActionCompat ZN;
        public static final AccessibilityActionCompat ZO;
        public static final AccessibilityActionCompat ZP;
        public static final AccessibilityActionCompat ZQ;
        public static final AccessibilityActionCompat ZR;
        public static final AccessibilityActionCompat ZS;
        public static final AccessibilityActionCompat ZT;
        public static final AccessibilityActionCompat ZU;
        public static final AccessibilityActionCompat ZV;
        public static final AccessibilityActionCompat ZW;
        public static final AccessibilityActionCompat ZX;
        public static final AccessibilityActionCompat ZY;
        public static final AccessibilityActionCompat ZZ;
        public static final AccessibilityActionCompat aaa;
        public static final AccessibilityActionCompat aab;
        public static final AccessibilityActionCompat aac;
        public static final AccessibilityActionCompat aad;
        public static final AccessibilityActionCompat aae;
        public static final AccessibilityActionCompat aaf;
        public static final AccessibilityActionCompat aag;
        public static final AccessibilityActionCompat aah;
        public static final AccessibilityActionCompat aai;
        public static final AccessibilityActionCompat aaj;
        public static final AccessibilityActionCompat aak;
        public static final AccessibilityActionCompat aal;
        public static final AccessibilityActionCompat aam;
        public static final AccessibilityActionCompat aan;
        public static final AccessibilityActionCompat aao;
        public static final AccessibilityActionCompat aap;
        public static final AccessibilityActionCompat aaq;
        public static final AccessibilityActionCompat aar;
        public static final AccessibilityActionCompat aas;
        public static final AccessibilityActionCompat aat;
        public static final AccessibilityActionCompat aau;
        public static final AccessibilityActionCompat aav;
        final Object aaw;
        private final Class aax;
        protected final AccessibilityViewCommand aay;
        private final int mId;

        static {
        }

        public AccessibilityActionCompat(int v, CharSequence charSequence0) {
        }

        public AccessibilityActionCompat(int v, CharSequence charSequence0, AccessibilityViewCommand accessibilityViewCommand0) {
        }

        private AccessibilityActionCompat(int v, CharSequence charSequence0, Class class0) {
        }

        AccessibilityActionCompat(Object object0) {
        }

        AccessibilityActionCompat(Object object0, int v, CharSequence charSequence0, AccessibilityViewCommand accessibilityViewCommand0, Class class0) {
        }

        public AccessibilityActionCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, AccessibilityViewCommand accessibilityViewCommand0) {
            return new AccessibilityActionCompat(null, this.mId, charSequence0, accessibilityViewCommand0, this.aax);
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Bundle bundle0) {
        }

        @Override
        public boolean equals(Object object0) {
            if(object0 == null) {
                return false;
            }
            if(!(object0 instanceof AccessibilityActionCompat)) {
                return false;
            }
            Object object1 = this.aaw;
            return object1 == null ? ((AccessibilityActionCompat)object0).aaw == null : object1.equals(((AccessibilityActionCompat)object0).aaw);
        }

        public int getId() {
        }

        public CharSequence getLabel() {
        }

        @Override
        public int hashCode() {
        }
    }

    public static class CollectionInfoCompat {
        public static final int SELECTION_MODE_MULTIPLE;
        public static final int SELECTION_MODE_NONE;
        public static final int SELECTION_MODE_SINGLE;
        final Object aaz;

        CollectionInfoCompat(Object object0) {
        }

        public static CollectionInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
        }

        public static CollectionInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, int v2) {
        }

        public int getColumnCount() {
        }

        public int getRowCount() {
        }

        public int getSelectionMode() {
        }

        public boolean isHierarchical() {
        }
    }

    public static class CollectionItemInfoCompat {
        final Object aaz;

        CollectionItemInfoCompat(Object object0) {
        }

        public static CollectionItemInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, boolean z) {
        }

        public static CollectionItemInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, boolean z, boolean z1) {
        }

        public int getColumnIndex() {
        }

        public int getColumnSpan() {
        }

        public int getRowIndex() {
        }

        public int getRowSpan() {
        }

        public boolean isHeading() {
        }

        public boolean isSelected() {
        }
    }

    public static class RangeInfoCompat {
        public static final int RANGE_TYPE_FLOAT;
        public static final int RANGE_TYPE_INT;
        public static final int RANGE_TYPE_PERCENT;
        final Object aaz;

        RangeInfoCompat(Object object0) {
        }

        public static RangeInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1, float f2) {
        }

        public float getCurrent() {
            return Build.VERSION.SDK_INT < 19 ? 0.0f : ((AccessibilityNodeInfo.RangeInfo)this.aaz).getCurrent();
        }

        public float getMax() {
            return Build.VERSION.SDK_INT < 19 ? 0.0f : ((AccessibilityNodeInfo.RangeInfo)this.aaz).getMax();
        }

        public float getMin() {
        }

        public int getType() {
        }
    }

    public static final class TouchDelegateInfoCompat {
        final AccessibilityNodeInfo.TouchDelegateInfo aaA;

        TouchDelegateInfoCompat(AccessibilityNodeInfo.TouchDelegateInfo accessibilityNodeInfo$TouchDelegateInfo0) {
        }

        public TouchDelegateInfoCompat(Map map0) {
        }

        public AccessibilityNodeInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0) {
            if(Build.VERSION.SDK_INT >= 29) {
                AccessibilityNodeInfo accessibilityNodeInfo0 = this.aaA.getTargetForRegion(region0);
                return accessibilityNodeInfo0 == null ? null : AccessibilityNodeInfoCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(accessibilityNodeInfo0);
            }
            return null;
        }

        public Region getRegionAt(int v) {
            return Build.VERSION.SDK_INT < 29 ? null : this.aaA.getRegionAt(v);
        }

        public int getRegionCount() {
        }
    }

    public static final int ACTION_ACCESSIBILITY_FOCUS;
    public static final String ACTION_ARGUMENT_COLUMN_INT;
    public static final String ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN;
    public static final String ACTION_ARGUMENT_HTML_ELEMENT_STRING;
    public static final String ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT;
    public static final String ACTION_ARGUMENT_MOVE_WINDOW_X;
    public static final String ACTION_ARGUMENT_MOVE_WINDOW_Y;
    public static final String ACTION_ARGUMENT_PROGRESS_VALUE;
    public static final String ACTION_ARGUMENT_ROW_INT;
    public static final String ACTION_ARGUMENT_SELECTION_END_INT;
    public static final String ACTION_ARGUMENT_SELECTION_START_INT;
    public static final String ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE;
    public static final int ACTION_CLEAR_ACCESSIBILITY_FOCUS;
    public static final int ACTION_CLEAR_FOCUS;
    public static final int ACTION_CLEAR_SELECTION;
    public static final int ACTION_CLICK;
    public static final int ACTION_COLLAPSE;
    public static final int ACTION_COPY;
    public static final int ACTION_CUT;
    public static final int ACTION_DISMISS;
    public static final int ACTION_EXPAND;
    public static final int ACTION_FOCUS;
    public static final int ACTION_LONG_CLICK;
    public static final int ACTION_NEXT_AT_MOVEMENT_GRANULARITY;
    public static final int ACTION_NEXT_HTML_ELEMENT;
    public static final int ACTION_PASTE;
    public static final int ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY;
    public static final int ACTION_PREVIOUS_HTML_ELEMENT;
    public static final int ACTION_SCROLL_BACKWARD;
    public static final int ACTION_SCROLL_FORWARD;
    public static final int ACTION_SELECT;
    public static final int ACTION_SET_SELECTION;
    public static final int ACTION_SET_TEXT;
    public static final int FOCUS_ACCESSIBILITY;
    public static final int FOCUS_INPUT;
    public static final int MOVEMENT_GRANULARITY_CHARACTER;
    public static final int MOVEMENT_GRANULARITY_LINE;
    public static final int MOVEMENT_GRANULARITY_PAGE;
    public static final int MOVEMENT_GRANULARITY_PARAGRAPH;
    public static final int MOVEMENT_GRANULARITY_WORD;
    private static final String ZA;
    private static final String ZB;
    private static final int ZC;
    private static final int ZD;
    private static final int ZE;
    private static final int ZF;
    private final AccessibilityNodeInfo ZG;
    public int ZI;
    private int ZJ;
    private static int ZK;
    private static final String Zr;
    private static final String Zs;
    private static final String Zt;
    private static final String Zu;
    private static final String Zv;
    private static final String Zw;
    private static final String Zx;
    private static final String Zy;

    static {
    }

    private AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo0) {
    }

    public AccessibilityNodeInfoCompat(Object object0) {
    }

    private boolean Cc(int v) {
    }

    public AccessibilityNodeInfoCompat Ccc(int v) {
    }

    public AccessibilityNodeInfoCompat Cccc(int v) {
        return Build.VERSION.SDK_INT < 16 ? null : AccessibilityNodeInfoCompat.Wwwwwwwwww(this.ZG.focusSearch(v));
    }

    public AccessibilityNodeInfoCompat Ccccc(int v) {
    }

    private List Kkkkkkkkkkkkk(String s) {
    }

    public void Kkkkkkkkkkkkkk(CharSequence charSequence0) {
    }

    public static ClickableSpan[] Kkkkkkkkkkkkkkk(CharSequence charSequence0) {
    }

    private static String Mmmmmmmmmmm(int v) {
        switch(v) {
            case 1: {
                return "ACTION_FOCUS";
            }
            case 2: {
                return "ACTION_CLEAR_FOCUS";
            }
            case 4: {
                return "ACTION_SELECT";
            }
            case 8: {
                return "ACTION_CLEAR_SELECTION";
            }
            case 16: {
                return "ACTION_CLICK";
            }
            case 0x20: {
                return "ACTION_LONG_CLICK";
            }
            case 0x40: {
                return "ACTION_ACCESSIBILITY_FOCUS";
            }
            case 0x80: {
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            }
            case 0x100: {
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            }
            case 0x200: {
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            }
            case 0x400: {
                return "ACTION_NEXT_HTML_ELEMENT";
            }
            case 0x800: {
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            }
            case 0x1000: {
                return "ACTION_SCROLL_FORWARD";
            }
            case 0x2000: {
                return "ACTION_SCROLL_BACKWARD";
            }
            case 0x4000: {
                return "ACTION_COPY";
            }
            case 0x8000: {
                return "ACTION_PASTE";
            }
            case 0x10000: {
                return "ACTION_CUT";
            }
            case 0x20000: {
                return "ACTION_SET_SELECTION";
            }
            case 0x40000: {
                return "ACTION_EXPAND";
            }
            case 0x80000: {
                return "ACTION_COLLAPSE";
            }
            case 0x200000: {
                return "ACTION_SET_TEXT";
            }
            case 0x1020036: {
                return "ACTION_SHOW_ON_SCREEN";
            }
            case 0x1020037: {
                return "ACTION_SCROLL_TO_POSITION";
            }
            case 0x1020038: {
                return "ACTION_SCROLL_UP";
            }
            case 0x1020039: {
                return "ACTION_SCROLL_LEFT";
            }
            case 0x102003A: {
                return "ACTION_SCROLL_DOWN";
            }
            case 0x102003B: {
                return "ACTION_SCROLL_RIGHT";
            }
            case 0x102003C: {
                return "ACTION_CONTEXT_CLICK";
            }
            case 0x102003D: {
                return "ACTION_SET_PROGRESS";
            }
            case 0x1020042: {
                return "ACTION_MOVE_WINDOW";
            }
            case 0x1020044: {
                return "ACTION_SHOW_TOOLTIP";
            }
            case 0x1020045: {
                return "ACTION_HIDE_TOOLTIP";
            }
            case 0x1020046: {
                return "ACTION_PAGE_UP";
            }
            case 0x1020047: {
                return "ACTION_PAGE_DOWN";
            }
            case 0x1020048: {
                return "ACTION_PAGE_LEFT";
            }
            case 0x1020049: {
                return "ACTION_PAGE_RIGHT";
            }
            default: {
                return "ACTION_UNKNOWN";
            }
        }
    }

    private SparseArray QQO(View view0) {
        SparseArray sparseArray0 = this.Sssssssssss(view0);
        if(sparseArray0 == null) {
            sparseArray0 = new SparseArray();
            view0.setTag(id.tag_accessibility_clickable_spans, sparseArray0);
        }
        return sparseArray0;
    }

    public static AccessibilityNodeInfoCompat QQOO(View view0) {
    }

    private void Ssssssssss(View view0) {
    }

    private SparseArray Sssssssssss(View view0) {
    }

    public void Wwwwwwww(Object object0) {
    }

    public static AccessibilityNodeInfoCompat Wwwwwwwww(View view0, int v) {
    }

    public void Wwwwwwwww(Object object0) {
    }

    static AccessibilityNodeInfoCompat Wwwwwwwwww(Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityActionCompat accessibilityNodeInfoCompat$AccessibilityActionCompat0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClickableSpan clickableSpan0, SparseArray sparseArray0) {
    }

    public static AccessibilityNodeInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityNodeInfo accessibilityNodeInfo0) {
    }

    public static AccessibilityNodeInfoCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClickableSpan clickableSpan0, Spanned spanned0, int v) {
        this.Kkkkkkkkkkkkk("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned0.getSpanStart(clickableSpan0)));
        this.Kkkkkkkkkkkkk("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned0.getSpanEnd(clickableSpan0)));
        this.Kkkkkkkkkkkkk("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned0.getSpanFlags(clickableSpan0)));
        this.Kkkkkkkkkkkkk("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(v));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityActionCompat accessibilityNodeInfoCompat$AccessibilityActionCompat0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RangeInfoCompat accessibilityNodeInfoCompat$RangeInfoCompat0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TouchDelegateInfoCompat accessibilityNodeInfoCompat$TouchDelegateInfoCompat0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, View view0) {
    }

    public void addAction(int v) {
    }

    public void addChild(View view0) {
    }

    public void addChild(View view0, int v) {
    }

    public boolean canOpenPopup() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public List findAccessibilityNodeInfosByText(String s) {
    }

    public List findAccessibilityNodeInfosByViewId(String s) {
    }

    public List getActionList() {
    }

    public int getActions() {
    }

    public void getBoundsInParent(Rect rect0) {
    }

    public void getBoundsInScreen(Rect rect0) {
    }

    public int getChildCount() {
    }

    public CharSequence getClassName() {
        return this.ZG.getClassName();
    }

    public CharSequence getContentDescription() {
    }

    public int getDrawingOrder() {
        return Build.VERSION.SDK_INT < 24 ? 0 : this.ZG.getDrawingOrder();
    }

    public CharSequence getError() {
    }

    public Bundle getExtras() {
    }

    public CharSequence getHintText() {
        if(Build.VERSION.SDK_INT >= 26) {
            return this.ZG.getHintText();
        }
        return Build.VERSION.SDK_INT < 19 ? null : this.ZG.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY");
    }

    public int getInputType() {
    }

    public int getLiveRegion() {
    }

    public int getMaxTextLength() {
        return Build.VERSION.SDK_INT < 21 ? -1 : this.ZG.getMaxTextLength();
    }

    public int getMovementGranularities() {
    }

    public CharSequence getPackageName() {
        return this.ZG.getPackageName();
    }

    public CharSequence getPaneTitle() {
    }

    public CharSequence getText() {
    }

    public int getTextSelectionEnd() {
    }

    public int getTextSelectionStart() {
    }

    public CharSequence getTooltipText() {
    }

    public String getViewIdResourceName() {
        return Build.VERSION.SDK_INT < 18 ? null : this.ZG.getViewIdResourceName();
    }

    public int getWindowId() {
    }

    public AccessibilityNodeInfo hM() {
    }

    @Deprecated
    public Object hN() {
        return this.ZG;
    }

    public static AccessibilityNodeInfoCompat hO() {
    }

    public AccessibilityNodeInfoCompat hP() {
    }

    private boolean hQ() {
    }

    private void hR() {
    }

    public CollectionInfoCompat hS() {
    }

    public CollectionItemInfoCompat hT() {
        if(Build.VERSION.SDK_INT >= 19) {
            AccessibilityNodeInfo.CollectionItemInfo accessibilityNodeInfo$CollectionItemInfo0 = this.ZG.getCollectionItemInfo();
            return accessibilityNodeInfo$CollectionItemInfo0 == null ? null : new CollectionItemInfoCompat(accessibilityNodeInfo$CollectionItemInfo0);
        }
        return null;
    }

    public RangeInfoCompat hU() {
    }

    public AccessibilityNodeInfoCompat hV() {
        return Build.VERSION.SDK_INT < 17 ? null : AccessibilityNodeInfoCompat.Wwwwwwwwww(this.ZG.getLabelFor());
    }

    public AccessibilityNodeInfoCompat hW() {
    }

    public AccessibilityNodeInfoCompat hX() {
    }

    public AccessibilityNodeInfoCompat hY() {
    }

    public AccessibilityWindowInfoCompat hZ() {
        return Build.VERSION.SDK_INT < 21 ? null : AccessibilityWindowInfoCompat.Wwwwwww(this.ZG.getWindow());
    }

    @Override
    public int hashCode() {
    }

    public CharSequence ia() {
        return Build.VERSION.SDK_INT < 19 ? null : this.ZG.getExtras().getCharSequence("AccessibilityNodeInfo.roleDescription");
    }

    public TouchDelegateInfoCompat ib() {
    }

    public boolean isAccessibilityFocused() {
    }

    public boolean isCheckable() {
    }

    public boolean isChecked() {
    }

    public boolean isClickable() {
        return this.ZG.isClickable();
    }

    public boolean isContentInvalid() {
    }

    public boolean isContextClickable() {
    }

    public boolean isDismissable() {
    }

    public boolean isEditable() {
    }

    public boolean isEnabled() {
    }

    public boolean isFocusable() {
    }

    public boolean isFocused() {
    }

    public boolean isHeading() {
        if(Build.VERSION.SDK_INT >= 28) {
            return this.ZG.isHeading();
        }
        if(this.Cc(2)) {
            return true;
        }
        CollectionItemInfoCompat accessibilityNodeInfoCompat$CollectionItemInfoCompat0 = this.hT();
        return accessibilityNodeInfoCompat$CollectionItemInfoCompat0 != null && (accessibilityNodeInfoCompat$CollectionItemInfoCompat0.isHeading());
    }

    public boolean isImportantForAccessibility() {
    }

    public boolean isLongClickable() {
    }

    public boolean isMultiLine() {
    }

    public boolean isPassword() {
        return this.ZG.isPassword();
    }

    public boolean isScreenReaderFocusable() {
    }

    public boolean isScrollable() {
    }

    public boolean isSelected() {
    }

    public boolean isShowingHintText() {
    }

    public boolean isTextEntryKey() {
    }

    public boolean isVisibleToUser() {
    }

    public boolean performAction(int v) {
    }

    public boolean performAction(int v, Bundle bundle0) {
    }

    public void recycle() {
    }

    public boolean refresh() {
    }

    public boolean removeChild(View view0) {
    }

    public boolean removeChild(View view0, int v) {
    }

    public void setAccessibilityFocused(boolean z) {
        if(Build.VERSION.SDK_INT >= 16) {
            this.ZG.setAccessibilityFocused(z);
        }
    }

    public void setBoundsInParent(Rect rect0) {
    }

    public void setBoundsInScreen(Rect rect0) {
    }

    public void setCanOpenPopup(boolean z) {
        if(Build.VERSION.SDK_INT >= 19) {
            this.ZG.setCanOpenPopup(z);
        }
    }

    public void setCheckable(boolean z) {
        this.ZG.setCheckable(z);
    }

    public void setChecked(boolean z) {
    }

    public void setClassName(CharSequence charSequence0) {
    }

    public void setClickable(boolean z) {
    }

    public void setContentDescription(CharSequence charSequence0) {
        this.ZG.setContentDescription(charSequence0);
    }

    public void setContentInvalid(boolean z) {
    }

    public void setContextClickable(boolean z) {
    }

    public void setDismissable(boolean z) {
    }

    public void setDrawingOrder(int v) {
    }

    public void setEditable(boolean z) {
    }

    public void setEnabled(boolean z) {
    }

    public void setError(CharSequence charSequence0) {
    }

    public void setFocusable(boolean z) {
    }

    public void setFocused(boolean z) {
    }

    public void setHeading(boolean z) {
        if(Build.VERSION.SDK_INT >= 28) {
            this.ZG.setHeading(z);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(2, z);
    }

    public void setHintText(CharSequence charSequence0) {
        if(Build.VERSION.SDK_INT >= 26) {
            this.ZG.setHintText(charSequence0);
            return;
        }
        if(Build.VERSION.SDK_INT >= 19) {
            this.ZG.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence0);
        }
    }

    public void setImportantForAccessibility(boolean z) {
    }

    public void setInputType(int v) {
    }

    public void setLabelFor(View view0) {
    }

    public void setLabelFor(View view0, int v) {
    }

    public void setLabeledBy(View view0) {
    }

    public void setLabeledBy(View view0, int v) {
    }

    public void setLiveRegion(int v) {
    }

    public void setLongClickable(boolean z) {
    }

    public void setMaxTextLength(int v) {
        if(Build.VERSION.SDK_INT >= 21) {
            this.ZG.setMaxTextLength(v);
        }
    }

    public void setMovementGranularities(int v) {
    }

    public void setMultiLine(boolean z) {
        if(Build.VERSION.SDK_INT >= 19) {
            this.ZG.setMultiLine(z);
        }
    }

    public void setPackageName(CharSequence charSequence0) {
    }

    public void setPaneTitle(CharSequence charSequence0) {
    }

    public void setParent(View view0) {
    }

    public void setParent(View view0, int v) {
    }

    public void setPassword(boolean z) {
        this.ZG.setPassword(z);
    }

    public void setScreenReaderFocusable(boolean z) {
        if(Build.VERSION.SDK_INT >= 28) {
            this.ZG.setScreenReaderFocusable(z);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(1, z);
    }

    public void setScrollable(boolean z) {
    }

    public void setSelected(boolean z) {
    }

    public void setShowingHintText(boolean z) {
    }

    public void setSource(View view0) {
    }

    public void setSource(View view0, int v) {
        this.ZJ = v;
        if(Build.VERSION.SDK_INT >= 16) {
            this.ZG.setSource(view0, v);
        }
    }

    public void setText(CharSequence charSequence0) {
    }

    public void setTextEntryKey(boolean z) {
    }

    public void setTextSelection(int v, int v1) {
    }

    public void setTooltipText(CharSequence charSequence0) {
    }

    public void setTraversalAfter(View view0) {
    }

    public void setTraversalAfter(View view0, int v) {
    }

    public void setTraversalBefore(View view0) {
    }

    public void setTraversalBefore(View view0, int v) {
    }

    public void setViewIdResourceName(String s) {
        if(Build.VERSION.SDK_INT >= 18) {
            this.ZG.setViewIdResourceName(s);
        }
    }

    public void setVisibleToUser(boolean z) {
    }

    @Override
    public String toString() {
    }
}

