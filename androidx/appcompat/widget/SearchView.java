package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.View.OnKeyListener;
import android.view.View.OnLayoutChangeListener;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView.OnEditorActionListener;
import android.widget.TextView;
import androidx.appcompat.R.id;
import androidx.appcompat.R.layout;
import androidx.appcompat.R.string;
import androidx.appcompat.R.styleable;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.view.ViewCompat;
import androidx.cursoradapter.widget.CursorAdapter;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {
    static class AutoCompleteTextViewReflector {
        private Method rA;
        private Method rB;
        private Method rC;
        private Method rz;

        AutoCompleteTextViewReflector() {
            try {
                this.rz = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged");
                this.rz.setAccessible(true);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            try {
                this.rA = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged");
                this.rA.setAccessible(true);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            try {
                this.rB = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.rB.setAccessible(true);
            }
            catch(NoSuchMethodException unused_ex) {
            }
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoCompleteTextView autoCompleteTextView0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoCompleteTextView autoCompleteTextView0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoCompleteTextView autoCompleteTextView0, boolean z) {
        }
    }

    public interface OnCloseListener {
        boolean onClose();
    }

    public interface OnQueryTextListener {
        boolean onQueryTextChange(String arg1);

        boolean onQueryTextSubmit(String arg1);
    }

    public interface OnSuggestionListener {
        boolean onSuggestionClick(int arg1);

        boolean onSuggestionSelect(int arg1);
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        boolean rD;

        static {
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        SavedState(Parcelable parcelable0) {
            super(parcelable0);
        }

        @Override
        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.rD + "}";
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class androidx.appcompat.widget.SearchView.SavedState.1 implements Parcelable.ClassLoaderCreator {
            public SavedState[] Illllllllllllll(int v) {
            }

            public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
            }

            public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$ClassLoaderCreator
            public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parcel0, classLoader0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        private int rE;
        private SearchView rF;
        private boolean rG;
        final Runnable rH;

        public SearchAutoComplete(Context context0) {
        }

        public SearchAutoComplete(Context context0, AttributeSet attributeSet0) {
        }

        public SearchAutoComplete(Context context0, AttributeSet attributeSet0, int v) {
        }

        void ap() {
        }

        @Override  // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
        }

        private int getSearchViewTextMinWidthDp() {
        }

        boolean isEmpty() {
            return TextUtils.getTrimmedLength(this.getText()) == 0;
        }

        @Override  // androidx.appcompat.widget.AppCompatAutoCompleteTextView
        public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
        }

        @Override  // android.view.View
        protected void onFinishInflate() {
        }

        @Override  // android.widget.AutoCompleteTextView
        protected void onFocusChanged(boolean z, int v, Rect rect0) {
        }

        @Override  // android.widget.AutoCompleteTextView
        public boolean onKeyPreIme(int v, KeyEvent keyEvent0) {
        }

        @Override  // android.widget.AutoCompleteTextView
        public void onWindowFocusChanged(boolean z) {
        }

        @Override  // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override  // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence0) {
        }

        void setImeVisibility(boolean z) {
        }

        void setSearchView(SearchView searchView0) {
        }

        @Override  // android.widget.AutoCompleteTextView
        public void setThreshold(int v) {
            super.setThreshold(v);
            this.rE = v;
        }

        class androidx.appcompat.widget.SearchView.SearchAutoComplete.1 implements Runnable {
            final SearchAutoComplete rI;

            androidx.appcompat.widget.SearchView.SearchAutoComplete.1(SearchAutoComplete searchView$SearchAutoComplete0) {
            }

            @Override
            public void run() {
                this.rI.ap();
            }
        }

    }

    static class UpdatableTouchDelegate extends TouchDelegate {
        private final View rJ;
        private final Rect rK;
        private final Rect rL;
        private final Rect rM;
        private final int rN;
        private boolean rO;

        public UpdatableTouchDelegate(Rect rect0, Rect rect1, View view0) {
            super(rect0, view0);
            this.rN = ViewConfiguration.get(view0.getContext()).getScaledTouchSlop();
            this.rK = new Rect();
            this.rM = new Rect();
            this.rL = new Rect();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rect0, rect1);
            this.rJ = view0;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Rect rect1) {
        }

        @Override  // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent0) {
        }
    }

    static final boolean DBG;
    static final String LOG_TAG;
    private final AdapterView.OnItemSelectedListener Oooooo;
    private final View qA;
    final ImageView qB;
    final ImageView qC;
    final ImageView qD;
    final ImageView qE;
    private final View qF;
    private UpdatableTouchDelegate qG;
    private Rect qH;
    private Rect qI;
    private int[] qJ;
    private int[] qK;
    private final ImageView qL;
    private final Drawable qM;
    private final int qN;
    private final int qO;
    private final Intent qP;
    private final Intent qQ;
    private final CharSequence qR;
    private OnQueryTextListener qS;
    private OnCloseListener qT;
    View.OnFocusChangeListener qU;
    private OnSuggestionListener qV;
    private View.OnClickListener qW;
    private boolean qX;
    private boolean qY;
    CursorAdapter qZ;
    private static final String qw;
    final SearchAutoComplete qx;
    private final View qy;
    private final View qz;
    private boolean ra;
    private CharSequence rb;
    private boolean rd;
    private boolean re;
    private int rf;
    private boolean rg;
    private CharSequence rh;
    private CharSequence ri;
    private boolean rj;
    private int rl;
    SearchableInfo rm;
    private Bundle rn;
    static final AutoCompleteTextViewReflector ro;
    private final Runnable rq;
    private Runnable rr;
    private final WeakHashMap rs;
    private final View.OnClickListener rt;
    View.OnKeyListener ru;
    private final TextView.OnEditorActionListener rv;
    private final AdapterView.OnItemClickListener rw;
    private TextWatcher rx;

    static {
        SearchView.ro = new AutoCompleteTextViewReflector();
    }

    public SearchView(Context context0) {
    }

    public SearchView(Context context0, AttributeSet attributeSet0) {
    }

    public SearchView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.qH = new Rect();
        this.qI = new Rect();
        this.qJ = new int[2];
        this.qK = new int[2];
        this.rq = new Runnable() {
            final SearchView ry;

            @Override
            public void run() {
            }
        };
        this.rr = new Runnable() {
            final SearchView ry;

            @Override
            public void run() {
            }
        };
        this.rs = new WeakHashMap();
        this.rt = new View.OnClickListener() {
            final SearchView ry;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        };
        this.ru = new View.OnKeyListener() {
            final SearchView ry;

            @Override  // android.view.View$OnKeyListener
            public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
                if(this.ry.rm == null) {
                    return false;
                }
                if((this.ry.qx.isPopupShowing()) && this.ry.qx.getListSelection() != -1) {
                    return this.ry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, v, keyEvent0);
                }
                if(!this.ry.qx.isEmpty() && (keyEvent0.hasNoModifiers()) && keyEvent0.getAction() == 1 && v == 66) {
                    view0.cancelLongPress();
                    String s = this.ry.qx.getText().toString();
                    this.ry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, null, s);
                    return true;
                }
                return false;
            }
        };
        this.rv = new TextView.OnEditorActionListener() {
            final SearchView ry;

            @Override  // android.widget.TextView$OnEditorActionListener
            public boolean onEditorAction(TextView textView0, int v, KeyEvent keyEvent0) {
            }
        };
        this.rw = new AdapterView.OnItemClickListener() {
            final SearchView ry;

            @Override  // android.widget.AdapterView$OnItemClickListener
            public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
            }
        };
        this.Oooooo = new AdapterView.OnItemSelectedListener() {
            final SearchView ry;

            @Override  // android.widget.AdapterView$OnItemSelectedListener
            public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
            }

            @Override  // android.widget.AdapterView$OnItemSelectedListener
            public void onNothingSelected(AdapterView adapterView0) {
            }
        };
        this.rx = new TextWatcher() {
            final SearchView ry;

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        };
        TintTypedArray tintTypedArray0 = TintTypedArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, styleable.SearchView, v, 0);
        LayoutInflater.from(context0).inflate(tintTypedArray0.getResourceId(styleable.SearchView_layout, layout.abc_search_view), this, true);
        this.qx = (SearchAutoComplete)this.findViewById(id.search_src_text);
        this.qx.setSearchView(this);
        this.qy = this.findViewById(id.search_edit_frame);
        this.qz = this.findViewById(id.search_plate);
        this.qA = this.findViewById(id.submit_area);
        this.qB = (ImageView)this.findViewById(id.search_button);
        this.qC = (ImageView)this.findViewById(id.search_go_btn);
        this.qD = (ImageView)this.findViewById(id.search_close_btn);
        this.qE = (ImageView)this.findViewById(id.search_voice_btn);
        this.qL = (ImageView)this.findViewById(id.search_mag_icon);
        Drawable drawable0 = tintTypedArray0.getDrawable(styleable.SearchView_queryBackground);
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.qz, drawable0);
        Drawable drawable1 = tintTypedArray0.getDrawable(styleable.SearchView_submitBackground);
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.qA, drawable1);
        Drawable drawable2 = tintTypedArray0.getDrawable(styleable.SearchView_searchIcon);
        this.qB.setImageDrawable(drawable2);
        Drawable drawable3 = tintTypedArray0.getDrawable(styleable.SearchView_goIcon);
        this.qC.setImageDrawable(drawable3);
        Drawable drawable4 = tintTypedArray0.getDrawable(styleable.SearchView_closeIcon);
        this.qD.setImageDrawable(drawable4);
        Drawable drawable5 = tintTypedArray0.getDrawable(styleable.SearchView_voiceIcon);
        this.qE.setImageDrawable(drawable5);
        Drawable drawable6 = tintTypedArray0.getDrawable(styleable.SearchView_searchIcon);
        this.qL.setImageDrawable(drawable6);
        this.qM = tintTypedArray0.getDrawable(styleable.SearchView_searchHintIcon);
        String s = this.getResources().getString(string.abc_searchview_description_search);
        TooltipCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.qB, s);
        this.qN = tintTypedArray0.getResourceId(styleable.SearchView_suggestionRowLayout, layout.abc_search_dropdown_item_icons_2line);
        this.qO = tintTypedArray0.getResourceId(styleable.SearchView_commitIcon, 0);
        this.qB.setOnClickListener(this.rt);
        this.qD.setOnClickListener(this.rt);
        this.qC.setOnClickListener(this.rt);
        this.qE.setOnClickListener(this.rt);
        this.qx.setOnClickListener(this.rt);
        this.qx.addTextChangedListener(this.rx);
        this.qx.setOnEditorActionListener(this.rv);
        this.qx.setOnItemClickListener(this.rw);
        this.qx.setOnItemSelectedListener(this.Oooooo);
        this.qx.setOnKeyListener(this.ru);
        androidx.appcompat.widget.SearchView.3 searchView$30 = new View.OnFocusChangeListener() {
            final SearchView ry;

            @Override  // android.view.View$OnFocusChangeListener
            public void onFocusChange(View view0, boolean z) {
            }
        };
        this.qx.setOnFocusChangeListener(searchView$30);
        this.setIconifiedByDefault(tintTypedArray0.getBoolean(styleable.SearchView_iconifiedByDefault, true));
        int v1 = tintTypedArray0.getDimensionPixelSize(styleable.SearchView_android_maxWidth, -1);
        if(v1 != -1) {
            this.setMaxWidth(v1);
        }
        this.qR = tintTypedArray0.getText(styleable.SearchView_defaultQueryHint);
        this.rb = tintTypedArray0.getText(styleable.SearchView_queryHint);
        int v2 = tintTypedArray0.getInt(styleable.SearchView_android_imeOptions, -1);
        if(v2 != -1) {
            this.setImeOptions(v2);
        }
        int v3 = tintTypedArray0.getInt(styleable.SearchView_android_inputType, -1);
        if(v3 != -1) {
            this.setInputType(v3);
        }
        this.setFocusable(tintTypedArray0.getBoolean(styleable.SearchView_android_focusable, true));
        tintTypedArray0.recycle();
        this.qP = new Intent("android.speech.action.WEB_SEARCH");
        this.qP.addFlags(0x10000000);
        this.qP.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        this.qQ = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.qQ.addFlags(0x10000000);
        this.qF = this.findViewById(this.qx.getDropDownAnchor());
        View view0 = this.qF;
        if(view0 != null) {
            view0.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                final SearchView ry;

                @Override  // android.view.View$OnLayoutChangeListener
                public void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
                    this.ry.an();
                }
            });
        }
        this.Kkkkkkkkkkkkkkkkkkkkkkk(this.qX);
        this.af();
    }

    private void Illlllllllllllll(int v) {
    }

    boolean Illllllllllllllll(int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(boolean z) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(boolean z) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    private CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
    }

    private Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0, SearchableInfo searchableInfo0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String s) {
        Cursor cursor0 = this.qZ.getCursor();
        if(cursor0 != null && (cursor0.moveToPosition(v))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, v1, s));
            return true;
        }
        return false;
    }

    private Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0, SearchableInfo searchableInfo0) {
    }

    private Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v, String s) {
        int v1;
        try {
            String s1 = SuggestionsAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, "suggest_intent_action");
            if(s1 == null) {
                s1 = this.rm.getSuggestIntentAction();
            }
            if(s1 == null) {
                s1 = "android.intent.action.SEARCH";
            }
            String s2 = SuggestionsAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, "suggest_intent_data");
            if(s2 == null) {
                s2 = this.rm.getSuggestIntentData();
            }
            if(s2 != null) {
                String s3 = SuggestionsAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, "suggest_intent_data_id");
                if(s3 != null) {
                    s2 = s2 + "/" + Uri.encode(s3);
                }
            }
            Uri uri0 = s2 == null ? null : Uri.parse(s2);
            String s4 = SuggestionsAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, "suggest_intent_query");
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, uri0, SuggestionsAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cursor0, "suggest_intent_extra_data"), s4, v, s);
        }
        catch(RuntimeException runtimeException0) {
            try {
                v1 = cursor0.getPosition();
            }
            catch(RuntimeException unused_ex) {
                v1 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + v1 + " returned exception.", runtimeException0);
            return null;
        }
    }

    private Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Uri uri0, String s1, String s2, int v, String s3) {
        Intent intent0 = new Intent(s);
        intent0.addFlags(0x10000000);
        if(uri0 != null) {
            intent0.setData(uri0);
        }
        intent0.putExtra("user_query", this.ri);
        if(s2 != null) {
            intent0.putExtra("query", s2);
        }
        if(s1 != null) {
            intent0.putExtra("intent_extra_data_key", s1);
        }
        Bundle bundle0 = this.rn;
        if(bundle0 != null) {
            intent0.putExtra("app_data", bundle0);
        }
        if(v != 0) {
            intent0.putExtra("action_key", v);
            intent0.putExtra("action_msg", s3);
        }
        intent0.setComponent(this.rm.getSearchActivity());
        return intent0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, String s1) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, String s) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, KeyEvent keyEvent0) {
        if(this.rm == null) {
            return false;
        }
        if(this.qZ == null) {
            return false;
        }
        if(keyEvent0.getAction() == 0 && (keyEvent0.hasNoModifiers())) {
            switch(v) {
                case 19: {
                    return this.qx.getListSelection() == 0 ? false : false;
                }
                case 21: 
                case 22: {
                    int v1 = v == 21 ? 0 : this.qx.length();
                    this.qx.setSelection(v1);
                    this.qx.setListSelection(0);
                    this.qx.clearListSelection();
                    SearchView.ro.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.qx, true);
                    return true;
                }
                case 61: 
                case 66: 
                case 84: {
                    break;
                }
                default: {
                    return false;
                }
            }
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.qx.getListSelection(), 0, null);
        }
        return false;
    }

    private boolean Z() {
    }

    private boolean aa() {
    }

    private void ab() {
    }

    private void ac() {
    }

    private void ad() {
        this.post(this.rq);
    }

    void ae() {
        int[] arr_v = this.qx.hasFocus() ? SearchView.FOCUSED_STATE_SET : SearchView.EMPTY_STATE_SET;
        Drawable drawable0 = this.qz.getBackground();
        if(drawable0 != null) {
            drawable0.setState(arr_v);
        }
        Drawable drawable1 = this.qA.getBackground();
        if(drawable1 != null) {
            drawable1.setState(arr_v);
        }
        this.invalidate();
    }

    private void af() {
        CharSequence charSequence0 = this.getQueryHint();
        SearchAutoComplete searchView$SearchAutoComplete0 = this.qx;
        if(charSequence0 == null) {
            charSequence0 = "";
        }
        searchView$SearchAutoComplete0.setHint(this.Wwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0));
    }

    private void ag() {
    }

    void ah() {
    }

    private void ai() {
        this.qx.dismissDropDown();
    }

    void aj() {
    }

    void ak() {
        this.Kkkkkkkkkkkkkkkkkkkkkkk(false);
        this.qx.requestFocus();
        this.qx.setImeVisibility(true);
        View.OnClickListener view$OnClickListener0 = this.qW;
        if(view$OnClickListener0 != null) {
            view$OnClickListener0.onClick(this);
        }
    }

    void al() {
    }

    void am() {
    }

    void an() {
    }

    void ao() {
    }

    @Override  // android.view.ViewGroup
    public void clearFocus() {
    }

    public int getImeOptions() {
    }

    public int getInputType() {
    }

    public int getMaxWidth() {
    }

    private int getPreferredHeight() {
    }

    private int getPreferredWidth() {
    }

    public CharSequence getQuery() {
        return this.qx.getText();
    }

    public CharSequence getQueryHint() {
    }

    int getSuggestionCommitIconResId() {
    }

    int getSuggestionRowLayout() {
        return this.qN;
    }

    public CursorAdapter getSuggestionsAdapter() {
    }

    public boolean isIconfiedByDefault() {
        return this.qX;
    }

    public boolean isIconified() {
    }

    public boolean isQueryRefinementEnabled() {
        return this.rd;
    }

    public boolean isSubmitButtonEnabled() {
    }

    @Override  // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        this.setQuery("", false);
        this.clearFocus();
        this.Kkkkkkkkkkkkkkkkkkkkkkk(true);
        this.qx.setImeOptions(this.rl);
        this.rj = false;
    }

    @Override  // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewExpanded() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    @Override  // android.view.ViewGroup
    public boolean requestFocus(int v, Rect rect0) {
    }

    public void setAppSearchData(Bundle bundle0) {
    }

    public void setIconified(boolean z) {
        if(z) {
            this.aj();
            return;
        }
        this.ak();
    }

    public void setIconifiedByDefault(boolean z) {
    }

    public void setImeOptions(int v) {
    }

    public void setInputType(int v) {
    }

    public void setMaxWidth(int v) {
    }

    public void setOnCloseListener(OnCloseListener searchView$OnCloseListener0) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener view$OnFocusChangeListener0) {
        this.qU = view$OnFocusChangeListener0;
    }

    public void setOnQueryTextListener(OnQueryTextListener searchView$OnQueryTextListener0) {
    }

    public void setOnSearchClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setOnSuggestionListener(OnSuggestionListener searchView$OnSuggestionListener0) {
        this.qV = searchView$OnSuggestionListener0;
    }

    private void setQuery(CharSequence charSequence0) {
        this.qx.setText(charSequence0);
        int v = TextUtils.isEmpty(charSequence0) ? 0 : charSequence0.length();
        this.qx.setSelection(v);
    }

    public void setQuery(CharSequence charSequence0, boolean z) {
        this.qx.setText(charSequence0);
        if(charSequence0 != null) {
            int v = this.qx.length();
            this.qx.setSelection(v);
            this.ri = charSequence0;
        }
        if((z) && !TextUtils.isEmpty(charSequence0)) {
            this.ah();
        }
    }

    public void setQueryHint(CharSequence charSequence0) {
    }

    public void setQueryRefinementEnabled(boolean z) {
    }

    public void setSearchableInfo(SearchableInfo searchableInfo0) {
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.ra = z;
        this.Kkkkkkkkkkkkkkkkkkkkkkk(this.isIconified());
    }

    public void setSuggestionsAdapter(CursorAdapter cursorAdapter0) {
    }
}

