package com.dji.industry.pandora.uikit.dialog;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface.OnShowListener;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.dji.industry.pandora.R.color;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.GravityEnum;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.InputCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.ListCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.ListCallbackMultiChoice;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.ListCallbackSingleChoice;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.ListLongCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.StackingBehavior;
import com.dji.industry.pandora.uikit.materialdialogs.Theme;
import com.dji.industry.pandora.utils.AndUtil;
import java.text.NumberFormat;
import java.util.Collection;

public class SimpleDialog extends MaterialDialog {
    public static class Builder extends com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder {
        private GravityEnum cgF;
        private int cgG;

        public Builder(Context context0) {
        }

        private void EC() {
            this.ge(AndUtil.jb(color.dialog_title_gray)).gk(AndUtil.jb(color.dialog_content_gray)).gx(AndUtil.jb(color.dialog_btn_gray)).gB(AndUtil.jb(color.dialog_btn_gray)).gt(this.cgG).gK(AndUtil.jb(color.dialog_btn_blue)).gQ(AndUtil.jb(color.dialog_bg_white)).gJ(color.dialog_bg_white).gb(AndUtil.jb(color.dialog_btn_blue)).gH(color.dialog_bg_white).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum.CENTER).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cgF).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum.CENTER).OO0(1.2f).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Theme.LIGHT);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder IIllllllll(Object object0) {
        }

        public Builder IIlllllllll(Object object0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Il(String s, String s1) {
        }

        public Builder Ill(String s, String s1) {
            super.Il(s, s1);
            return this;
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Illllllllllllllllllllllllllll(CharSequence charSequence0) {
            return this.Kkkkkkkkkk(charSequence0);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Kk(CharSequence charSequence0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Kkk(CharSequence charSequence0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Kkkk(CharSequence charSequence0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Kkkkk(CharSequence charSequence0) {
        }

        public Builder Kkkkkk(CharSequence charSequence0) {
        }

        public Builder Kkkkkkk(CharSequence charSequence0) {
            super.Kkkk(charSequence0);
            return this;
        }

        public Builder Kkkkkkkk(CharSequence charSequence0) {
        }

        public Builder Kkkkkkkkk(CharSequence charSequence0) {
        }

        public Builder Kkkkkkkkkk(CharSequence charSequence0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Kkkkkkkkkkkk(Drawable drawable0) {
        }

        public Builder Kkkkkkkkkkkkk(Drawable drawable0) {
            super.Kkkkkkkkkkkk(drawable0);
            return this;
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Kkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Kkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
            super.Kkkkkkkkkkkkkkkkkkkkk(v, v1, v2);
            return this;
        }

        public Builder OO0(float f) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder QQOOOOOOOOO(float f) {
        }

        public Builder QU() {
        }

        public Builder QV() {
        }

        public Builder QW() {
        }

        public Builder QX() {
        }

        public SimpleDialog QY() {
        }

        public SimpleDialog QZ() {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public MaterialDialog Ra() {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public MaterialDialog Rb() {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Rc() {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Rd() {
            return this.QW();
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Re() {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Rf() {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Uuuuu(int v, int v1) {
        }

        public Builder Uuuuuu(int v, int v1) {
            super.Uuuuu(v, v1);
            return this;
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwww(int v, boolean z) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwww(int v, boolean z) {
        }

        public Builder Wwwwwwwwwwwww(int v, boolean z) {
        }

        public Builder Wwwwwwwwwwwwww(int v, boolean z) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwww(View view0, boolean z) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwww(int[] arr_v) {
        }

        public Builder Wwwwwwwwwwwwwwww(View view0, boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwww(int[] arr_v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwww(colorStateList0);
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gravityEnum0);
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(materialDialog$SingleButtonCallback0);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(materialDialog$SingleButtonCallback0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_charSequence);
            return this;
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnKeyListener dialogInterface$OnKeyListener0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, boolean z1) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnKeyListener dialogInterface$OnKeyListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, boolean z1) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, v, z1);
            return this;
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, InputCallback materialDialog$InputCallback0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, InputCallback materialDialog$InputCallback0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, z, materialDialog$InputCallback0);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DialogAction dialogAction0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dialogAction0);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ListCallbackSingleChoice materialDialog$ListCallbackSingleChoice0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnShowListener dialogInterface$OnShowListener0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dialogInterface$OnShowListener0);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0, Typeface typeface1) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Adapter recyclerView$Adapter0, LayoutManager recyclerView$LayoutManager0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recyclerView$Adapter0, recyclerView$LayoutManager0);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListCallback materialDialog$ListCallback0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListLongCallback materialDialog$ListLongCallback0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StackingBehavior stackingBehavior0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Theme theme0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, InputCallback materialDialog$InputCallback0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z, InputCallback materialDialog$InputCallback0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, boolean z, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormat numberFormat0) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer, ListCallbackMultiChoice materialDialog$ListCallbackMultiChoice0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleDialog simpleDialog0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, InputCallback materialDialog$InputCallback0) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, materialDialog$InputCallback0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, InputCallback materialDialog$InputCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DialogAction dialogAction0) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dialogAction0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ListCallbackSingleChoice materialDialog$ListCallbackSingleChoice0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, z, compoundButton$OnCheckedChangeListener0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnShowListener dialogInterface$OnShowListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0, Typeface typeface1) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Adapter recyclerView$Adapter0, LayoutManager recyclerView$LayoutManager0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListCallback materialDialog$ListCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListLongCallback materialDialog$ListLongCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StackingBehavior stackingBehavior0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Theme theme0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, InputCallback materialDialog$InputCallback0) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, charSequence1, materialDialog$InputCallback0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z, InputCallback materialDialog$InputCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, boolean z, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormat numberFormat0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_integer);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer, ListCallbackMultiChoice materialDialog$ListCallbackMultiChoice0) {
        }

        public Builder Z(boolean z) {
        }

        public Builder aa(boolean z) {
        }

        public Builder ab(boolean z) {
        }

        public Builder ac(boolean z) {
        }

        public Builder ad(boolean z) {
        }

        public Builder ae(boolean z) {
        }

        public Builder af(boolean z) {
            super.ag(z);
            return this;
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder ag(boolean z) {
            return this.af(z);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder ah(boolean z) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder ai(boolean z) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder aj(boolean z) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder ak(boolean z) {
            return this.ab(z);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder al(boolean z) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder am(boolean z) {
        }

        public Builder cZ(String s) {
            super.da(s);
            return this;
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder da(String s) {
        }

        public Builder fY(int v) {
        }

        public Builder fZ(int v) {
        }

        public Builder gA(int v) {
        }

        public Builder gB(int v) {
        }

        public Builder gC(int v) {
        }

        public Builder gD(int v) {
        }

        public Builder gE(int v) {
        }

        public Builder gF(int v) {
        }

        public Builder gG(int v) {
        }

        public Builder gH(int v) {
        }

        public Builder gI(int v) {
            super.hj(v);
            return this;
        }

        public Builder gJ(int v) {
        }

        public Builder gK(int v) {
        }

        public Builder gL(int v) {
        }

        public Builder gM(int v) {
        }

        public Builder gN(int v) {
        }

        public Builder gO(int v) {
            super.hd(v);
            return this;
        }

        public Builder gP(int v) {
            super.hc(v);
            return this;
        }

        public Builder gQ(int v) {
        }

        public Builder gR(int v) {
        }

        public Builder gS(int v) {
        }

        public Builder gT(int v) {
        }

        public Builder gU(int v) {
        }

        public Builder gV(int v) {
            super.gW(v);
            return this;
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder gW(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder gX(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder gY(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder gZ(int v) {
        }

        public Builder ga(int v) {
        }

        public Builder gb(int v) {
        }

        public Builder gc(int v) {
            super.hP(v);
            return this;
        }

        public Builder gd(int v) {
        }

        public Builder ge(int v) {
        }

        public Builder gf(int v) {
        }

        public Builder gg(int v) {
        }

        public Builder gh(int v) {
        }

        public Builder gi(int v) {
        }

        public Builder gj(int v) {
            super.hI(v);
            return this;
        }

        public Builder gk(int v) {
        }

        public Builder gl(int v) {
        }

        public Builder gm(int v) {
        }

        public Builder gn(int v) {
        }

        public Builder go(int v) {
        }

        public Builder gp(int v) {
        }

        public Builder gq(int v) {
        }

        public Builder gr(int v) {
        }

        public Builder gs(int v) {
            super.hz(v);
            return this;
        }

        public Builder gt(int v) {
        }

        public Builder gu(int v) {
        }

        public Builder gv(int v) {
        }

        public Builder gw(int v) {
        }

        public Builder gx(int v) {
        }

        public Builder gy(int v) {
        }

        public Builder gz(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hA(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hB(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hC(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hD(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hE(int v) {
            return this.gn(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hF(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hG(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hH(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hI(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hJ(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hK(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hL(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hM(int v) {
            return this.gf(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hN(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hO(int v) {
            return this.gd(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hP(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hQ(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hR(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hS(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hT(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder ha(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hb(int v) {
            return this.gQ(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hc(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hd(int v) {
            return this.gO(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder he(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hf(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hg(int v) {
            return this.gL(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hh(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hi(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hj(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hk(int v) {
            return this.gH(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hl(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hm(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hn(int v) {
            return this.gE(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder ho(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hp(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hq(int v) {
            return this.gB(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hr(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hs(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder ht(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hu(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hv(int v) {
            return this.gw(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hw(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hx(int v) {
            return this.gu(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hy(int v) {
            return this.gt(v);
        }

        @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$Builder
        public com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.Builder hz(int v) {
        }
    }

    protected Builder cgD;
    private static boolean cga;
    private Context mContext;

    static {
    }

    protected SimpleDialog(Builder simpleDialog$Builder0) {
    }

    private void O0000(Context context0) {

        class com.dji.industry.pandora.uikit.dialog.SimpleDialog.1 implements Application.ActivityLifecycleCallbacks {
            final SimpleDialog cgE;
            final Application cgd;
            final Context val$context;

            com.dji.industry.pandora.uikit.dialog.SimpleDialog.1(Context context0, Application application0) {
                SimpleDialog.this = simpleDialog0;
                this.val$context = context0;
                this.cgd = application0;
                super();
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity0, Bundle bundle0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity0) {
            }
        }

    }

    protected void QB() {
    }

    private boolean QF() {
    }

    public static boolean QG() {
        return SimpleDialog.cga;
    }

    protected void Qz() {
    }

    public static void X(boolean z) {
    }

    @Override  // android.app.Dialog
    protected void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog
    public void show() {
    }
}

