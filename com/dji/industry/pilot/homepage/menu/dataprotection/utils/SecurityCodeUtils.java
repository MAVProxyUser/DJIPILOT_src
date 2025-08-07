package com.dji.industry.pilot.homepage.menu.dataprotection.utils;

import com.dji.industry.pilot.data.repository.UserDataRepository;
import com.dji.industry.pilot.domain.model.User;

public class SecurityCodeUtils {
    public static String getUsername() {
        User user0 = UserDataRepository.getInstance().ahv();
        return user0 == null || user0.getNickName() == null ? null : user0.getNickName();
    }

    public static boolean iV(String s) {
    }
}

