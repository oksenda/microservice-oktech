package com.oktech.auth_service.configurations;

import com.oktech.db_module.configurations.MyBatisConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@MapperScan(
        basePackages = {
                "com.oktech.auth_service.mappers"
        }
)
@Import({MyBatisConfig.class})
public class DbConfig {
}
