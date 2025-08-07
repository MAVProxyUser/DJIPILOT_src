package dji.common.util;

import java.util.HashMap;

public class ConvertKeyUtil {
    public static HashMap flightControllerConvertMap;
    public static HashMap gimbalConvertMap;

    static {
        ConvertKeyUtil.flightControllerConvertMap = new HashMap() {
        };
        ConvertKeyUtil.gimbalConvertMap = new HashMap();
    }
}

