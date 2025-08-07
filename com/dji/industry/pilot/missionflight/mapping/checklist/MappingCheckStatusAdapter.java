package com.dji.industry.pilot.missionflight.mapping.checklist;

import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pandora.utils.AndUtil;
import java.util.List;

public class MappingCheckStatusAdapter extends BaseQuickAdapter {
    private SparseArray fFw;
    private int fFx;

    public MappingCheckStatusAdapter(List list0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, MappingCheckStatusModel mappingCheckStatusModel0) {
        ImageView imageView0 = (ImageView)baseViewHolder0.getView(0x7F0A0E8C);  // id:status_image
        TextView textView0 = (TextView)baseViewHolder0.getView(0x7F0A0E8E);  // id:status_text
        TextView textView1 = (TextView)baseViewHolder0.getView(0x7F0A0E8A);  // id:status_action
        textView0.setText(mappingCheckStatusModel0.getStatusText());
        baseViewHolder0.setVisible(0x7F0A0E8A, mappingCheckStatusModel0.bpR());  // id:status_action
        if((mappingCheckStatusModel0.bpR()) && this.fFw.get(mappingCheckStatusModel0.getType()) == null) {
            SpannableString spannableString0 = new SpannableString(mappingCheckStatusModel0.bpQ());
            spannableString0.setSpan(new UnderlineSpan(), 0, spannableString0.length(), 18);
            textView1.setText(spannableString0);
            textView1.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.mContext, 0x7F060269));  // color:mission_checklist_view_text_color
        }
        switch(mappingCheckStatusModel0.getStatus()) {
            case 1: {
                imageView0.setImageResource(0x7F080398);  // drawable:ic_alert_yellow
                baseViewHolder0.itemView.setBackgroundResource(0x7F06034D);  // color:tips_warning_color
                textView0.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.mContext, 0x7F060269));  // color:mission_checklist_view_text_color
                baseViewHolder0.addOnClickListener(new int[]{0x7F0A0E8A});  // id:status_action
                return;
            }
            case 2: {
                imageView0.setImageResource(0x7F080397);  // drawable:ic_alert_white
                textView0.setTextColor(AndUtil.jb(0x7F060389));  // color:white
                textView1.setTextColor(AndUtil.jb(0x7F060389));  // color:white
                baseViewHolder0.itemView.setBackgroundResource(0x7F060130);  // color:gdpr_access_auth_ldm_red
                ++this.fFx;
                baseViewHolder0.addOnClickListener(new int[]{0x7F0A0E8A});  // id:status_action
                return;
            }
            default: {
                imageView0.setImageResource(0x7F080403);  // drawable:ic_confirm_white
                baseViewHolder0.itemView.setBackgroundResource(0x7F060271);  // color:mission_execution_finished_text_color
                textView0.setTextColor(AndUtil.jb(0x7F060389));  // color:white
                baseViewHolder0.addOnClickListener(new int[]{0x7F0A0E8A});  // id:status_action
                return;
            }
        }
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseViewHolder0, ((MappingCheckStatusModel)object0));
    }

    public boolean hasError() {
        return this.fFx > 0;
    }

    public void sG(int v) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void setNewData(List list0) {
    }
}

