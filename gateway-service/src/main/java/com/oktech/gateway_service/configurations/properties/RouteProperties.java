package com.oktech.gateway_service.configurations.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "gateway.routes")
public class RouteProperties {

    private RouteDefinition user;
    private RouteDefinition event;
    private RouteDefinition booking;
    private RouteDefinition payment;
    private RouteDefinition auth;

    @Getter
    @Setter
    public static class RouteDefinition {
        private String id;
        private String path;
        private String url;
    }
}
