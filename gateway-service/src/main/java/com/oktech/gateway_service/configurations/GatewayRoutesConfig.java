package com.oktech.gateway_service.configurations;

import com.oktech.gateway_service.configurations.properties.RouteProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

    private final RouteProperties routeProperties;

    public GatewayRoutesConfig(RouteProperties routeProperties) {
        this.routeProperties = routeProperties;
    }

    @Bean
    public RouteLocator userServiceRoute(RouteLocatorBuilder builder) {
        return buildRoute(builder, routeProperties.getUser());
    }

    @Bean
    public RouteLocator eventServiceRoute(RouteLocatorBuilder builder) {
        return buildRoute(builder, routeProperties.getEvent());
    }

    @Bean
    public RouteLocator bookingServiceRoute(RouteLocatorBuilder builder) {
        return buildRoute(builder, routeProperties.getBooking());
    }

    @Bean
    public RouteLocator paymentServiceRoute(RouteLocatorBuilder builder) {
        return buildRoute(builder, routeProperties.getPayment());
    }

    @Bean
    public RouteLocator authServiceRoute(RouteLocatorBuilder builder) {
        return buildRoute(builder, routeProperties.getAuth());
    }
    private RouteLocator buildRoute(RouteLocatorBuilder builder, RouteProperties.RouteDefinition route) {
        return builder.routes()
                .route(route.getId(), r -> r.path(route.getPath())
                        .uri(route.getUrl()))
                .build();
    }
}
