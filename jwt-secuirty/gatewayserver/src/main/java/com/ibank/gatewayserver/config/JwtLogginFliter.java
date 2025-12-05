package com.ibank.gatewayserver.config;

import java.util.logging.Filter;
import java.util.logging.LogRecord;

public class JwtLogginFliter implements Filter {

    @Override
    public boolean isLoggable(LogRecord record) {
        String logRecord= record.getMessage();
        if(logRecord.contains("JWT")){
            return true;
        }

        return false;
    }
}
