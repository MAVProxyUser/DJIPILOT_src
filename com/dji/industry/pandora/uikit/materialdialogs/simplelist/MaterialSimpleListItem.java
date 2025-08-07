package com.dji.industry.pandora.uikit.materialdialogs.simplelist;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;

public class MaterialSimpleListItem {
    public static class Builder {
        int backgroundColor;
        protected CharSequence cjl;
        private final Context context;
        protected Drawable icon;
        int iconPadding;
        protected long id;
        Object tag;

        public Builder(Context context0) {
        }

        public Builder IIlllllll(Object object0) {
            this.tag = object0;
            return this;
        }

        public Builder Illlllllllllllllllllllllll(CharSequence charSequence0) {
        }

        public Builder Illllllllllllllllllllllllll(long v) {
            this.id = v;
            return this;
        }

        public Builder Kkkkkkkkkkk(Drawable drawable0) {
        }

        public MaterialSimpleListItem SE() {
            return new MaterialSimpleListItem(this, null);
        }

        public Builder iA(int v) {
        }

        public Builder iB(int v) {
            return this.iz(this.context.getResources().getDimensionPixelSize(v));
        }

        public Builder iC(int v) {
        }

        public Builder iD(int v) {
        }

        public Builder iE(int v) {
            return this.iD(DialogUtils.Wwwwwwwwwwwwwwwww(this.context, v));
        }

        public Builder iF(int v) {
        }

        public Builder iy(int v) {
            return this.Kkkkkkkkkkk(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, v));
        }

        public Builder iz(int v) {
        }
    }

    private final Builder cmu;

    private MaterialSimpleListItem(Builder materialSimpleListItem$Builder0) {
    }

    MaterialSimpleListItem(Builder materialSimpleListItem$Builder0, com.dji.industry.pandora.uikit.materialdialogs.simplelist.MaterialSimpleListItem.1 materialSimpleListItem$10) {
    }

    public CharSequence SD() {
    }

    public int getBackgroundColor() {
    }

    public Drawable getIcon() {
    }

    public int getIconPadding() {
        return this.cmu.iconPadding;
    }

    public long getId() {
    }

    public Object getTag() {
    }

    @Override
    public String toString() {
        return this.SD() == null ? "(no content)" : this.SD().toString();
    }

    class com.dji.industry.pandora.uikit.materialdialogs.simplelist.MaterialSimpleListItem.1 {
    }

}

