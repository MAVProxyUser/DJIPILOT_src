package com.dji.industry.pilot.filepicker.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.filepicker.model.FileModel;
import java.util.List;
import java.util.Locale;

public class FileListAdapter extends BaseQuickAdapter {
    public FileListAdapter(List list0) {
    }

    private String Ssssssssss(long v) {
        if(v > 0x100000L) {
            return String.format(Locale.US, "%.1fM", AndUtil.QQOOO(v));
        }
        return v <= 0x400L ? String.format(Locale.US, "%dB", v) : String.format(Locale.US, "%.1fK", ((float)(((float)v) / 1024.0f)));
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileModel fileModel0) {
        String s = fileModel0.getFile().getName().toLowerCase();
        if(fileModel0.getFile().isDirectory()) {
            return 0x7F08025C;  // drawable:file_folder
        }
        return !s.endsWith("mp3") || (fileModel0.isEnabled()) ? 0x7F08025E : 0x7F08025F;  // drawable:file_voice
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, FileModel fileModel0) {
        baseViewHolder0.setImageResource(0x7F0A03DE, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fileModel0));  // id:fileIconIv
        baseViewHolder0.setText(0x7F0A03DF, fileModel0.getFile().getName());  // id:fileNameTv
        if(!fileModel0.getFile().isDirectory()) {
            baseViewHolder0.setText(0x7F0A03E1, this.Ssssssssss(fileModel0.getFile().length()));  // id:fileSizeTv
        }
        baseViewHolder0.getView(0x7F0A03E1).setVisibility((fileModel0.getFile().isDirectory() ? 8 : 0));  // id:fileSizeTv
        baseViewHolder0.setVisible(0x7F0A03E0, fileModel0.isSelected());  // id:fileSelectedIv
        baseViewHolder0.getView(0x7F0A03E1).setEnabled(fileModel0.isEnabled());  // id:fileSizeTv
        baseViewHolder0.getView(0x7F0A03DF).setEnabled(fileModel0.isEnabled());  // id:fileNameTv
        baseViewHolder0.addOnClickListener(new int[]{0x7F0A03DD});  // id:fileContainer
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseViewHolder0, ((FileModel)object0));
    }
}

