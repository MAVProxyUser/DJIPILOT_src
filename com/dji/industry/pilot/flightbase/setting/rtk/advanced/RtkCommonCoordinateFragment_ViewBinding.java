package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import dji.ui.internal.RecyclerListView;

public class RtkCommonCoordinateFragment_ViewBinding implements Unbinder {
    private RtkCommonCoordinateFragment ese;
    private View esf;
    private View esg;

    public RtkCommonCoordinateFragment_ViewBinding(RtkCommonCoordinateFragment rtkCommonCoordinateFragment0, View view0) {
        this.ese = rtkCommonCoordinateFragment0;
        rtkCommonCoordinateFragment0.mCommCoorTitle = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A029D, "field \'mCommCoorTitle\'", TextView.class);  // id:common_coordinate_title
        View view1 = Utils.findRequiredView(view0, 0x7F0A028E, "field \'mCommCoorAddBtn\' and method \'onClickEvent\'");  // id:common_coordinate_add_btn
        rtkCommonCoordinateFragment0.mCommCoorAddBtn = (Button)Utils.castView(view1, 0x7F0A028E, "field \'mCommCoorAddBtn\'", Button.class);  // id:common_coordinate_add_btn
        this.esf = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(rtkCommonCoordinateFragment0) {
            final RtkCommonCoordinateFragment esh;
            final RtkCommonCoordinateFragment_ViewBinding esi;

            {
                RtkCommonCoordinateFragment_ViewBinding.this = rtkCommonCoordinateFragment_ViewBinding0;
                this.esh = rtkCommonCoordinateFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.esh.onClickEvent(view0);
            }
        });
        rtkCommonCoordinateFragment0.mCommCoorRlv = (RecyclerListView)Utils.findRequiredViewAsType(view0, 0x7F0A0BD5, "field \'mCommCoorRlv\'", RecyclerListView.class);  // id:rtk_common_coordinate_rlv
        rtkCommonCoordinateFragment0.mNoneCommCoorIv = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0BF5, "field \'mNoneCommCoorIv\'", ImageView.class);  // id:rtk_none_common_coordinate_icon
        rtkCommonCoordinateFragment0.mNoneCommCoorIDescTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BF4, "field \'mNoneCommCoorIDescTv\'", TextView.class);  // id:rtk_none_common_coordinate_desc
        View view2 = Utils.findRequiredView(view0, 0x7F0A0BF3, "field \'mNoneCommCoorIAddBtn\' and method \'onClickEvent\'");  // id:rtk_none_common_coordinate_addition
        rtkCommonCoordinateFragment0.mNoneCommCoorIAddBtn = (Button)Utils.castView(view2, 0x7F0A0BF3, "field \'mNoneCommCoorIAddBtn\'", Button.class);  // id:rtk_none_common_coordinate_addition
        this.esg = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(rtkCommonCoordinateFragment0) {
            final RtkCommonCoordinateFragment esh;
            final RtkCommonCoordinateFragment_ViewBinding esi;

            {
                RtkCommonCoordinateFragment_ViewBinding.this = rtkCommonCoordinateFragment_ViewBinding0;
                this.esh = rtkCommonCoordinateFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        RtkCommonCoordinateFragment rtkCommonCoordinateFragment0 = this.ese;
        if(rtkCommonCoordinateFragment0 != null) {
            this.ese = null;
            rtkCommonCoordinateFragment0.mCommCoorTitle = null;
            rtkCommonCoordinateFragment0.mCommCoorAddBtn = null;
            rtkCommonCoordinateFragment0.mCommCoorRlv = null;
            rtkCommonCoordinateFragment0.mNoneCommCoorIv = null;
            rtkCommonCoordinateFragment0.mNoneCommCoorIDescTv = null;
            rtkCommonCoordinateFragment0.mNoneCommCoorIAddBtn = null;
            this.esf.setOnClickListener(null);
            this.esf = null;
            this.esg.setOnClickListener(null);
            this.esg = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

