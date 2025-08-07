package com.mikepenz.iconics.typeface;

import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.mikepenz.iconics.Iconics;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

public interface ITypeface {
    public static final class DefaultImpls {
        public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ITypeface iTypeface0) {
            Object object0;
            try {
                object0 = Result.constructor-impl(ResourcesCompat.Wwwwwwwwwwwwwwww(Iconics.getApplicationContext(), iTypeface0.getFontRes()));
            }
            catch(Throwable throwable0) {
                object0 = Result.constructor-impl(ResultKt.az(throwable0));
            }
            if(Result.isFailure-impl(object0)) {
                object0 = null;
            }
            Typeface typeface0 = (Typeface)object0;
            if(typeface0 == null) {
                typeface0 = Typeface.DEFAULT;
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(typeface0, "Typeface.DEFAULT");
            }
            return typeface0;
        }
    }

    String getAuthor();

    Map getCharacters();

    String getDescription();

    String getFontName();

    int getFontRes();

    IIcon getIcon(String arg1);

    int getIconCount();

    List getIcons();

    String getLicense();

    String getLicenseUrl();

    String getMappingPrefix();

    Typeface getRawTypeface();

    String getUrl();

    String getVersion();
}

