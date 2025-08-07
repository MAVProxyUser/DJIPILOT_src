package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;

public class AlertDialog extends AppCompatDialog implements DialogInterface {
    public static class Builder {
        private final AlertParams Uuuuuuuuuuuu;
        private final int mTheme;

        public Builder(Context context0) {
        }

        public Builder(Context context0, int v) {
            this.Uuuuuuuuuuuu = new AlertParams(new ContextThemeWrapper(context0, AlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, v)));
            this.mTheme = v;
        }

        public AlertDialog Kkkkkkkkkkkkkkkkkkkkkkkkk() {
        }

        public AlertDialog Kkkkkkkkkkkkkkkkkkkkkkkkkk() {
        }

        public Builder Wwwwww(int v) {
        }

        public Builder Wwwwwww(int v) {
        }

        public Builder Wwwwwwww(int v) {
            this.Uuuuuuuuuuuu.O00000000 = v;
            return this;
        }

        public Builder Wwwwwwwww(int v) {
        }

        public Builder Wwwwwwwwww(int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
            this.Uuuuuuuuuuuu.Sssssssssss = drawable0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            this.Uuuuuuuuuuuu.O000000 = view0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
            this.Uuuuuuuuuuuu.Ssssss = this.Uuuuuuuuuuuu.mContext.getResources().getTextArray(v);
            this.Uuuuuuuuuuuu.Sssss = dialogInterface$OnClickListener0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
            this.Uuuuuuuuuuuu.QQOOO = drawable0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
            this.Uuuuuuuuuuuu.QQO = charSequence0;
            this.Uuuuuuuuuuuu.Ssssssssss = dialogInterface$OnClickListener0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
            this.Uuuuuuuuuuuu.O0000000 = drawable0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
            this.Uuuuuuuuuuuu.QQOOOO = charSequence0;
            this.Uuuuuuuuuuuu.QQOO = dialogInterface$OnClickListener0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean[] arr_z, DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnKeyListener dialogInterface$OnKeyListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, int v, String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, DialogInterface.OnClickListener dialogInterface$OnClickListener0, String s) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, String s, String s1, DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListAdapter listAdapter0, int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListAdapter listAdapter0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
            this.Uuuuuuuuuuuu.O00000 = listAdapter0;
            this.Uuuuuuuuuuuu.Sssss = dialogInterface$OnClickListener0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
            this.Uuuuuuuuuuuu.QQOOOOOOO = charSequence0;
            this.Uuuuuuuuuuuu.QQOOOOO = dialogInterface$OnClickListener0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence, int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence, boolean[] arr_z, DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0) {
        }

        public Context getContext() {
        }
    }

    static final int Ll;
    static final int Lll;
    final AlertController Llll;

    protected AlertDialog(Context context0) {
        this(context0, 0);
    }

    protected AlertDialog(Context context0, int v) {
        super(context0, AlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, v));
        this.Llll = new AlertController(this.getContext(), this, this.getWindow());
    }

    protected AlertDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    void Wwwwwwwwwwww(int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CharSequence charSequence0, Drawable drawable0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
    }

    public Button getButton(int v) {
    }

    public ListView getListView() {
        return this.Llll.getListView();
    }

    @Override  // androidx.appcompat.app.AppCompatDialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.app.Dialog
    public boolean onKeyUp(int v, KeyEvent keyEvent0) {
    }

    public void setButton(int v, CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
    }

    public void setButton(int v, CharSequence charSequence0, Message message0) {
    }

    public void setCustomTitle(View view0) {
    }

    public void setIcon(int v) {
    }

    public void setIcon(Drawable drawable0) {
    }

    public void setIconAttribute(int v) {
    }

    public void setMessage(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDialog
    public void setTitle(CharSequence charSequence0) {
        super.setTitle(charSequence0);
        this.Llll.setTitle(charSequence0);
    }

    public void setView(View view0) {
    }

    public void setView(View view0, int v, int v1, int v2, int v3) {
    }
}

