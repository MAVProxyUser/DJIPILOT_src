package com.dji.industry.pilot.view.diagnostics;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.hwangjr.rxbus.RxBus;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class MessageBoxListView extends ConstraintLayout implements KeyView, MessageBoxListViewListener {
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey duy;
    private MessageBoxManager gKA;
    private MessageBoxAdapter gKG;
    ImageView mArrowIv;
    TextView mEmptyContentView;
    RecyclerView mRecyclerView;
    ImageView mRefreshIv;
    TextView mTitleTv;

    public MessageBoxListView(Context context0) {
    }

    public MessageBoxListView(Context context0, AttributeSet attributeSet0) {
    }

    public MessageBoxListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aQ(View view0) {
    }

    private void bN(View view0) {
    }

    private void bQd() {
        this.gKA.bQj();
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_manual_fly_tips_notifier_restart", Boolean.valueOf(true));
    }

    private boolean bQe() {
    }

    @Override  // com.dji.industry.pilot.view.diagnostics.MessageBoxManager$MessageBoxListViewListener
    public void bQf() {
        this.mTitleTv.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1107D7, new Object[]{this.gKA.bQh(), this.gKA.bQg()}));  // string:fpv_message_box_title "Error Messages"
        if(this.gKA.bQg() == 0) {
            this.mRecyclerView.setVisibility(8);
            this.mEmptyContentView.setVisibility(0);
            return;
        }
        this.mRecyclerView.setVisibility(0);
        this.mEmptyContentView.setVisibility(8);
        this.gKG.setNewData(MessageBoxManager.getInstance().getMessageList());
    }

    private void initialize(Context context0) {
    }

    public static void lambda$NWHNptrz0QtPxGEIra7xx6noQV4(MessageBoxListView messageBoxListView0, View view0) {
    }

    public static void lambda$b5kgS7xKk2_WN4UuRwgx9zBgmGg(MessageBoxListView messageBoxListView0, View view0) {
        messageBoxListView0.bN(view0);
    }

    private void ly(boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

