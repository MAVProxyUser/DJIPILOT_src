package com.dji.industry.pandora.uikit.materialdialogs;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface.OnShowListener;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Handler;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.WindowManager.BadTokenException;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pandora.R.id;
import com.dji.industry.pandora.R.layout;
import com.dji.industry.pandora.uikit.materialdialogs.internal.MDButton;
import com.dji.industry.pandora.uikit.materialdialogs.internal.ThemeSingleton;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class MaterialDialog extends DialogBase implements View.OnClickListener, InternalListCallback {
    public static class Builder {
        protected int backgroundColor;
        protected boolean cancelable;
        protected boolean canceledOnTouchOutside;
        protected DialogInterface.OnShowListener ciG;
        protected SingleButtonCallback cjA;
        protected SingleButtonCallback cjB;
        protected ListCallback cjC;
        protected ListLongCallback cjD;
        protected ListCallbackSingleChoice cjE;
        protected ListCallbackMultiChoice cjF;
        protected boolean cjG;
        protected boolean cjH;
        protected float cjI;
        protected int cjJ;
        protected Integer[] cjK;
        protected Integer[] cjL;
        protected boolean cjM;
        protected Typeface cjN;
        protected Typeface cjO;
        protected boolean cjP;
        protected int cjQ;
        protected Adapter cjR;
        protected LayoutManager cjS;
        protected DialogInterface.OnDismissListener cjT;
        protected DialogInterface.OnCancelListener cjU;
        protected DialogInterface.OnKeyListener cjV;
        protected StackingBehavior cjW;
        protected boolean cjX;
        protected int cjY;
        protected int cjZ;
        protected GravityEnum cje;
        protected GravityEnum cjf;
        protected GravityEnum cjg;
        protected GravityEnum cjh;
        protected GravityEnum cji;
        protected GravityEnum cjj;
        protected int cjk;
        protected CharSequence cjl;
        protected CharSequence cjm;
        protected CharSequence cjn;
        protected CharSequence cjo;
        protected boolean cjp;
        protected boolean cjq;
        protected boolean cjr;
        protected int cjs;
        protected ColorStateList cjt;
        protected ColorStateList cju;
        protected ColorStateList cjv;
        protected ColorStateList cjw;
        protected ColorStateList cjx;
        protected SingleButtonCallback cjy;
        protected SingleButtonCallback cjz;
        protected boolean ckA;
        protected boolean ckB;
        protected boolean ckC;
        protected int ckD;
        protected int ckE;
        protected int ckF;
        protected int ckG;
        protected boolean cka;
        protected boolean ckb;
        protected int ckc;
        protected CharSequence ckd;
        protected CharSequence cke;
        protected InputCallback ckf;
        protected boolean ckg;
        protected boolean ckh;
        protected int cki;
        protected int ckj;
        protected int ckk;
        protected int ckl;
        protected int ckm;
        protected int[] ckn;
        protected CharSequence cko;
        protected boolean ckp;
        protected CompoundButton.OnCheckedChangeListener ckq;
        protected InputFilter[] ckr;
        protected String cks;
        protected NumberFormat ckt;
        protected boolean cku;
        protected boolean ckv;
        protected boolean ckw;
        protected boolean ckx;
        protected boolean cky;
        protected boolean ckz;
        protected int contentColor;
        protected Context context;
        protected View customView;
        protected Drawable icon;
        protected int inputType;
        protected ArrayList items;
        protected int listSelector;
        protected int progress;
        protected Object tag;
        protected Theme theme;
        protected CharSequence title;
        protected int titleColor;

        public Builder(Context context0) {
        }

        public Builder IIllllllll(Object object0) {
        }

        public Builder Il(String s, String s1) {
        }

        public Builder Illllllllllllllllllllllllllll(CharSequence charSequence0) {
        }

        public Builder Kk(CharSequence charSequence0) {
        }

        public Builder Kkk(CharSequence charSequence0) {
            this.cjm = charSequence0;
            return this;
        }

        public Builder Kkkk(CharSequence charSequence0) {
            this.cjn = charSequence0;
            return this;
        }

        public Builder Kkkkk(CharSequence charSequence0) {
        }

        public Builder Kkkkkkkkkkkk(Drawable drawable0) {
            this.icon = drawable0;
            return this;
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
        }

        public final int QC() {
        }

        public final int QD() {
        }

        public Builder QQOOOOOOOOO(float f) {
        }

        public MaterialDialog Ra() {
        }

        public MaterialDialog Rb() {
        }

        public Builder Rc() {
            this.ckh = true;
            return this;
        }

        public Builder Rd() {
        }

        public Builder Re() {
            this.cjG = true;
            return this;
        }

        public Builder Rf() {
            this.cjH = true;
            return this;
        }

        public final int Sf() {
        }

        public final Typeface Sg() {
            return this.cjN;
        }

        private void Sh() {
            if(ThemeSingleton.ar(false) == null) {
                return;
            }
            ThemeSingleton themeSingleton0 = ThemeSingleton.SC();
            if(themeSingleton0.cmj) {
                this.theme = Theme.DARK;
            }
            if(themeSingleton0.titleColor != 0) {
                this.titleColor = themeSingleton0.titleColor;
            }
            if(themeSingleton0.contentColor != 0) {
                this.contentColor = themeSingleton0.contentColor;
            }
            if(themeSingleton0.cju != null) {
                this.cju = themeSingleton0.cju;
            }
            if(themeSingleton0.cjw != null) {
                this.cjw = themeSingleton0.cjw;
            }
            if(themeSingleton0.cjv != null) {
                this.cjv = themeSingleton0.cjv;
            }
            if(themeSingleton0.cjZ != 0) {
                this.cjZ = themeSingleton0.cjZ;
            }
            if(themeSingleton0.icon != null) {
                this.icon = themeSingleton0.icon;
            }
            if(themeSingleton0.backgroundColor != 0) {
                this.backgroundColor = themeSingleton0.backgroundColor;
            }
            if(themeSingleton0.cjY != 0) {
                this.cjY = themeSingleton0.cjY;
            }
            if(themeSingleton0.ckD != 0) {
                this.ckD = themeSingleton0.ckD;
            }
            if(themeSingleton0.listSelector != 0) {
                this.listSelector = themeSingleton0.listSelector;
            }
            if(themeSingleton0.ckE != 0) {
                this.ckE = themeSingleton0.ckE;
            }
            if(themeSingleton0.ckF != 0) {
                this.ckF = themeSingleton0.ckF;
            }
            if(themeSingleton0.ckG != 0) {
                this.ckG = themeSingleton0.ckG;
            }
            if(themeSingleton0.cjs != 0) {
                this.cjs = themeSingleton0.cjs;
            }
            if(themeSingleton0.cjx != null) {
                this.cjx = themeSingleton0.cjx;
            }
            this.cje = themeSingleton0.cje;
            this.cjf = themeSingleton0.cjf;
            this.cjg = themeSingleton0.cjg;
            this.cjh = themeSingleton0.cjh;
            this.cji = themeSingleton0.cji;
        }

        public Builder Uuuuu(int v, int v1) {
            return this.Kkkkkkkkkkkkkkkkkkkkk(v, v1, 0);
        }

        public Builder Wwwwwwwwwww(int v, boolean z) {
            CharSequence charSequence0 = this.context.getText(v);
            if(z) {
                charSequence0 = Html.fromHtml(charSequence0.toString().replace("\n", "<br/>"));
            }
            return this.Kk(charSequence0);
        }

        public Builder Wwwwwwwwwwww(int v, boolean z) {
        }

        public Builder Wwwwwwwwwwwwwww(View view0, boolean z) {
        }

        public Builder Wwwwwwwwwwwwwww(int[] arr_v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwww(ColorStateList colorStateList0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
            this.cjh = gravityEnum0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
            this.cji = gravityEnum0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
            this.cjy = materialDialog$SingleButtonCallback0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum gravityEnum0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
            this.cjA = materialDialog$SingleButtonCallback0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
            if(this.customView == null) {
                if(z) {
                    this.cka = true;
                    this.progress = -2;
                    return this;
                }
                this.cku = false;
                this.cka = false;
                this.progress = -1;
                this.ckc = v;
                return this;
            }
            throw new IllegalStateException("You cannot set progress() when you\'re using a custom view.");
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback materialDialog$SingleButtonCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence) {
            if(this.customView == null) {
                this.items = new ArrayList();
                Collections.addAll(this.items, arr_charSequence);
                return this;
            }
            throw new IllegalStateException("You cannot set items() when you\'re using a custom view.");
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnKeyListener dialogInterface$OnKeyListener0) {
            this.cjV = dialogInterface$OnKeyListener0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, boolean z1) {
            this.ckb = z1;
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, v);
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, InputCallback materialDialog$InputCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, InputCallback materialDialog$InputCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DialogAction dialogAction0) {
            switch(dialogAction0) {
                case ckH: {
                    this.ckF = v;
                    return this;
                }
                case ckI: {
                    this.ckG = v;
                    return this;
                }
                default: {
                    this.ckE = v;
                    return this;
                }
            }
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ListCallbackSingleChoice materialDialog$ListCallbackSingleChoice0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnShowListener dialogInterface$OnShowListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0, Typeface typeface1) {
            this.cjO = typeface0;
            this.cjN = typeface1;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Adapter recyclerView$Adapter0, LayoutManager recyclerView$LayoutManager0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListCallback materialDialog$ListCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListLongCallback materialDialog$ListLongCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StackingBehavior stackingBehavior0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Theme theme0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, InputCallback materialDialog$InputCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z, InputCallback materialDialog$InputCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, boolean z, CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormat numberFormat0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer, ListCallbackMultiChoice materialDialog$ListCallbackMultiChoice0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFilter[] arr_inputFilter) {
        }

        public Builder ag(boolean z) {
        }

        public Builder ah(boolean z) {
        }

        public Builder ai(boolean z) {
        }

        public Builder aj(boolean z) {
        }

        public Builder ak(boolean z) {
        }

        public Builder al(boolean z) {
        }

        public Builder am(boolean z) {
        }

        public Builder da(String s) {
        }

        public Builder gW(int v) {
        }

        public Builder gX(int v) {
        }

        public Builder gY(int v) {
            this.cjQ = v;
            return this;
        }

        public Builder gZ(int v) {
        }

        public final Context getContext() {
            return this.context;
        }

        public Builder hA(int v) {
        }

        public Builder hB(int v) {
            return this.hD(DialogUtils.Wwww(this.context, v));
        }

        public Builder hC(int v) {
        }

        public Builder hD(int v) {
            this.cjZ = v;
            this.ckx = true;
            return this;
        }

        public Builder hE(int v) {
        }

        public Builder hF(int v) {
        }

        public Builder hG(int v) {
        }

        public Builder hH(int v) {
            this.contentColor = v;
            this.ckw = true;
            return this;
        }

        public Builder hI(int v) {
        }

        public Builder hJ(int v) {
        }

        public Builder hK(int v) {
            this.icon = ResourcesCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context.getResources(), v, null);
            return this;
        }

        public Builder hL(int v) {
        }

        public Builder hM(int v) {
            return this.hN(DialogUtils.Wwwwwwwwwwwwwwwww(this.context, v));
        }

        public Builder hN(int v) {
            this.titleColor = v;
            this.ckv = true;
            return this;
        }

        public Builder hO(int v) {
            return this.hQ(DialogUtils.Wwww(this.context, v));
        }

        public Builder hP(int v) {
            return this.hQ(DialogUtils.Wwwwwwwwwwwwwwwww(this.context, v));
        }

        public Builder hQ(int v) {
        }

        public Builder hR(int v) {
        }

        public Builder hS(int v) {
        }

        public Builder hT(int v) {
        }

        public Builder ha(int v) {
        }

        public Builder hb(int v) {
            this.backgroundColor = v;
            return this;
        }

        public Builder hc(int v) {
        }

        public Builder hd(int v) {
        }

        public Builder he(int v) {
        }

        public Builder hf(int v) {
        }

        public Builder hg(int v) {
        }

        public Builder hh(int v) {
        }

        public Builder hi(int v) {
            this.ckE = v;
            this.ckF = v;
            this.ckG = v;
            return this;
        }

        public Builder hj(int v) {
        }

        public Builder hk(int v) {
            this.listSelector = v;
            return this;
        }

        public Builder hl(int v) {
        }

        public Builder hm(int v) {
        }

        public Builder hn(int v) {
        }

        public Builder ho(int v) {
            return this.Wwwwwwwwwwwwwwwwwwwww(DialogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, v, null));
        }

        public Builder hp(int v) {
        }

        public Builder hq(int v) {
        }

        public Builder hr(int v) {
        }

        public Builder hs(int v) {
        }

        public Builder ht(int v) {
        }

        public Builder hu(int v) {
            return this.Wwwwwwwwwwwwwwwwwwww(DialogUtils.Kkkkkkkkkkkkkkkkkkkkkk(this.context, v));
        }

        public Builder hv(int v) {
        }

        public Builder hw(int v) {
        }

        public Builder hx(int v) {
            return this.Wwwwwwwwwwwwwwwwwww(DialogUtils.Www(this.context, v));
        }

        public Builder hy(int v) {
        }

        public Builder hz(int v) {
        }
    }

    static class DialogException extends WindowManager.BadTokenException {
        DialogException(String s) {
        }
    }

    public interface InputCallback {
        void onInput(MaterialDialog arg1, CharSequence arg2);
    }

    public interface ListCallback {
        void onSelection(MaterialDialog arg1, View arg2, int arg3, CharSequence arg4);
    }

    public interface ListCallbackMultiChoice {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog arg1, Integer[] arg2, CharSequence[] arg3);
    }

    public interface ListCallbackSingleChoice {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog arg1, View arg2, int arg3, CharSequence arg4);
    }

    public interface ListLongCallback {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog arg1, View arg2, int arg3, CharSequence arg4);
    }

    static enum ListType {
        REGULAR,
        SINGLE,
        MULTI;

        public static int getLayoutForType(ListType materialDialog$ListType0) {
            switch(com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.4.ciB[materialDialog$ListType0.ordinal()]) {
                case 1: {
                    return layout.md_listitem;
                }
                case 2: {
                    return layout.md_listitem_singlechoice;
                }
                case 3: {
                    return layout.md_listitem_multichoice;
                }
                default: {
                    throw new IllegalArgumentException("Not a valid list type");
                }
            }
        }
    }

    public interface SingleButtonCallback {
        void onClick(MaterialDialog arg1, DialogAction arg2);
    }

    ProgressBar bDz;
    protected TextView bMm;
    protected final Builder ciK;
    protected TextView ciL;
    EditText ciM;
    View ciN;
    FrameLayout ciO;
    TextView ciP;
    TextView ciQ;
    TextView ciR;
    CheckBox ciS;
    MDButton ciT;
    MDButton ciU;
    MDButton ciV;
    ListType ciW;
    List ciX;
    private final Handler handler;
    protected ImageView icon;
    RecyclerView recyclerView;

    protected MaterialDialog(Builder materialDialog$Builder0) {
    }

    private boolean C(View view0) {
    }

    public final void Illllllllllllllllllllllllll(CharSequence charSequence0) {
    }

    public final void Illlllllllllllllllllllllllll(CharSequence charSequence0) {
    }

    private boolean QF() {
        Context context0 = this.getContext();
        if((context0 instanceof Activity)) {
            return ((Activity)context0).isFinishing();
        }
        if((context0 instanceof ContextWrapper)) {
            Context context1 = ((ContextWrapper)context0).getBaseContext();
            return ((context1 instanceof Activity)) && (((Activity)context1).isFinishing());
        }
        return false;
    }

    public final Builder RK() {
    }

    final void RL() {

        class com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.1 implements ViewTreeObserver.OnGlobalLayoutListener {
            final MaterialDialog ciY;

            com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.1(MaterialDialog materialDialog0) {
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
                if(Build.VERSION.SDK_INT < 16) {
                    this.ciY.recyclerView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
                else {
                    this.ciY.recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                if(this.ciY.ciW == ListType.ckI || this.ciY.ciW == ListType.ckJ) {
                    if(this.ciY.ciW == ListType.ckI) {
                        if(this.ciY.ciK.cjJ < 0) {
                            return;
                        }
                        this.ciY.recyclerView.post(new Runnable(this.ciY.ciK.cjJ) {
                            final int ciZ;
                            final com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.1 cja;

                            @Override
                            public void run() {
                            }
                        });
                        return;
                    }
                    if(this.ciY.ciX != null && this.ciY.ciX.size() != 0) {
                        Collections.sort(this.ciY.ciX);
                        int v = (int)(((Integer)this.ciY.ciX.get(0)));
                        this.ciY.recyclerView.post(new Runnable(v) {
                            final int ciZ;
                            final com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.1 cja;

                            @Override
                            public void run() {
                            }
                        });
                    }
                }
            }
        }

    }

    final void RM() {
    }

    final Drawable RN() {
    }

    public boolean RO() {
    }

    private boolean RP() {
        if(this.ciK.cjF == null) {
            return false;
        }
        Collections.sort(this.ciX);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.ciX) {
            Integer integer0 = (Integer)object0;
            if(((int)integer0) < 0 || ((int)integer0) > this.ciK.items.size() - 1) {
                continue;
            }
            arrayList0.add(this.ciK.items.get(integer0.intValue()));
        }
        return this.ciK.cjF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, ((Integer[])this.ciX.toArray(new Integer[this.ciX.size()])), ((CharSequence[])arrayList0.toArray(new CharSequence[arrayList0.size()])));
    }

    public final EditText RQ() {
    }

    public ImageView RR() {
    }

    public final TextView RS() {
    }

    public final boolean RT() {
    }

    public final int RU() {
    }

    public final void RV() {
    }

    public final int RW() {
    }

    public ProgressBar RX() {
    }

    public final boolean RY() {
        return this.ciK.cka;
    }

    public final int RZ() {
    }

    public Integer[] Sa() {
    }

    public void Sb() {
    }

    public void Sc() {
        this.ap(true);
    }

    void Sd() {

        class com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.3 implements TextWatcher {
            final MaterialDialog ciY;

            com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.3(MaterialDialog materialDialog0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }

    }

    private void Se() {
    }

    void Wwwwwwwwww(int v, boolean z) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer) {
    }

    Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction dialogAction0, boolean z) {
    }

    public final MDButton Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction dialogAction0) {
        switch(dialogAction0) {
            case ckH: {
                return this.ciU;
            }
            case ckI: {
                return this.ciV;
            }
            default: {
                return this.ciT;
            }
        }
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Typeface typeface0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction dialogAction0, int v) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction dialogAction0, CharSequence charSequence0) {
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.DefaultRvAdapter$InternalListCallback
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, View view0, int v, CharSequence charSequence0, boolean z) {
        boolean z1 = false;
        if(!view0.isEnabled()) {
            return false;
        }
        if(this.ciW != null && this.ciW != ListType.ckH) {
            if(this.ciW == ListType.ckJ) {
                CheckBox checkBox0 = (CheckBox)view0.findViewById(id.md_control);
                if(!checkBox0.isEnabled()) {
                    return false;
                }
                if((this.ciX.contains(Integer.valueOf(v)) ^ 1) != 0) {
                    this.ciX.add(Integer.valueOf(v));
                    if(this.ciK.cjG) {
                        if(this.RP()) {
                            checkBox0.setChecked(true);
                            return true;
                        }
                        this.ciX.remove(Integer.valueOf(v));
                        return true;
                    }
                    checkBox0.setChecked(true);
                    return true;
                }
                this.ciX.remove(Integer.valueOf(v));
                if(this.ciK.cjG) {
                    if(this.RP()) {
                        checkBox0.setChecked(false);
                        return true;
                    }
                    this.ciX.add(Integer.valueOf(v));
                    return true;
                }
                checkBox0.setChecked(false);
                return true;
            }
            if(this.ciW == ListType.ckI) {
                RadioButton radioButton0 = (RadioButton)view0.findViewById(id.md_control);
                if(!radioButton0.isEnabled()) {
                    return false;
                }
                int v1 = this.ciK.cjJ;
                if((this.ciK.cjM) && this.ciK.cjm == null) {
                    this.dismiss();
                    this.ciK.cjJ = v;
                    this.C(view0);
                }
                else if(this.ciK.cjH) {
                    this.ciK.cjJ = v;
                    z1 = this.C(view0);
                    this.ciK.cjJ = v1;
                }
                else {
                    z1 = true;
                }
                if(z1) {
                    this.ciK.cjJ = v;
                    radioButton0.setChecked(true);
                    this.ciK.cjR.notifyItemChanged(v1);
                    this.ciK.cjR.notifyItemChanged(v);
                    return true;
                }
            }
            return true;
        }
        if(this.ciK.cjM) {
            this.dismiss();
        }
        if(!z && this.ciK.cjC != null) {
            this.ciK.cjC.onSelection(this, view0, v, ((CharSequence)this.ciK.items.get(v)));
        }
        return !z || this.ciK.cjD == null ? true : this.ciK.cjD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, view0, v, ((CharSequence)this.ciK.items.get(v)));
    }

    public void an(boolean z) {
        CheckBox checkBox0 = this.ciS;
        if(checkBox0 != null) {
            checkBox0.setChecked(z);
        }
    }

    public void ao(boolean z) {
        if(this.ciW != null && this.ciW == ListType.ckJ) {
            if(this.ciK.cjR != null && ((this.ciK.cjR instanceof DefaultRvAdapter))) {
                List list0 = this.ciX;
                if(list0 != null) {
                    list0.clear();
                }
                this.ciK.cjR.notifyDataSetChanged();
                if((z) && this.ciK.cjF != null) {
                    this.RP();
                }
                return;
            }
            throw new IllegalStateException("You can only use clearSelectedIndices() with the default adapter implementation.");
        }
        throw new IllegalStateException("You can only use clearSelectedIndices() with multi choice list dialogs.");
    }

    public void ap(boolean z) {
    }

    @Override  // android.app.Dialog
    public void dismiss() {
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.DialogBase
    public View findViewById(int v) {
    }

    public final View getCustomView() {
        return this.ciK.customView;
    }

    public final ArrayList getItems() {
        return this.ciK.items;
    }

    public RecyclerView getRecyclerView() {
    }

    public int getSelectedIndex() {
    }

    public Object getTag() {
    }

    public final TextView getTitleView() {
    }

    public final View getView() {
    }

    public final void ik(int v) {
    }

    public final void il(int v) {
    }

    public final boolean isCancelled() {
    }

    public final void notifyItemChanged(int v) {
    }

    public final void notifyItemInserted(int v) {
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        DialogAction dialogAction0 = (DialogAction)view0.getTag();
        switch(dialogAction0) {
            case ckH: {
                if(this.ciK.cjA != null) {
                    this.ciK.cjA.onClick(this, dialogAction0);
                }
                if(this.ciK.cjM) {
                    this.dismiss();
                }
                break;
            }
            case ckI: {
                if(this.ciK.cjz != null) {
                    this.ciK.cjz.onClick(this, dialogAction0);
                }
                if(this.ciK.cjM) {
                    this.cancel();
                }
                break;
            }
            case ckJ: {
                if(this.ciK.cjy != null) {
                    this.ciK.cjy.onClick(this, dialogAction0);
                }
                if(!this.ciK.cjH) {
                    this.C(view0);
                }
                if(!this.ciK.cjG) {
                    this.RP();
                }
                if(this.ciK.ckf != null && this.ciM != null && !this.ciK.ckh) {
                    this.ciK.ckf.onInput(this, this.ciM.getText());
                }
                if(this.ciK.cjM) {
                    this.dismiss();
                }
            }
        }
        if(this.ciK.cjB != null) {
            this.ciK.cjB.onClick(this, dialogAction0);
        }
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.DialogBase
    public final void onShow(DialogInterface dialogInterface0) {
        if(this.ciM != null) {
            DialogUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            if(this.ciM.getText().length() > 0) {
                this.ciM.setSelection(this.ciM.getText().length());
            }
        }
        super.onShow(dialogInterface0);
    }

    public final void setContent(int v) {
        this.Illlllllllllllllllllllllllll(this.getContext().getString(v));
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.DialogBase
    public void setContentView(int v) throws IllegalAccessError {
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.DialogBase
    public void setContentView(View view0) throws IllegalAccessError {
    }

    @Override  // com.dji.industry.pandora.uikit.materialdialogs.DialogBase
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) throws IllegalAccessError {
    }

    public void setIcon(int v) {
    }

    public void setIcon(Drawable drawable0) {
    }

    public void setIconAttribute(int v) {
        this.setIcon(DialogUtils.Kkkkkkkkkkkkkkkkkkkkkkkkk(this.getContext(), v));
    }

    public final void setProgress(int v) {

        class com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.2 implements Runnable {
            final MaterialDialog ciY;
            final NumberFormat cjb;
            final String cjc;

            com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.2(MaterialDialog materialDialog0, NumberFormat numberFormat0, String s) {
            }

            @Override
            public void run() {
            }
        }

    }

    public final void setProgressNumberFormat(String s) {
        this.ciK.cks = s;
        this.setProgress(this.RW());
    }

    public final void setProgressPercentFormat(NumberFormat numberFormat0) {
    }

    public void setSelectedIndex(int v) {
    }

    @Override  // android.app.Dialog
    public final void setTitle(int v) {
    }

    @Override  // android.app.Dialog
    public final void setTitle(CharSequence charSequence0) {
    }

    @Override  // android.app.Dialog
    public void show() {
    }
}

