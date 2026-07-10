package com.oktech.notification_service.configrations;

import com.oktech.security_module.configurations.MyPasswordEncoderConfig;
import com.oktech.security_module.configurations.SecurityConfig;
import com.oktech.security_module.configurations.filters.JwtAuthenticationFilter;
import com.oktech.security_module.utilities.JwtUtil;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({SecurityConfig.class,
        MyPasswordEncoderConfig.class,
        JwtAuthenticationFilter.class,
        JwtUtil.class})
public class SecurityWebConfig {
}
