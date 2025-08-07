package com.mikepenz.iconics.typeface;

import android.graphics.Typeface;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public class GenericFont implements ITypeface {
    public final class Icon implements IIcon {
        private final char character;
        private final String customName;
        private ITypeface ivM;
        final GenericFont ivN;

        public Icon(GenericFont genericFont0, char c) {
        }

        public Icon(GenericFont genericFont0, String s, char c) {
        }

        public final Icon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ITypeface iTypeface0) {
        }

        @Override  // com.mikepenz.iconics.typeface.IIcon
        public char getCharacter() {
        }

        @Override  // com.mikepenz.iconics.typeface.IIcon
        public String getFormattedName() {
        }

        @Override  // com.mikepenz.iconics.typeface.IIcon
        public String getName() {
        }

        @Override  // com.mikepenz.iconics.typeface.IIcon
        public ITypeface getTypeface() {
            ITypeface iTypeface0 = this.ivM;
            return iTypeface0 == null ? this.ivN : iTypeface0;
        }
    }

    private final String bgH;
    private final String ivH;
    private final String ivI;
    private final int ivJ;
    private final String ivK;
    private final HashMap ivL;

    protected GenericFont() {
    }

    public GenericFont(String s, int v) {
    }

    public GenericFont(String s, String s1) {
    }

    public GenericFont(String s, String s1, String s2, int v) {
    }

    public GenericFont(String s, String s1, String s2, String s3) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "name");
        this.ivL.put(this.getMappingPrefix() + "_" + s, Character.valueOf(c));
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getAuthor() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public Map getCharacters() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getDescription() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getFontName() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public int getFontRes() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public IIcon getIcon(String s) {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public int getIconCount() {
        return this.getCharacters().size();
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public List getIcons() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getLicense() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getLicenseUrl() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getMappingPrefix() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public Typeface getRawTypeface() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getUrl() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getVersion() {
    }
}

