package com.dji.industry.pilot.flightbase.setting.rc;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.ItemEnableCheck;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell.OnTabListItemClickListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell;
import com.dji.industry.pilot.flightbase.setting.rc.buttons.RcKeyMapAdapter;
import com.google.android.material.tabs.TabLayout.Tab;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class RcCustomItemAdapter extends BaseAdapter {
    public class KeyValueManager {
        private int[][] ejI;
        final RcCustomItemAdapter ejJ;

        public KeyValueManager(RcCustomItemAdapter rcCustomItemAdapter0) {
        }

        public void Kkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
            this.ejI[v][v1] = v2;
        }

        public boolean Mmmm(int v, int v1) {
        }

        public CustomizableButton[] aJM() {
            for(int v = 0; v < this.ejI.length; ++v) {
                for(int v1 = 0; true; ++v1) {
                    int[][] arr2_v = this.ejI;
                    if(v1 >= arr2_v[v].length) {
                        break;
                    }
                    if(arr2_v[v][v1] == 0) {
                        return new CustomizableButton[]{((CustomizableButton)RcCustomItemAdapter.aJO().get(v)), ((CustomizableButton)RcCustomItemAdapter.aJP().get(v1))};
                    }
                }
            }
            return null;
        }

        public void reset() {
        }
    }

    public interface OnListViewItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, View arg2, int arg3, RcCustomRcKey arg4);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, int arg2, RcCustomRcKey arg3);
    }

    public static class RcCustomRcKey {
        private CustomizableButton ejK;
        private CustomizableButton ejL;
        private ButtonAction ejM;

        public RcCustomRcKey(CustomizableButton professionalRC$CustomizableButton0, CustomizableButton professionalRC$CustomizableButton1) {
        }

        public RcCustomRcKey(CustomizableButton professionalRC$CustomizableButton0, CustomizableButton professionalRC$CustomizableButton1, ButtonAction professionalRC$ButtonAction0) {
        }

        static ButtonAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcCustomRcKey rcCustomItemAdapter$RcCustomRcKey0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
            this.ejL = professionalRC$CustomizableButton0;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction professionalRC$ButtonAction0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
        }

        static CustomizableButton Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcCustomRcKey rcCustomItemAdapter$RcCustomRcKey0) {
        }

        public CustomizableButton aJQ() {
        }

        public CustomizableButton aJR() {
        }

        public CustomizableButton aJS() {
        }

        public ButtonAction aJT() {
        }
    }

    final class ViewHolder implements ItemEnableCheck, OnItemSelectedListener {
        final RcCustomItemAdapter ejJ;
        private SpinnerCell ejN;
        private SpinnerCell ejO;
        private TabSpinnerCell ejP;
        private ImageView ejQ;
        private TextView ejR;
        private RcCustomRcKey ejS;
        private int position;

        public ViewHolder(RcCustomItemAdapter rcCustomItemAdapter0, ViewGroup viewGroup0) {

            class com.dji.industry.pilot.flightbase.setting.rc.RcCustomItemAdapter.ViewHolder.1 implements OnTabListItemClickListener {
                final RcCustomItemAdapter ejT;
                final ViewHolder ejU;

                com.dji.industry.pilot.flightbase.setting.rc.RcCustomItemAdapter.ViewHolder.1(ViewHolder rcCustomItemAdapter$ViewHolder0, RcCustomItemAdapter rcCustomItemAdapter0) {
                }

                @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell$OnTabListItemClickListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0, View view1, int v1, long v2) {
                    if(RcCustomItemAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ejU.ejJ) != null) {
                        RcCustomRcKey rcCustomItemAdapter$RcCustomRcKey0 = ViewHolder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ejU);
                        RcCustomItemAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ejU.ejJ).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, view0, v1, rcCustomItemAdapter$RcCustomRcKey0);
                    }
                }

                @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell$OnTabListItemClickListener
                public void onTabSelected(Tab tabLayout$Tab0) {
                }
            }

        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v) {
        }

        static RcCustomRcKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder rcCustomItemAdapter$ViewHolder0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcCustomRcKey rcCustomItemAdapter$RcCustomRcKey0, int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$ItemEnableCheck
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, String s) {
            int v1 = 0;
            int v2 = 0;
            if(spinnerCell0.getId() == 0x7F0A0CC4) {  // id:setting_menu_custom_key_1_spinner
                v2 = RcCustomItemAdapter.aJP().indexOf(this.ejS.ejL);
                return this.ejJ.ejH.Mmmm(v, v2);
            }
            if(spinnerCell0.getId() == 0x7F0A0CC5) {  // id:setting_menu_custom_key_2_spinner
                v1 = RcCustomItemAdapter.aJO().indexOf(RcCustomRcKey.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ejS));
                v2 = v;
            }
            return this.ejJ.ejH.Mmmm(v1, v2);
        }

        private void am(View view0) {
        }

        public static void lambda$ftHJkBibGDMH0-V85PwiLifxY5I(ViewHolder rcCustomItemAdapter$ViewHolder0, View view0) {
        }

        @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
        public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
        }
    }

    public static final int ejB;
    private static final ArrayList ejC;
    private static final ArrayList ejD;
    private OnListViewItemClickListener ejE;
    private LinkedHashMap ejF;
    private RcKeyMapAdapter ejG;
    private KeyValueManager ejH;
    private List list;

    static {
    }

    public RcCustomItemAdapter(List list0) {
    }

    static OnListViewItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcCustomItemAdapter rcCustomItemAdapter0) {
    }

    static RcKeyMapAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcCustomItemAdapter rcCustomItemAdapter0) {
    }

    static LinkedHashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcCustomItemAdapter rcCustomItemAdapter0) {
        return rcCustomItemAdapter0.ejF;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnListViewItemClickListener rcCustomItemAdapter$OnListViewItemClickListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcCustomRcKey rcCustomItemAdapter$RcCustomRcKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcKeyMapAdapter rcKeyMapAdapter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedHashMap linkedHashMap0) {
    }

    public CustomizableButton[] aJM() {
    }

    public void aJN() {
    }

    static ArrayList aJO() {
        return RcCustomItemAdapter.ejC;
    }

    static ArrayList aJP() {
    }

    @Override  // android.widget.Adapter
    public int getCount() {
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        ViewHolder rcCustomItemAdapter$ViewHolder0;
        if(view0 == null) {
            view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(0x7F0D02A4, viewGroup0, false);  // layout:setting_menu_rc_buttons_item_layout
            rcCustomItemAdapter$ViewHolder0 = new ViewHolder(this, ((ViewGroup)view0));
            view0.setTag(rcCustomItemAdapter$ViewHolder0);
        }
        else {
            rcCustomItemAdapter$ViewHolder0 = (ViewHolder)view0.getTag();
        }
        rcCustomItemAdapter$ViewHolder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RcCustomRcKey)this.list.get(v)), v);
        return view0;
    }

    public boolean pf(int v) {
    }
}

