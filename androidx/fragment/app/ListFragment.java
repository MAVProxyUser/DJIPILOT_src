package androidx.fragment.app;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

public class ListFragment extends Fragment {
    ListAdapter O00000;
    static final int apJ;
    static final int apK;
    static final int apL;
    private final Runnable apM;
    private final AdapterView.OnItemClickListener apN;
    ListView apO;
    View apP;
    TextView apQ;
    View apR;
    View apS;
    CharSequence apT;
    boolean apU;
    private final Handler mHandler;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    public ListAdapter getListAdapter() {
        return this.O00000;
    }

    public ListView getListView() {
    }

    public long getSelectedItemId() {
    }

    public int getSelectedItemPosition() {
    }

    private void kw() {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    public void onListItemClick(ListView listView0, View view0, int v, long v1) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.kw();
    }

    public void setEmptyText(CharSequence charSequence0) {
        this.kw();
        TextView textView0 = this.apQ;
        if(textView0 != null) {
            textView0.setText(charSequence0);
            if(this.apT == null) {
                this.apO.setEmptyView(this.apQ);
            }
            this.apT = charSequence0;
            return;
        }
        throw new IllegalStateException("Can\'t be used with a custom content view");
    }

    public void setListAdapter(ListAdapter listAdapter0) {
    }

    public void setListShown(boolean z) {
    }

    public void setListShownNoAnimation(boolean z) {
    }

    public void setSelection(int v) {
    }

    class androidx.fragment.app.ListFragment.1 implements Runnable {
        final ListFragment apV;

        androidx.fragment.app.ListFragment.1(ListFragment listFragment0) {
        }

        @Override
        public void run() {
        }
    }


    class androidx.fragment.app.ListFragment.2 implements AdapterView.OnItemClickListener {
        final ListFragment apV;

        androidx.fragment.app.ListFragment.2(ListFragment listFragment0) {
        }

        @Override  // android.widget.AdapterView$OnItemClickListener
        public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        }
    }

}

