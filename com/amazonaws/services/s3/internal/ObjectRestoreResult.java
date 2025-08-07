package com.amazonaws.services.s3.internal;

import java.util.Date;

public interface ObjectRestoreResult {
    Boolean getOngoingRestore();

    Date getRestoreExpirationTime();

    void setOngoingRestore(boolean arg1);

    void setRestoreExpirationTime(Date arg1);
}

