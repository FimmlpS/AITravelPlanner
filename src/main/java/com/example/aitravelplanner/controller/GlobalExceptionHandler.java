package com.example.aitravelplanner.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.security.access.AccessDeniedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 全局异常处理器，处理应用中所有未被捕获的异常
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    /**
     * 处理404错误
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ModelAndView handleNotFoundError(NoHandlerFoundException ex, Model model) {
        logger.warn("页面未找到: {}", ex.getRequestURL());
        
        ModelAndView modelAndView = new ModelAndView("error");
        modelAndView.addObject("status", HttpStatus.NOT_FOUND.value());
        modelAndView.addObject("error", "页面未找到");
        modelAndView.addObject("message", "抱歉，您请求的页面不存在或已被移除。");
        
        return modelAndView;
    }
    
    /**
     * 处理访问权限不足的错误
     */
    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ModelAndView handleAccessDeniedError(AccessDeniedException ex, Model model) {
        logger.warn("访问权限不足: {}", ex.getMessage());
        
        ModelAndView modelAndView = new ModelAndView("error");
        modelAndView.addObject("status", HttpStatus.FORBIDDEN.value());
        modelAndView.addObject("error", "访问被拒绝");
        modelAndView.addObject("message", "抱歉，您没有权限访问此资源。请确保您已登录并拥有正确的权限。");
        
        return modelAndView;
    }
    
    /**
     * 处理通用异常
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ModelAndView handleGenericError(Exception ex, Model model) {
        logger.error("发生错误: {}", ex.getMessage(), ex);
        
        ModelAndView modelAndView = new ModelAndView("error");
        modelAndView.addObject("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        modelAndView.addObject("error", "服务器内部错误");
        modelAndView.addObject("message", "抱歉，服务器遇到了一些问题。我们的技术团队已经收到通知，正在努力解决。请稍后再试。");
        
        return modelAndView;
    }
    
    /**
     * 处理业务异常（如果项目中有自定义的业务异常类）
     * 可以根据实际情况添加自定义异常处理方法
     */
    // @ExceptionHandler(BusinessException.class)
    // @ResponseStatus(HttpStatus.BAD_REQUEST)
    // public ModelAndView handleBusinessError(BusinessException ex, Model model) {
    //     logger.warn("业务错误: {}", ex.getMessage());
    //     
    //     ModelAndView modelAndView = new ModelAndView("error");
    //     modelAndView.addObject("status", HttpStatus.BAD_REQUEST.value());
    //     modelAndView.addObject("error", "业务错误");
    //     modelAndView.addObject("message", ex.getMessage());
    //     
    //     return modelAndView;
    // }
}