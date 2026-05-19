package com.sentinelx;

public class IDS {

    public static boolean detectAttack(String log) {

        return log.contains("FAILED_LOGIN") ||
               log.contains("UNAUTHORIZED_ACCESS") ||
               log.contains("SQL_INJECTION");
    }
}