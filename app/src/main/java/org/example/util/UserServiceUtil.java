package org.example.util;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class UserServiceUtil {
    public static String hashPassword(String plainPassword){
        return BCrypt.withDefaults().hashToString(12, plainPassword.toCharArray());
    }
    public static boolean checkPassword(String plainPassword, String hash) {
        BCrypt.Result result = BCrypt.verifyer().verify(plainPassword.toCharArray(), hash);
        return result.verified;
    }
}
