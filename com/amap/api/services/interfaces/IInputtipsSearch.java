package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.help.Inputtips.InputtipsListener;
import com.amap.api.services.help.InputtipsQuery;
import java.util.ArrayList;

public interface IInputtipsSearch {
    InputtipsQuery getQuery();

    ArrayList requestInputtips() throws AMapException;

    void requestInputtips(String arg1, String arg2) throws AMapException;

    void requestInputtips(String arg1, String arg2, String arg3) throws AMapException;

    void requestInputtipsAsyn();

    void setInputtipsListener(InputtipsListener arg1);

    void setQuery(InputtipsQuery arg1);
}

