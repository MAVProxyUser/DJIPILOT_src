package com.mikepenz.iconics.utils;

import android.text.Editable;
import android.text.ParcelableSpan;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import com.mikepenz.iconics.typeface.ITypeface;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

public final class InternalIconicsUtils {
    private static char iwn;
    private static char iwo;
    public static final InternalIconicsUtils iwp;

    static {
    }

    private static final StyleContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Editable editable0, int v, int v1, Map map0) {
    }

    private static final StyleContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpannableStringBuilder spannableStringBuilder0, SpannableStringBuilder spannableStringBuilder1, Map map0) {
    }

    @JvmStatic
    public static final TextStyleContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spanned spanned0, Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(spanned0, "spannable");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(map0, "fonts");
        LinkedList linkedList0 = new LinkedList();
        LinkedList linkedList1 = new LinkedList();
        Object[] arr_object = spanned0.getSpans(0, spanned0.length(), ParcelableSpan.class);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, "spannable.getSpans(0, sp…rcelableSpan::class.java)");
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            int v1 = spanned0.getSpanStart(((ParcelableSpan)object0));
            int v2 = spanned0.getSpanEnd(((ParcelableSpan)object0));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(((ParcelableSpan)object0), "it");
            linkedList1.add(new StyleContainer(v1, v2, ((ParcelableSpan)object0), spanned0.getSpanFlags(((ParcelableSpan)object0))));
        }
        Object[] arr_object1 = spanned0.getSpans(0, spanned0.length(), CharacterStyle.class);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_object1, "spannable.getSpans(0, sp…aracterStyle::class.java)");
        for(int v3 = 0; v3 < arr_object1.length; ++v3) {
            CharacterStyle characterStyle0 = (CharacterStyle)arr_object1[v3];
            int v4 = spanned0.getSpanStart(characterStyle0);
            int v5 = spanned0.getSpanEnd(characterStyle0);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(characterStyle0, "it");
            linkedList1.add(new StyleContainer(v4, v5, characterStyle0, spanned0.getSpanFlags(characterStyle0)));
        }
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder1 = new SpannableStringBuilder();
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        while(v6 < spanned0.length()) {
            int v9 = spanned0.charAt(v6);
            if(v9 == InternalIconicsUtils.iwn) {
                spannableStringBuilder0.append(spannableStringBuilder1);
                spannableStringBuilder1 = new SpannableStringBuilder();
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(spannableStringBuilder1.append(((char)v9)), "tempIconString.append(c)");
            }
            else {
                int v10 = 1;
                if(v9 == InternalIconicsUtils.iwo) {
                    spannableStringBuilder1.append(((char)v9));
                    if(spannableStringBuilder1.length() > 5) {
                        StyleContainer styleContainer0 = InternalIconicsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spannableStringBuilder0, spannableStringBuilder1, map0);
                        if(styleContainer0 != null) {
                            linkedList0.add(styleContainer0);
                            for(Object object1: linkedList1) {
                                StyleContainer styleContainer1 = (StyleContainer)object1;
                                int v11 = v7 - v8;
                                if(styleContainer1.getStartIndex() > v11) {
                                    styleContainer1.setStartIndex(styleContainer1.getStartIndex() - spannableStringBuilder1.length() + 1);
                                }
                                if(styleContainer1.getEndIndex() <= v11) {
                                    continue;
                                }
                                styleContainer1.setEndIndex(styleContainer1.getEndIndex() - spannableStringBuilder1.length() + 1);
                            }
                            v8 += spannableStringBuilder1.length() - 1;
                        }
                    }
                    else {
                        spannableStringBuilder0.append(spannableStringBuilder1);
                    }
                    spannableStringBuilder1 = new SpannableStringBuilder();
                }
                else {
                    if(spannableStringBuilder1.length() != 0) {
                        v10 = 0;
                    }
                    if(v10 == 0) {
                        spannableStringBuilder1.append(((char)v9));
                    }
                    else {
                        spannableStringBuilder0.append(((char)v9));
                    }
                }
            }
            ++v6;
            ++v7;
        }
        spannableStringBuilder0.append(spannableStringBuilder1);
        linkedList0.addAll(linkedList1);
        return new TextStyleContainer(spannableStringBuilder0, linkedList0);
    }

    @JvmStatic
    public static final LinkedList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Editable editable0, Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(editable0, "editable");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(map0, "fonts");
        LinkedList linkedList0 = new LinkedList();
        LinkedList linkedList1 = new LinkedList();
        int v = 0;
        Object[] arr_object = editable0.getSpans(0, editable0.length(), ParcelableSpan.class);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, "editable.getSpans<Parcel…rcelableSpan::class.java)");
        for(int v1 = 0; v1 < arr_object.length; ++v1) {
            Object object0 = arr_object[v1];
            int v2 = editable0.getSpanStart(((ParcelableSpan)object0));
            int v3 = editable0.getSpanEnd(((ParcelableSpan)object0));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(((ParcelableSpan)object0), "it");
            linkedList1.add(new StyleContainer(v2, v3, ((ParcelableSpan)object0), editable0.getSpanFlags(((ParcelableSpan)object0))));
        }
        Object[] arr_object1 = editable0.getSpans(0, editable0.length(), CharacterStyle.class);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_object1, "editable.getSpans<Charac…aracterStyle::class.java)");
        for(int v4 = 0; v4 < arr_object1.length; ++v4) {
            CharacterStyle characterStyle0 = (CharacterStyle)arr_object1[v4];
            int v5 = editable0.getSpanStart(characterStyle0);
            int v6 = editable0.getSpanEnd(characterStyle0);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(characterStyle0, "it");
            linkedList1.add(new StyleContainer(v5, v6, characterStyle0, editable0.getSpanFlags(characterStyle0)));
        }
        try {
            editable0.clearSpans();
        }
        catch(Throwable throwable0) {
            ResultKt.az(throwable0);
        }
        int v7 = -1;
        while(v < editable0.length()) {
            int v8 = editable0.charAt(v);
            if(v8 == InternalIconicsUtils.iwn) {
                v7 = v;
            }
            else if(v8 == InternalIconicsUtils.iwo) {
                if(v7 > -1) {
                    StyleContainer styleContainer0 = InternalIconicsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(editable0, v7, v, map0);
                    if(styleContainer0 != null) {
                        linkedList0.add(styleContainer0);
                        for(Object object1: linkedList1) {
                            StyleContainer styleContainer1 = (StyleContainer)object1;
                            int v9 = v - v7;
                            if(styleContainer1.getStartIndex() > v) {
                                styleContainer1.setStartIndex(styleContainer1.getStartIndex() - v9);
                                styleContainer1.setEndIndex(styleContainer1.getEndIndex() - v9);
                                continue;
                            }
                            if(styleContainer1.getEndIndex() <= v) {
                                continue;
                            }
                            styleContainer1.setEndIndex(styleContainer1.getEndIndex() - v9);
                        }
                        v = v7;
                    }
                }
                v7 = -1;
            }
            ++v;
        }
        linkedList0.addAll(linkedList1);
        return linkedList0;
    }

    @JvmStatic
    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spannable spannable0, List list0, List list1, Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(spannable0, "text");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(list0, "styleContainers");
        Iterator iterator0 = list0.iterator();
    label_3:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            StyleContainer styleContainer0 = (StyleContainer)object0;
            CharacterStyle characterStyle0 = styleContainer0.cEw();
            if(characterStyle0 == null) {
                characterStyle0 = styleContainer0.cEv();
            }
            if(characterStyle0 == null) {
                ITypeface iTypeface0 = styleContainer0.cEu();
                if(iTypeface0 != null) {
                    spannable0.setSpan(new IconicsTypefaceSpan("sans-serif", iTypeface0.getRawTypeface()), styleContainer0.getStartIndex(), styleContainer0.getEndIndex(), 33);
                }
            }
            else {
                spannable0.setSpan(characterStyle0, styleContainer0.getStartIndex(), styleContainer0.getEndIndex(), styleContainer0.getFlags());
            }
            if(map0 != null) {
                String s = styleContainer0.cEt();
                if(map0 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
                }
                if(map0.containsKey(s)) {
                    List list2 = (List)map0.get(styleContainer0.cEt());
                    if(list2 == null) {
                        continue;
                    }
                    Iterator iterator1 = list2.iterator();
                    while(true) {
                        if(!iterator1.hasNext()) {
                            continue label_3;
                        }
                        Object object1 = iterator1.next();
                        spannable0.setSpan(CharacterStyle.wrap(((CharacterStyle)object1)), styleContainer0.getStartIndex(), styleContainer0.getEndIndex(), styleContainer0.getFlags());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
                }
            }
            if(list1 == null) {
                continue;
            }
            Iterator iterator2 = list1.iterator();
            while(true) {
                if(!iterator2.hasNext()) {
                    continue label_3;
                }
                Object object2 = iterator2.next();
                spannable0.setSpan(CharacterStyle.wrap(((CharacterStyle)object2)), styleContainer0.getStartIndex(), styleContainer0.getEndIndex(), styleContainer0.getFlags());
            }
        }
    }
}

