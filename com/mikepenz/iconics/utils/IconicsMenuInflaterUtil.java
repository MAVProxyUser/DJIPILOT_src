package com.mikepenz.iconics.utils;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.Menu;
import android.view.MenuInflater;
import com.mikepenz.iconics.Iconics;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class IconicsMenuInflaterUtil {
    private static final String fL;
    private static final String fN;
    public static final IconicsMenuInflaterUtil iwj;

    static {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuInflater menuInflater0, Context context0, int v, Menu menu0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuInflater menuInflater0, Context context0, int v, Menu menu0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuInflater menuInflater0, Context context0, int v, Menu menu0, boolean z, int v1, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Menu menu0) {
    }

    @JvmStatic
    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Menu menu0, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(menu0, "menu");
        XmlResourceParser xmlResourceParser0 = (XmlResourceParser)0;
        try {
            try {
                xmlResourceParser0 = context0.getResources().getLayout(v);
                AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0, "Xml.asAttributeSet(it)");
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(xmlResourceParser0, "it");
                IconicsMenuInflaterUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, xmlResourceParser0, menu0, z);
            }
            catch(XmlPullParserException xmlPullParserException0) {
                Iconics.itI.log(6, Iconics.TAG, "Error while parse menu", xmlPullParserException0);
                if(xmlResourceParser0 != null) {
                    goto label_23;
                }
                return;
            }
            catch(IOException iOException0) {
                Iconics.itI.log(6, Iconics.TAG, "Error while parse menu", iOException0);
                if(xmlResourceParser0 == null) {
                    return;
                }
                goto label_23;
            label_19:
                if(xmlResourceParser0 != null) {
                    xmlResourceParser0.close();
                }
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_19;
        }
        if(xmlResourceParser0 != null) {
        label_23:
            xmlResourceParser0.close();
            return;
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Menu menu0, boolean z, int v1, Object object0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, Menu menu0) {
    }

    @JvmStatic
    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, XmlPullParser xmlPullParser0, Menu menu0, boolean z) {
        int v = IconicsMenuInflaterUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmlPullParser0);
        String s = (String)0;
        int v1 = 0;
        int v2 = 0;
        while(v2 == 0) {
            switch(v) {
                case 1: {
                    throw IconicsMenuInflaterUtil.iwj.cEs();
                }
                case 2: {
                    if(v1 == 0) {
                        String s1 = xmlPullParser0.getName();
                        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(s1, "parser.name");
                        switch(s1) {
                            case "item": {
                                IconicsMenuInflaterUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, menu0);
                                break;
                            }
                            case "menu": {
                                if(z) {
                                    IconicsMenuInflaterUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, xmlPullParser0, menu0, true);
                                }
                                break;
                            }
                            default: {
                                s = s1;
                                v1 = 1;
                            }
                        }
                    }
                    break;
                }
                case 3: {
                    String s2 = xmlPullParser0.getName();
                    Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(s2, "parser.name");
                    if(v1 != 0 && (Intrinsics.areEqual(s2, s))) {
                        s = (String)0;
                        v1 = 0;
                    }
                    else if(Intrinsics.areEqual("menu", s2)) {
                        v2 = 1;
                    }
                }
            }
            v = xmlPullParser0.next();
        }
    }

    private final RuntimeException cEs() {
        return new RuntimeException("Unexpected end of document");
    }
}

