package com.edw.config;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLTimeoutException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * <pre>
 *  com.edw.config.GlobalExceptionHandler
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 09 Jan 2026 14:53
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SQLTimeoutException.class)
    public ResponseEntity<Map<String, Object>> handleMySqlTimeout (
            SQLTimeoutException ex,
            HttpServletRequest request) {

        //log it first
        log.error(ex.getMessage(), ex);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", System.currentTimeMillis());
        body.put("status", 504);
        body.put("error", "Database Timeout");
        body.put("message", "The request took too long to process");
        body.put("path", request.getRequestURI());

        return ResponseEntity
                .status(HttpStatus.GATEWAY_TIMEOUT)
                .body(body);
    }

}
