package com.woyao.librarymanagementsystem.exception;

import com.woyao.librarymanagementsystem.pojo.Result;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 处理 JSON 请求体参数校验异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result handleMethodArgumentNotValid(MethodArgumentNotValidException e){
        String message = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("参数校验失败");
        log.info("请求参数校验失败");
        return Result.error(message);
    }

    // 处理 @PathVariable、@RequestParam 等方法参数校验异常
    @ExceptionHandler(ConstraintViolationException.class)
    public Result handleConstraintViolation(ConstraintViolationException e){
        String message = e.getConstraintViolations()
                .stream()
                .findFirst()
                .map(violation -> violation.getMessage())
                .orElse("参数校验失败");
        log.info("请求参数校验失败");
        return Result.error(message);
    }

    // 处理业务异常
    @ExceptionHandler(RuntimeException.class)
    public Result handleRuntimeException(RuntimeException e){
        return Result.error(e.getMessage() == null ? "系统运行异常" : e.getMessage());
    }

    // 兜底异常：生产环境不要直接返回 e.getMessage()
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e){
        return Result.error("服务器内部错误");
    }
}
