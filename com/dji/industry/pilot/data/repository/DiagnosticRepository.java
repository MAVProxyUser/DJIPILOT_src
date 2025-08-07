package com.dji.industry.pilot.data.repository;

import android.content.Context;
import android.view.View;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.diagnostic.faq.model.ModuleModel;
import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.industry.pilot.data.model.LogUploadResultModel;
import com.dji.industry.pilot.domain.model.User;
import dji.common.product.Model;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.io.File;
import java.util.List;

public interface DiagnosticRepository {
    void Illl(Context arg1);

    Observable Illllll(List arg1);

    Completable Wwwwwwwwwwwwwwwwwwwwwww(boolean arg1, boolean arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, int arg2, int arg3);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModuleModel arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User arg1, File arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, boolean arg2, FAQModel arg3, List arg4);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel arg1);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModel arg1, View arg2);

    Observable aZ(boolean arg1);

    Observable acS();

    Observable acT();

    Observable acU();

    Observable acV();

    Observable acW();

    Observable acX();

    Observable eL(String arg1);

    Observable eM(String arg1);

    Observable eN(String arg1);
}

