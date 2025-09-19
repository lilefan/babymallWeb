package org.summer.config;



import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;
import org.summer.context.DynamicDataSourceContextHolder;

public class DynamicDataSource extends AbstractRoutingDataSource {

    @Override
    protected Object determineCurrentLookupKey() {
        // 这个方法会由Spring框架自动调用
        // 它只需要返回一个数据源的标识（key），Spring会自动找到对应的真实数据源
        return DynamicDataSourceContextHolder.getDataSourceKey();
    }
}