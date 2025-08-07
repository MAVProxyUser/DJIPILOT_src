package com.dji.diagnostic.db;

import android.content.Context;
import com.dji.diagnostic.db.model.TableFaqModel;
import com.dji.diagnostic.db.model.TableHmsModel;
import com.dji.diagnostic.db.model.TableModuleModel;
import com.dji.diagnostic.db.model.TableVersionModel;
import com.dji.diagnostic.faq.model.ModuleModel;
import com.dji.diagnostic.log.manager.model.LogRecord;
import com.dji.diagnostic.log.manager.model.UploadStatus;
import java.util.List;

public interface DataBaseProxy {
    void Illlll(Context arg1);

    void Illlllllllllllllll(String arg1, String arg2);

    List M(boolean arg1);

    void Nm();

    TableVersionModel Nn();

    List No();

    List Np();

    TableModuleModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModuleModel arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, UploadStatus arg2);

    void bA(String arg1);

    List bx(String arg1);

    TableHmsModel by(String arg1);

    TableFaqModel bz(String arg1);

    List fd(int arg1);
}

