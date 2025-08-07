package dji.ui.adapter;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import dji.ui.model.ExpandableChildListItem;
import dji.ui.model.ExpandableGroupListItem;
import java.util.List;

public class ExpandableListAdapter extends BaseExpandableListAdapter {
    static final class ChildHolder {
        public View mrx;
        public final TextView[] mry;

        private ChildHolder() {
        }

        ChildHolder(dji.ui.adapter.ExpandableListAdapter.1 expandableListAdapter$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, int v) {
        }
    }

    static final class GroupHolder {
        public ImageView mrA;
        public TextView mrB;
        public TextView mrC;
        public View mrD;
        public View mrz;

        private GroupHolder() {
        }

        GroupHolder(dji.ui.adapter.ExpandableListAdapter.1 expandableListAdapter$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0) {
        }
    }

    public interface OnSbChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem arg1, ExpandableChildListItem arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem arg1, ExpandableChildListItem arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem arg1, ExpandableChildListItem arg2, boolean arg3);
    }

    final class SbChildHolder {
        private TextView mrE;
        private long mrF;
        final ExpandableListAdapter mrw;
        private SeekBar seekBar;

        private SbChildHolder() {
            this.seekBar = null;
            this.mrE = null;
            this.mrF = 0L;
        }

        SbChildHolder(ExpandableListAdapter expandableListAdapter0, dji.ui.adapter.ExpandableListAdapter.1 expandableListAdapter$10) {
        }

        static SeekBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SbChildHolder expandableListAdapter$SbChildHolder0) {
        }

        static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SbChildHolder expandableListAdapter$SbChildHolder0) {
            return expandableListAdapter$SbChildHolder0.mrE;
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SbChildHolder expandableListAdapter$SbChildHolder0) {
        }

        static SeekBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SbChildHolder expandableListAdapter$SbChildHolder0, SeekBar seekBar0) {
        }

        static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SbChildHolder expandableListAdapter$SbChildHolder0, TextView textView0) {
            expandableListAdapter$SbChildHolder0.mrE = textView0;
            return textView0;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, int v, int v1) {
        }
    }

    private static final int[] mrp;
    private static final int mrq;
    private List mrr;
    private ExpandableGroupListItem mrs;
    private View.OnClickListener mrt;
    private OnSbChangedListener mru;
    private SeekBar.OnSeekBarChangeListener mrv;

    static {
    }

    public ExpandableListAdapter(Context context0) {

        class dji.ui.adapter.ExpandableListAdapter.1 implements SeekBar.OnSeekBarChangeListener {
            final ExpandableListAdapter mrw;

            dji.ui.adapter.ExpandableListAdapter.1(ExpandableListAdapter expandableListAdapter0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
            }
        }

    }

    public ExpandableGroupListItem TX(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View.OnClickListener view$OnClickListener0) {
    }

    static OnSbChangedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableListAdapter expandableListAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSbChangedListener expandableListAdapter$OnSbChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0) {
    }

    static int bYo() {
    }

    public List dXN() {
    }

    @Override  // android.widget.ExpandableListAdapter
    public Object getChild(int v, int v1) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public long getChildId(int v, int v1) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public View getChildView(int v, int v1, boolean z, View view0, ViewGroup viewGroup0) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public int getChildrenCount(int v) {
        if(this.mrr != null && !this.mrr.isEmpty() && v >= 0 && v < this.mrr.size()) {
            ExpandableGroupListItem expandableGroupListItem0 = (ExpandableGroupListItem)this.mrr.get(v);
            int v1 = expandableGroupListItem0.mLg.size();
            return v1 == 0 || expandableGroupListItem0.mLf != 1 ? v1 : (v1 - 1) / ExpandableListAdapter.mrq + 1;
        }
        return 0;
    }

    @Override  // android.widget.ExpandableListAdapter
    public Object getGroup(int v) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public int getGroupCount() {
    }

    @Override  // android.widget.ExpandableListAdapter
    public long getGroupId(int v) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public View getGroupView(int v, boolean z, View view0, ViewGroup viewGroup0) {
    }

    public void gp(List list0) {
    }

    @Override  // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
    }

    @Override  // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int v, int v1) {
    }
}

