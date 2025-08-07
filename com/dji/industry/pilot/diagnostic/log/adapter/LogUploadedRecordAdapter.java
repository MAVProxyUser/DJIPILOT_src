package com.dji.industry.pilot.diagnostic.log.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.diagnostic.log.manager.model.LogRecord;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class LogUploadedRecordAdapter extends BaseQuickAdapter {
    public LogUploadedRecordAdapter(List list0) {
    }

    private String QQOOOOOOOOO(long v) {
        Date date0 = new Date(v);
        return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.getDefault()).format(date0);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, LogRecord logRecord0) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
    }

    protected String getString(int v) {
        return this.mContext.getString(v);
    }
}

