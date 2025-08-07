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
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

class AlertController {
    public static class AlertParams {
        public interface OnPrepareListViewListener {
            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListView arg1);
        }

        public boolean Illl;
        public int Illll;
        public int Illlll;
        public int Illllll;
        public int Illlllll;
        public int Illllllll;
        public CharSequence Illllllllll;
        public int O0000;
        public ListAdapter O00000;
        public View O000000;
        public Drawable O0000000;
        public int O00000000;
        public boolean Oooo;
        public OnPrepareListViewListener Ooooo;
        public AdapterView.OnItemSelectedListener Oooooo;
        public boolean Ooooooo;
        public String Oooooooo;
        public String Ooooooooo;
        public Cursor Oooooooooo;
        public DialogInterface.OnMultiChoiceClickListener Ooooooooooo;
        public CharSequence QQO;
        public DialogInterface.OnClickListener QQOO;
        public Drawable QQOOO;
        public CharSequence QQOOOO;
        public DialogInterface.OnClickListener QQOOOOO;
        public Drawable QQOOOOOO;
        public CharSequence QQOOOOOOO;
        public int QQOOOOOOOO;
        public final LayoutInflater QQOOOOOOOOO;
        public boolean Ss;
        public boolean Sss;
        public boolean[] Ssss;
        public DialogInterface.OnClickListener Sssss;
        public CharSequence[] Ssssss;
        public DialogInterface.OnKeyListener Sssssss;
        public DialogInterface.OnDismissListener Ssssssss;
        public DialogInterface.OnCancelListener Sssssssss;
        public DialogInterface.OnClickListener Ssssssssss;
        public Drawable Sssssssssss;
        public boolean mCancelable;
        public final Context mContext;
        public CharSequence mTitle;
        public View mView;

        public AlertParams(Context context0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertController alertController0) {

            class androidx.appcompat.app.AlertController.AlertParams.1 extends ArrayAdapter {
                final AlertParams Llllllllllll;
                final RecycleListView Ooo;

                androidx.appcompat.app.AlertController.AlertParams.1(AlertParams alertController$AlertParams0, Context context0, int v, int v1, CharSequence[] arr_charSequence, RecycleListView alertController$RecycleListView0) {
                }

                @Override  // android.widget.ArrayAdapter
                public View getView(int v, View view0, ViewGroup viewGroup0) {
                }
            }


            class androidx.appcompat.app.AlertController.AlertParams.2 extends CursorAdapter {
                final AlertController Lllllllll;
                private final int Llllllllll;
                private final int Lllllllllll;
                final AlertParams Llllllllllll;
                final RecycleListView Ooo;

                androidx.appcompat.app.AlertController.AlertParams.2(AlertParams alertController$AlertParams0, Context context0, Cursor cursor0, boolean z, RecycleListView alertController$RecycleListView0, AlertController alertController0) {
                }

                @Override  // android.widget.CursorAdapter
                public void bindView(View view0, Context context0, Cursor cursor0) {
                }

                @Override  // android.widget.CursorAdapter
                public View newView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
                }
            }


            class androidx.appcompat.app.AlertController.AlertParams.3 implements AdapterView.OnItemClickListener {
                final AlertController Lllllllll;
                final AlertParams Llllllllllll;

                androidx.appcompat.app.AlertController.AlertParams.3(AlertParams alertController$AlertParams0, AlertController alertController0) {
                }

                @Override  // android.widget.AdapterView$OnItemClickListener
                public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
                    this.Llllllllllll.Sssss.onClick(this.Lllllllll.Illlllllllllll, v);
                    if(!this.Llllllllllll.Ss) {
                        this.Lllllllll.Illlllllllllll.dismiss();
                    }
                }
            }


            class androidx.appcompat.app.AlertController.AlertParams.4 implements AdapterView.OnItemClickListener {
                final AlertController Lllllllll;
                final AlertParams Llllllllllll;
                final RecycleListView Ooo;

                androidx.appcompat.app.AlertController.AlertParams.4(AlertParams alertController$AlertParams0, RecycleListView alertController$RecycleListView0, AlertController alertController0) {
                }

                @Override  // android.widget.AdapterView$OnItemClickListener
                public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
                }
            }

        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertController alertController0) {
            View view0 = this.O000000;
            if(view0 == null) {
                CharSequence charSequence0 = this.mTitle;
                if(charSequence0 != null) {
                    alertController0.setTitle(charSequence0);
                }
                Drawable drawable0 = this.O0000000;
                if(drawable0 != null) {
                    alertController0.setIcon(drawable0);
                }
                int v = this.O00000000;
                if(v != 0) {
                    alertController0.setIcon(v);
                }
                int v1 = this.QQOOOOOOOO;
                if(v1 != 0) {
                    alertController0.setIcon(alertController0.Wwwwwwwwwww(v1));
                }
            }
            else {
                alertController0.setCustomTitle(view0);
            }
            CharSequence charSequence1 = this.Illllllllll;
            if(charSequence1 != null) {
                alertController0.setMessage(charSequence1);
            }
            if(this.QQOOOOOOO != null || this.QQOOOOOO != null) {
                alertController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-1, this.QQOOOOOOO, this.QQOOOOO, null, this.QQOOOOOO);
            }
            if(this.QQOOOO != null || this.QQOOO != null) {
                alertController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-2, this.QQOOOO, this.QQOO, null, this.QQOOO);
            }
            if(this.QQO != null || this.Sssssssssss != null) {
                alertController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-3, this.QQO, this.Ssssssssss, null, this.Sssssssssss);
            }
            if(this.Ssssss != null || this.Oooooooooo != null || this.O00000 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(alertController0);
            }
            View view1 = this.mView;
            if(view1 != null) {
                if(this.Illl) {
                    alertController0.setView(view1, this.Illlllll, this.Illllll, this.Illlll, this.Illll);
                    return;
                }
                alertController0.setView(view1);
                return;
            }
            int v2 = this.Illllllll;
            if(v2 != 0) {
                alertController0.Wwwwwwwwwwwww(v2);
            }
        }
    }

    static final class ButtonHandler extends Handler {
        private WeakReference Lllllll;
        private static final int Llllllll;

        public ButtonHandler(DialogInterface dialogInterface0) {
            this.Lllllll = new WeakReference(dialogInterface0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    static class CheckedItemAdapter extends ArrayAdapter {
        public CheckedItemAdapter(Context context0, int v, int v1, CharSequence[] arr_charSequence) {
        }

        @Override  // android.widget.ArrayAdapter
        public long getItemId(int v) {
            return (long)v;
        }

        @Override  // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
        }
    }

    public static class RecycleListView extends ListView {
        private final int Lllll;
        private final int Llllll;

        public RecycleListView(Context context0) {
            this(context0, null);
        }

        public RecycleListView(Context context0, AttributeSet attributeSet0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
        }
    }

    Message IIl;
    private CharSequence IIll;
    Button IIlll;
    private Drawable IIllll;
    Message IIlllll;
    private CharSequence IIllllll;
    Button IIlllllll;
    private Drawable IIllllllll;
    Message IIlllllllll;
    private CharSequence Il;
    Button Ill;
    private boolean Illl;
    private int Illll;
    private int Illlll;
    private int Illllll;
    private int Illlllll;
    private int Illllllll;
    ListView Illlllllll;
    private CharSequence Illllllllll;
    private final int Illlllllllll;
    private final Window Illllllllllll;
    final AppCompatDialog Illlllllllllll;
    int O0;
    private int O00;
    private int O000;
    int O0000;
    ListAdapter O00000;
    private View O000000;
    private Drawable O0000000;
    private int O00000000;
    NestedScrollView O000000000;
    private Drawable O0000000000;
    private final View.OnClickListener OO0000;
    private int OO00000;
    private boolean OO000000;
    int OO0000000;
    int OO00000000;
    int OO000000000;
    private final Context mContext;
    Handler mHandler;
    private ImageView mIconView;
    private TextView mMessageView;
    private CharSequence mTitle;
    private TextView mTitleView;
    private View mView;

    public AlertController(Context context0, AppCompatDialog appCompatDialog0, Window window0) {
    }

    private void Www() {
    }

    private int Wwww() {
    }

    public void Wwwww() {
    }

    public int Wwwwwwwwwww(int v) {
        TypedValue typedValue0 = new TypedValue();
        this.mContext.getTheme().resolveAttribute(v, typedValue0, true);
        return typedValue0.resourceId;
    }

    public void Wwwwwwwwwwww(int v) {
    }

    public void Wwwwwwwwwwwww(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    private ViewGroup Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, View view2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0, int v, int v1) {

        class androidx.appcompat.app.AlertController.3 implements Runnable {
            final View OO0;
            final View OO00;
            final AlertController OO000;

            androidx.appcompat.app.AlertController.3(AlertController alertController0, View view0, View view1) {
            }

            @Override
            public void run() {
            }
        }


        class androidx.appcompat.app.AlertController.4 implements AbsListView.OnScrollListener {
            final View OO0;
            final View OO00;
            final AlertController OO000;

            androidx.appcompat.app.AlertController.4(AlertController alertController0, View view0, View view1) {
            }

            @Override  // android.widget.AbsListView$OnScrollListener
            public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
            }

            @Override  // android.widget.AbsListView$OnScrollListener
            public void onScrollStateChanged(AbsListView absListView0, int v) {
            }
        }


        class androidx.appcompat.app.AlertController.5 implements Runnable {
            final View OO0;
            final View OO00;
            final AlertController OO000;

            androidx.appcompat.app.AlertController.5(View view0, View view1) {
                AlertController.this = alertController0;
                this.OO00 = view0;
                this.OO0 = view1;
                super();
            }

            @Override
            public void run() {
            }
        }


        class androidx.appcompat.app.AlertController.2 implements OnScrollChangeListener {
            final View OO0;
            final View OO00;
            final AlertController OO000;

            androidx.appcompat.app.AlertController.2(View view0, View view1) {
                AlertController.this = alertController0;
                this.OO00 = view0;
                this.OO0 = view1;
                super();
            }

            @Override  // androidx.core.widget.NestedScrollView$OnScrollChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NestedScrollView nestedScrollView0, int v, int v1, int v2, int v3) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Button button0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0, Message message0, Drawable drawable0) {
        if(message0 == null && dialogInterface$OnClickListener0 != null) {
            message0 = this.mHandler.obtainMessage(v, dialogInterface$OnClickListener0);
        }
        switch(v) {
            case -3: {
                this.IIll = charSequence0;
                this.IIl = message0;
                this.O0000000000 = drawable0;
                return;
            }
            case -2: {
                this.IIllllll = charSequence0;
                this.IIlllll = message0;
                this.IIllll = drawable0;
                return;
            }
            case -1: {
                this.Il = charSequence0;
                this.IIlllllllll = message0;
                this.IIllllllll = drawable0;
                return;
            }
            default: {
                throw new IllegalArgumentException("Button does not exist");
            }
        }
    }

    public Button getButton(int v) {
    }

    public ListView getListView() {
    }

    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        return this.O000000000 != null && (this.O000000000.executeKeyEvent(keyEvent0));
    }

    public boolean onKeyUp(int v, KeyEvent keyEvent0) {
    }

    public void setCustomTitle(View view0) {
    }

    public void setIcon(int v) {
    }

    public void setIcon(Drawable drawable0) {
    }

    public void setMessage(CharSequence charSequence0) {
    }

    public void setTitle(CharSequence charSequence0) {
    }

    public void setView(View view0) {
        this.mView = view0;
        this.Illllllll = 0;
        this.Illl = false;
    }

    public void setView(View view0, int v, int v1, int v2, int v3) {
    }

    class androidx.appcompat.app.AlertController.1 implements View.OnClickListener {
        final AlertController OO000;

        androidx.appcompat.app.AlertController.1(AlertController alertController0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }

}

