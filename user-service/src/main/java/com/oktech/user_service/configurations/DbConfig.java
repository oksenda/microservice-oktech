package com.oktech.user_service.configurations;

import com.oktech.db_module.configurations.MyBatisConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({MyBatisConfig.class})
@MapperScan(
        basePackages = {
                "com.oktech.user_service.mappers"
        }
)
public class DbConfig {
}
