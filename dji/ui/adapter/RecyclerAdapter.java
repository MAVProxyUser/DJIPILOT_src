package dji.ui.adapter;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView.OnEditorActionListener;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import dji.ui.R.drawable;
import dji.ui.base.BaseFrameLayout;
import dji.ui.internal.DULSeekBar;
import dji.ui.internal.DULSegmentedView.OnSegmentSelectedListener;
import dji.ui.internal.DULSegmentedView;
import dji.ui.internal.DULSwitchButton.OnCheckedChangeListener;
import dji.ui.internal.DULSwitchButton;
import dji.ui.list.ListItemViewFactory;
import dji.ui.model.ListItem.ItemType;
import dji.ui.model.ListItem;
import java.util.ArrayList;

public class RecyclerAdapter extends Adapter {
    public interface ChangeListener {
        void Illlllllllllllll(View arg1, int arg2);
    }

    public interface KeyboardActionListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, int arg2, int arg3, KeyEvent arg4);
    }

    public interface OnEditTextFocusListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText arg1, int arg2);
    }

    public interface OnSeekBarChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar arg1, int arg2, int arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar arg1, int arg2, int arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar arg1, int arg2, boolean arg3, int arg4);
    }

    static final class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder implements TextWatcher, View.OnClickListener, TextView.OnEditorActionListener, dji.ui.internal.DULSeekBar.OnSeekBarChangeListener, OnSegmentSelectedListener, OnCheckedChangeListener {
        private CheckBox bMo;
        private EditText editText;
        private ImageView mrN;
        private TextView mrO;
        private DULSwitchButton mrP;
        private ImageView mrQ;
        private TextView mrR;
        private ImageView mrS;
        private RecyclerAdapter mrT;
        private Button mrU;
        private TextView mrV;
        private TextView mrW;
        private TextView mrX;
        private TextView mrY;
        private DULSegmentedView mrZ;
        private DULSeekBar msa;
        private ImageView msb;
        private ImageView msc;
        private TextView msd;
        private TextView mse;
        private TextView msf;
        private TextView msh;
        private TextView msi;
        private TextView msj;
        private TextView msk;
        private TextView msl;
        private TextView msm;
        private TextView msn;
        private TextView mso;
        private ArrayList msp;
        private CompoundButton.OnCheckedChangeListener msq;

        ViewHolder(View view0, RecyclerAdapter recyclerAdapter0) {

            class dji.ui.adapter.RecyclerAdapter.ViewHolder.1 implements CompoundButton.OnCheckedChangeListener {
                final ViewHolder msr;

                dji.ui.adapter.RecyclerAdapter.ViewHolder.1(ViewHolder recyclerAdapter$ViewHolder0) {
                }

                @Override  // android.widget.CompoundButton$OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
                    if(ViewHolder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.msr) == compoundButton0) {
                        CheckBox checkBox0 = ViewHolder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.msr);
                        ViewHolder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.msr, checkBox0);
                    }
                }
            }

        }

        @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
        public void Kkkkkkkk(int v, boolean z) {
        }

        @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
        public void Ua(int v) {
        }

        @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
        public void Ub(int v) {
            if(this.mrT.mrL != null) {
                this.mrT.mrL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.msa, v, this.getAdapterPosition());
            }
        }

        @Override  // dji.ui.internal.DULSegmentedView$OnSegmentSelectedListener
        public void Uc(int v) {
            this.onViewClicked(this.mrZ);
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListItem listItem0) {

            class dji.ui.adapter.RecyclerAdapter.ViewHolder.2 implements View.OnFocusChangeListener {
                final ViewHolder msr;

                dji.ui.adapter.RecyclerAdapter.ViewHolder.2(ViewHolder recyclerAdapter$ViewHolder0) {
                }

                @Override  // android.view.View$OnFocusChangeListener
                public void onFocusChange(View view0, boolean z) {
                    if(RecyclerAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.msr)) != null) {
                        EditText editText0 = this.msr.editText;
                        RecyclerAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.msr)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(editText0, this.msr.getAdapterPosition());
                    }
                }
            }

        }

        static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerAdapter$ViewHolder0) {
        }

        static CheckBox Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerAdapter$ViewHolder0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerAdapter$ViewHolder0, View view0) {
        }

        @Override  // android.text.TextWatcher
        public void afterTextChanged(Editable editable0) {
        }

        @Override  // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        }

        private void dXR() {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }

        @Override  // android.widget.TextView$OnEditorActionListener
        public boolean onEditorAction(TextView textView0, int v, KeyEvent keyEvent0) {
            return RecyclerAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mrT) == null ? false : RecyclerAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mrT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(textView0, this.getAdapterPosition(), v, keyEvent0);
        }

        @Override  // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            this.onViewClicked(this.editText);
        }

        private void onViewClicked(View view0) {
        }

        @Override  // dji.ui.internal.DULSwitchButton$OnCheckedChangeListener
        public void wh(boolean z) {
        }
    }

    private static final String TAG;
    private static final int ly;
    private ChangeListener mrG;
    private ArrayList mrH;
    private int mrI;
    private boolean mrJ;
    private KeyboardActionListener mrK;
    private OnSeekBarChangeListener mrL;
    private OnEditTextFocusListener mrM;

    public RecyclerAdapter(ChangeListener recyclerAdapter$ChangeListener0) {
    }

    public int TY(int v) {
    }

    public ListItem TZ(int v) {
        return v < 0 || v > this.mrH.size() - 1 ? new ListItem() : ((ListItem)this.mrH.get(v));
    }

    public ViewHolder Wwwwwwwwww(ViewGroup viewGroup0, int v) {
        BaseFrameLayout baseFrameLayout0 = ListItemViewFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0.getContext(), ItemType.fromInteger(v));
        baseFrameLayout0.setBackgroundResource(drawable.selector_list_item);
        ViewHolder recyclerAdapter$ViewHolder0 = new ViewHolder(baseFrameLayout0, this);
        baseFrameLayout0.setTag(recyclerAdapter$ViewHolder0);
        return recyclerAdapter$ViewHolder0;
    }

    static ChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerAdapter recyclerAdapter0) {
    }

    static KeyboardActionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerAdapter recyclerAdapter0) {
    }

    static OnEditTextFocusListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerAdapter recyclerAdapter0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListItem listItem0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerAdapter recyclerAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyboardActionListener recyclerAdapter$KeyboardActionListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnEditTextFocusListener recyclerAdapter$OnEditTextFocusListener0) {
        this.mrM = recyclerAdapter$OnEditTextFocusListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekBarChangeListener recyclerAdapter$OnSeekBarChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder recyclerAdapter$ViewHolder0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListItem listItem0) {
    }

    public void clear() {
    }

    public KeyboardActionListener dXO() {
    }

    public OnSeekBarChangeListener dXP() {
    }

    public OnEditTextFocusListener dXQ() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemCount() {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public int getItemViewType(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder recyclerView$ViewHolder0, int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
    }

    public void onItemClick(int v) {
    }

    public void wg(boolean z) {
    }
}

