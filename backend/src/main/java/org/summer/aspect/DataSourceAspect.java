package org.summer.aspect;



import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.summer.context.DynamicDataSourceContextHolder;

import java.lang.reflect.Method;

@Aspect
@Component
@Order(1) // 确保在事务切面之前执行
public class DataSourceAspect {

    /**
     * 切所有Service层的公有方法
     */
    @Around("execution(public * com.example.demo.service..*.*(..))")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();
        String methodName = method.getName();

        try {
            // 根据方法名判断是读操作还是写操作
            if (isReadMethod(methodName)) {
                // 设置数据源为从库
                DynamicDataSourceContextHolder.setDataSourceKey(DynamicDataSourceContextHolder.DATA_SOURCE_SLAVE);
            } else {
                // 设置数据源为主库
                DynamicDataSourceContextHolder.setDataSourceKey(DynamicDataSourceContextHolder.DATA_SOURCE_MASTER);
            }
            // 执行原方法
            return point.proceed();
        } finally {
            // 方法执行完毕后，清空数据源标识，恢复默认数据源（主库）
            DynamicDataSourceContextHolder.clearDataSourceKey();
        }
    }

    /**
     * 判断是否为读操作的方法（简单通过方法名前缀判断）
     */
    private boolean isReadMethod(String methodName) {
        return methodName.startsWith("get")
                || methodName.startsWith("find")
                || methodName.startsWith("query")
                || methodName.startsWith("select")
                || methodName.startsWith("list")
                || methodName.startsWith("count")
                || methodName.startsWith("check");
        // 你可以根据你的项目命名规范扩展这个列表
    }
}