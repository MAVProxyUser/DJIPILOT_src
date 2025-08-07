package com.facebook.stetho.inspector.elements.android;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewDebug.ExportedProperty;
import android.view.ViewDebug.FlagToString;
import android.view.ViewDebug.IntToString;
import com.facebook.stetho.common.ReflectionUtil;
import com.facebook.stetho.common.StringUtil;
import com.facebook.stetho.common.android.ResourcesUtil;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import com.facebook.stetho.inspector.elements.AttributeAccumulator;
import com.facebook.stetho.inspector.elements.ComputedStyleAccumulator;
import com.facebook.stetho.inspector.elements.StyleAccumulator;
import com.facebook.stetho.inspector.elements.StyleRuleNameAccumulator;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

final class ViewDescriptor extends AbstractChainedDescriptor implements HighlightableDescriptor {
    final class FieldBackedCSSProperty extends ViewCSSProperty {
        private final Field mField;

        public FieldBackedCSSProperty(ViewDescriptor viewDescriptor0, Field field0, String s, ViewDebug.ExportedProperty viewDebug$ExportedProperty0) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewDescriptor$ViewCSSProperty
        public Object getValue(View view0) throws InvocationTargetException, IllegalAccessException {
        }
    }

    final class MethodBackedCSSProperty extends ViewCSSProperty {
        private final Method mMethod;

        public MethodBackedCSSProperty(ViewDescriptor viewDescriptor0, Method method0, String s, ViewDebug.ExportedProperty viewDebug$ExportedProperty0) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewDescriptor$ViewCSSProperty
        public Object getValue(View view0) throws InvocationTargetException, IllegalAccessException {
        }
    }

    abstract class ViewCSSProperty {
        private final ViewDebug.ExportedProperty mAnnotation;
        private final String mCSSName;

        public ViewCSSProperty(ViewDescriptor viewDescriptor0, String s, ViewDebug.ExportedProperty viewDebug$ExportedProperty0) {
        }

        public final ViewDebug.ExportedProperty getAnnotation() {
        }

        public final String getCSSName() {
            return this.mCSSName;
        }

        public abstract Object getValue(View arg1) throws InvocationTargetException, IllegalAccessException;
    }

    private static final String ACCESSIBILITY_STYLE_RULE_NAME;
    private static final String ID_NAME;
    private static final String NONE_MAPPING;
    private static final String NONE_VALUE;
    private static final String VIEW_STYLE_RULE_NAME;
    private final MethodInvoker mMethodInvoker;
    private volatile List mViewProperties;
    private Pattern mWordBoundaryPattern;
    private static final boolean sHasSupportNodeInfo;

    static {
        ViewDescriptor.sHasSupportNodeInfo = ReflectionUtil.tryGetClassForName("androidx.core.view.accessibility.AccessibilityNodeInfoCompat") != null;
    }

    public ViewDescriptor() {
    }

    public ViewDescriptor(MethodInvoker methodInvoker0) {
    }

    private static boolean canFlagsBeMappedToString(ViewDebug.ExportedProperty viewDebug$ExportedProperty0) {
    }

    private static boolean canIntBeMappedToString(ViewDebug.ExportedProperty viewDebug$ExportedProperty0) {
    }

    private static String capitalize(String s) {
    }

    private String convertViewPropertyNameToCSSName(String s) {
    }

    public Object getElementToHighlightAtPosition(View view0, int v, int v1, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public Object getElementToHighlightAtPosition(Object object0, int v, int v1, Rect rect0) {
    }

    @Nullable
    private static String getIdAttribute(View view0) {
        int v = view0.getId();
        return v == -1 ? null : ResourcesUtil.getIdStringQuietly(view0, view0.getResources(), v);
    }

    private void getIdStyle(View view0, StyleAccumulator styleAccumulator0) {
    }

    private void getStyleFromInteger(String s, Integer integer0, ViewDebug.ExportedProperty viewDebug$ExportedProperty0, StyleAccumulator styleAccumulator0) {
    }

    private void getStyleFromValue(View view0, String s, Object object0, ViewDebug.ExportedProperty viewDebug$ExportedProperty0, StyleAccumulator styleAccumulator0) {
    }

    private void getStylesFromObject(View view0, String s, Object object0, ViewDebug.ExportedProperty viewDebug$ExportedProperty0, StyleAccumulator styleAccumulator0) {
    }

    public View getViewAndBoundsForHighlighting(View view0, Rect rect0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.HighlightableDescriptor
    public View getViewAndBoundsForHighlighting(Object object0, Rect rect0) {
    }

    private List getViewProperties() {

        class com.facebook.stetho.inspector.elements.android.ViewDescriptor.1 implements Comparator {
            com.facebook.stetho.inspector.elements.android.ViewDescriptor.1(ViewDescriptor viewDescriptor0) {
            }

            public int compare(ViewCSSProperty viewDescriptor$ViewCSSProperty0, ViewCSSProperty viewDescriptor$ViewCSSProperty1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    private Pattern getWordBoundaryPattern() {
    }

    private static String mapFlagsToStringUsingAnnotation(int v, @Nullable ViewDebug.ExportedProperty viewDebug$ExportedProperty0) {
        if(ViewDescriptor.canFlagsBeMappedToString(viewDebug$ExportedProperty0)) {
            ViewDebug.FlagToString[] arr_viewDebug$FlagToString = viewDebug$ExportedProperty0.flagMapping();
            StringBuilder stringBuilder0 = null;
            int v2 = 0;
            for(int v1 = 0; v1 < arr_viewDebug$FlagToString.length; ++v1) {
                ViewDebug.FlagToString viewDebug$FlagToString0 = arr_viewDebug$FlagToString[v1];
                if(viewDebug$FlagToString0.outputIf() == ((viewDebug$FlagToString0.mask() & v) == viewDebug$FlagToString0.equals())) {
                    if(stringBuilder0 == null) {
                        stringBuilder0 = new StringBuilder();
                    }
                    if(v2 != 0) {
                        stringBuilder0.append(" | ");
                    }
                    stringBuilder0.append(viewDebug$FlagToString0.name());
                    v2 = 1;
                }
            }
            return v2 == 0 ? "<no mapping>" : stringBuilder0.toString();
        }
        throw new IllegalStateException("Cannot map using this annotation");
    }

    private static String mapIntToStringUsingAnnotation(int v, @Nullable ViewDebug.ExportedProperty viewDebug$ExportedProperty0) {
        if(ViewDescriptor.canIntBeMappedToString(viewDebug$ExportedProperty0)) {
            ViewDebug.IntToString[] arr_viewDebug$IntToString = viewDebug$ExportedProperty0.mapping();
            for(int v1 = 0; v1 < arr_viewDebug$IntToString.length; ++v1) {
                ViewDebug.IntToString viewDebug$IntToString0 = arr_viewDebug$IntToString[v1];
                if(viewDebug$IntToString0.from() == v) {
                    return viewDebug$IntToString0.to();
                }
            }
            return "<no mapping>";
        }
        throw new IllegalStateException("Cannot map using this annotation");
    }

    protected void onGetAttributes(View view0, AttributeAccumulator attributeAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetAttributes(Object object0, AttributeAccumulator attributeAccumulator0) {
    }

    protected void onGetComputedStyles(View view0, ComputedStyleAccumulator computedStyleAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetComputedStyles(Object object0, ComputedStyleAccumulator computedStyleAccumulator0) {
        this.onGetComputedStyles(((View)object0), computedStyleAccumulator0);
    }

    protected String onGetNodeName(View view0) {
        String s = view0.getClass().getName();
        return StringUtil.removePrefix(s, "android.view.", StringUtil.removePrefix(s, "android.widget."));
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public String onGetNodeName(Object object0) {
    }

    protected void onGetStyleRuleNames(View view0, StyleRuleNameAccumulator styleRuleNameAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetStyleRuleNames(Object object0, StyleRuleNameAccumulator styleRuleNameAccumulator0) {
    }

    protected void onGetStyles(View view0, String s, StyleAccumulator styleAccumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetStyles(Object object0, String s, StyleAccumulator styleAccumulator0) {
    }

    protected void onSetAttributesAsText(View view0, String s) {
        for(Object object0: ViewDescriptor.parseSetAttributesAsTextArg(s).entrySet()) {
            String s1 = (String)((Map.Entry)object0).getValue();
            this.mMethodInvoker.invoke(view0, "set" + ViewDescriptor.capitalize(((String)((Map.Entry)object0).getKey())), s1);
        }
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onSetAttributesAsText(Object object0, String s) {
    }
}

