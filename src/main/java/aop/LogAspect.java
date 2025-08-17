package org.talis.aop;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.talis.mapper.OperateLogMapper;
import org.talis.pojo.OperateLog;
import org.talis.utils.CurrentThread;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Component
@Aspect // 切面类
public class LogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Autowired
    private HttpServletRequest request; // 注入HttpServletRequest，用于获取操作人ID

    /**
     * 环绕通知，用于记录com.itheima.controller包下的所有方法的操作日志
     *
     * @param joinPoint 连接点，包含了目标方法的信息
     * @return 目标方法的返回值
     * @throws Throwable 如果目标方法抛出异常
     */
    @Around("@annotation(org.talis.anno.Log)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        // 记录操作开始时间
        long begin = System.currentTimeMillis();

        // 执行目标方法，并获取返回值
        Object result = joinPoint.proceed();

        // 记录操作结束时间
        long end = System.currentTimeMillis();
        Long costTime = end - begin; // 计算执行耗时
        Integer operateEmpId= CurrentThread.getCurrentThreadId();
        // 获取目标方法的类名、方法名和参数
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        String methodParams = Arrays.toString(joinPoint.getArgs());
        // 创建操作日志对象
        OperateLog operateLog = new OperateLog();
        operateLog.setOperateEmpId(operateEmpId);
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(className);
        operateLog.setMethodName(methodName);
        operateLog.setMethodParams(methodParams);
        operateLog.setReturnValue(result!=null?result.toString():"");
        operateLog.setCostTime(costTime);

        // 异步保存日志，不影响主业务流程
        // 注意：实际项目中建议使用线程池或消息队列来异步处理，这里为了示例简单直接调用
        operateLogMapper.insert(operateLog);

        log.info("操作日志已记录: {}", operateLog);

        // 返回目标方法的原始返回值
        return result;
    }
}