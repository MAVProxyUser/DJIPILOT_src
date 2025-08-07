package dji.ui.internal;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import dji.ui.R.id;
import dji.ui.R.layout;
import dji.ui.base.BaseDialog;

public class ImageDialog extends BaseDialog implements View.OnClickListener {
    private TextView giX;
    private ImageView mwA;
    private ImageView mwB;
    private LinearLayout mwC;
    private TextView mwD;
    private TextView mwE;
    private ImageView mwF;
    private DialogInterface.OnClickListener mwG;
    private DialogInterface.OnClickListener mwH;
    private int mwI;
    private ImageView mwy;
    private TextView mwz;

    public ImageDialog(Context context0) {
    }

    public ImageDialog BI(String s) {
    }

    public ImageDialog BJ(String s) {
        this.mwz.setText(s);
        return this;
    }

    public ImageDialog BK(String s) {
    }

    public ImageDialog BL(String s) {
        this.mwC.setVisibility(0);
        this.mwF.setVisibility(0);
        this.mwB.setVisibility(0);
        this.mwE.setVisibility(0);
        this.mwE.setText(s);
        return this;
    }

    public ImageDialog Uk(int v) {
    }

    public ImageDialog Ul(int v) {
        this.mwz.setVisibility(v);
        return this;
    }

    public ImageDialog Um(int v) {
    }

    public ImageDialog Un(int v) {
        return this.BK(this.getContext().getString(v));
    }

    public ImageDialog Uo(int v) {
    }

    public ImageDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
    }

    public ImageDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
    }

    public ImageDialog dYA() {
        this.mwA.setVisibility(8);
        return this;
    }

    public ImageDialog dYB() {
    }

    public void init() {
        this.requestWindowFeature(1);
        this.setContentView(layout.widget_image_dlg);
        this.mwy = (ImageView)this.findViewById(id.imageview_dlg_title_icon);
        this.giX = (TextView)this.findViewById(id.imageview_dlg_title);
        this.mwz = (TextView)this.findViewById(id.imageview_dlg_desc);
        this.mwA = (ImageView)this.findViewById(id.imageview_dlg_img);
        this.mwB = (ImageView)this.findViewById(id.imageview_dlg_divider_img);
        this.mwC = (LinearLayout)this.findViewById(id.imageview_dlg_btn_ly);
        this.mwD = (TextView)this.findViewById(id.imageview_button_left);
        this.mwE = (TextView)this.findViewById(id.imageview_button_right);
        this.mwF = (ImageView)this.findViewById(id.imageview_divider);
        this.mwC.setVisibility(8);
        this.mwF.setVisibility(8);
        this.mwB.setVisibility(8);
        this.mwD.setOnClickListener(this);
        this.mwE.setOnClickListener(this);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }
}

