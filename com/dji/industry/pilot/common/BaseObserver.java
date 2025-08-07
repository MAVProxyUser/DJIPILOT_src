package com.dji.industry.pilot.common;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.exception.ErrorCode.AccountError;
import com.dji.industry.pilot.data.exception.ServiceException;
import com.dji.industry.pilot.data.exception.TokenInvalidException;
import io.reactivex.Observer;
import java.io.IOException;
import retrofit2.HttpException;

public abstract class BaseObserver implements Observer {
    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
        LogUtil.e(throwable0.getMessage(), new Object[0]);
        if((throwable0 instanceof HttpException)) {
            ToastBox.showToast(AccountError.SYSTEM_ERR.getMessage());
            return;
        }
        if((throwable0 instanceof IOException)) {
            ToastBox.iT(0x7F1100EF);  // string:app_network_error "Network unavailable. Please check your connection."
            return;
        }
        if((throwable0 instanceof ServiceException)) {
            LogUtil.d((((ServiceException)throwable0).getCode() + " " + ((ServiceException)throwable0).getMessage()), new Object[0]);
            ToastBox.showToast(((ServiceException)throwable0).getMessage());
            return;
        }
        if((throwable0 instanceof TokenInvalidException)) {
            ToastBox.iT(0x7F111EAF);  // string:tip_account_invalid_token "Login information expired, please log in again."
            return;
        }
        LogUtil.d("BaseObserver", throwable0.getMessage());
        ToastBox.iT(0x7F110103);  // string:app_unknown_error "Unknown Error"
    }
}

