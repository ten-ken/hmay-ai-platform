package com.hmay.common.exception;
import com.hmay.common.result.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BizException.class)
    public R<Void> handleBiz(BizException e) { return R.error(e.getCode(), e.getMessage()); }
    @ExceptionHandler(Exception.class)
    public R<Void> handleEx(Exception e) { log.error("unexpected error", e); return R.error("server error: " + e.getMessage()); }
}
